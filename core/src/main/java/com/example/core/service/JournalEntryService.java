package com.example.core.service;

import com.example.auth.security.entity.UserEntity;
import com.example.core.dto.request.JournalEntryRequest;
import com.example.core.dto.JournalEntryDto;
import com.example.core.entity.JournalEntryEntity;
import com.example.core.entity.TagEntity;
import com.example.core.enums.TagType;
import com.example.core.exception.EntryNotFoundException;
import com.example.core.mapper.JournalEntryMapper;
import com.example.core.repository.JournalEntryRepository;
import com.example.core.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class JournalEntryService {

    private final JournalEntryRepository journalEntryRepository;
    private final TagRepository tagRepository;
    private final JournalEntryMapper journalEntryMapper;

    @Transactional
    public JournalEntryDto createEntry(JournalEntryRequest request, UserEntity currentUser) {
        Set<String> allTagNames = Stream.concat(request.emotionTags().stream(), request.activityTags().stream())
                .collect(Collectors.toSet());

        Set<TagEntity> tags = findOrCreateTags(allTagNames, request.emotionTags());

        JournalEntryEntity newEntry = JournalEntryEntity.builder()
                .user(currentUser)
                .moodScore(request.moodScore())
                .situationText(request.situationText())
                .thoughtsText(request.thoughtsText())
                .tags(tags)
                .createdAt(LocalDateTime.now())
                .modifiedAt(LocalDateTime.now())
                .build();

        JournalEntryEntity savedEntry = journalEntryRepository.save(newEntry);
        return journalEntryMapper.toDto(savedEntry);
    }

    @Transactional(readOnly = true)
    public Page<JournalEntryDto> getEntriesForUser(UserEntity currentUser, Pageable pageable) {
        return journalEntryRepository.findByUserOrderByCreatedAtDesc(currentUser, pageable)
                .map(journalEntryMapper::toDto);
    }

    @Transactional
    public void deleteEntry(UUID entryId, UserEntity currentUser) {
        JournalEntryEntity entry = journalEntryRepository.findById(entryId)
                .orElseThrow(() -> new EntryNotFoundException(entryId));

        if (!entry.getUser().getId().equals(currentUser.getId())) {
            throw new AccessDeniedException("Вы не можете удалить чужую запись");
        }

        journalEntryRepository.delete(entry);
    }

    private Set<TagEntity> findOrCreateTags(Set<String> allTagNames, Set<String> emotionTagNames) {
        if (allTagNames.isEmpty()) {
            return new HashSet<>();
        }

        Set<TagEntity> existingTags = new HashSet<>(tagRepository.findAllByNameIn(allTagNames));
        Set<String> existingTagNames = existingTags.stream().map(TagEntity::getName).collect(Collectors.toSet());

        Set<TagEntity> newTags = allTagNames.stream()
                .filter(name -> !existingTagNames.contains(name))
                .map(name -> TagEntity.builder()
                        .name(name)
                        .tagType(emotionTagNames.contains(name) ? TagType.EMOTION : TagType.ACTIVITY)
                        .build())
                .collect(Collectors.toSet());

        if (!newTags.isEmpty()) {
            tagRepository.saveAll(newTags);
        }

        return Stream.concat(existingTags.stream(), newTags.stream()).collect(Collectors.toSet());
    }

}