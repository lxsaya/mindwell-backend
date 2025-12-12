package com.example.core.entity;

import com.example.auth.security.entity.UserEntity;
import com.example.core.enums.PatternType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;

import java.util.Set;
import java.util.UUID;

@Entity
@Table(schema = "mind_well", name = "insight")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InsightEntity {
    @Id
    @Column(name = "id")
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(
            name = "UUID",
            strategy = "org.hibernate.id.UUIDGenerator"
    )
    private UUID id;

    @NotBlank
    @Column(name = "title")
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "recommendation")
    private String recommendation;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @NotNull
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pattern_definition_id", nullable = false)
    private PatternEntity pattern;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "insight_examples",
            schema = "mind_well",
            joinColumns = @JoinColumn(name = "insight_id"),
            inverseJoinColumns = @JoinColumn(name = "entry_id")
    )
    private Set<JournalEntryEntity> exampleEntries;
}
