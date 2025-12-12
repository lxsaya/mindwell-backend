-- USER ID: 6b8a3ebe-6de2-4927-9e7c-310508a743ba

-- ---------------------------------------------------------
-- Запись 1: 60 дней назад. Тревога из-за работы.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        3,
        'Получил новый сложный проект, сроки очень сжатые.',
        'Я не справлюсь. Это слишком сложно для меня. Если я провалю сроки, меня уволят, и я останусь ни с чем.',
        NOW() - INTERVAL '60 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Тревога', 'Страх', 'Работа', 'Дедлайн');

-- ---------------------------------------------------------
-- Запись 2: 58 дней назад. Спорт и подъем сил.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        8,
        'Сходил на пробежку утром перед работой.',
        'Сначала было лень, но теперь чувствую прилив энергии. Я способен контролировать свою лень.',
        NOW() - INTERVAL '58 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Радость', 'Гордость', 'Спорт', 'Здоровье');

-- ---------------------------------------------------------
-- Запись 3: 56 дней назад. Ошибка (Черно-белое мышление).
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        4,
        'Допустил опечатку в письме клиенту.',
        'Я всегда делаю глупые ошибки. Какой же я невнимательный. Профессионалы так не поступают.',
        NOW() - INTERVAL '56 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Стыд', 'Вина', 'Работа', 'Ошибка');

-- ---------------------------------------------------------
-- Запись 4: 55 дней назад. Встреча с семьей.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        9,
        'Семейный ужин, долго болтали с родителями.',
        'Как хорошо, когда тебя поддерживают. Чувствую себя в безопасности.',
        NOW() - INTERVAL '55 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Радость', 'Спокойствие', 'Семья', 'Общение');

-- ---------------------------------------------------------
-- Запись 5: 53 дня назад. Прокрастинация.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        4,
        'Весь день смотрел сериалы вместо уборки.',
        'День прошел впустую. Я ленивый и неорганизованный человек.',
        NOW() - INTERVAL '53 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Вина', 'Усталость', 'Отдых', 'Дом');

-- ---------------------------------------------------------
-- Запись 6: 50 дней назад. Успех на работе.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        9,
        'Сдал часть проекта раньше срока. Начальник похвалил.',
        'Мои усилия заметили. Я действительно неплохой специалист, когда стараюсь.',
        NOW() - INTERVAL '50 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Радость', 'Гордость', 'Работа', 'Обратная связь');

-- ---------------------------------------------------------
-- Запись 7: 48 дней назад. Конфликт.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        2,
        'Поссорился с другом из-за мелочи.',
        'Он наверняка теперь меня ненавидит. Я всегда всё порчу своим характером.',
        NOW() - INTERVAL '48 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Злость', 'Страх', 'Вина', 'Друзья');

-- ---------------------------------------------------------
-- Запись 8: 46 дней назад. Хобби.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        8,
        'Начал читать новую книгу по психологии.',
        'Очень увлекательно узнавать, как работает мозг. Время пролетело незаметно.',
        NOW() - INTERVAL '46 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Интерес', 'Спокойствие', 'Хобби', 'Отдых');

-- ---------------------------------------------------------
-- Запись 9: 44 дня назад. Усталость.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        5,
        'Тяжелый день, много совещаний.',
        'Голова гудит. Ничего не чувствую, кроме желания лечь спать.',
        NOW() - INTERVAL '44 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Усталость', 'Работа');

-- ---------------------------------------------------------
-- Запись 10: 42 дня назад. Хороший сон.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        7,
        'Наконец-то выспался, встал без будильника.',
        'Мир кажется намного приятнее, когда ты не зомби. Есть силы на дела.',
        NOW() - INTERVAL '42 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Спокойствие', 'Удовлетворение', 'Сон', 'Здоровье');

-- ---------------------------------------------------------
-- Запись 11: 40 дней назад. Сравнение с другими.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        3,
        'Увидел в соцсетях, что бывший однокурсник открыл бизнес.',
        'Все вокруг успешные, только я топчусь на месте. Я неудачник по сравнению с ним.',
        NOW() - INTERVAL '40 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Грусть', 'Разочарование', 'Интернет');

-- ---------------------------------------------------------
-- Запись 12: 38 дней назад. Прогулка.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        8,
        'Гулял в парке, кормил уток.',
        'Природа успокаивает. Проблемы кажутся менее значительными.',
        NOW() - INTERVAL '38 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Спокойствие', 'Радость', 'Прогулка', 'Отдых');

-- ---------------------------------------------------------
-- Запись 13: 36 дней назад. Критика (Чтение мыслей).
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        4,
        'Коллега сухо ответил на мой вопрос.',
        'Он точно злится на меня за прошлый раз. Наверное, обсуждает меня за спиной.',
        NOW() - INTERVAL '36 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Тревога', 'Обида', 'Работа', 'Общение');

-- ---------------------------------------------------------
-- Запись 14: 34 дня назад. Вкусная еда.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        7,
        'Приготовил новый рецепт пасты.',
        'Получилось очень вкусно! Я молодец, что не заказал доставку, а сделал сам.',
        NOW() - INTERVAL '34 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Удовлетворение', 'Радость', 'Еда', 'Хобби');

-- ---------------------------------------------------------
-- Запись 15: 32 дня назад. Подготовка к выступлению.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        4,
        'Завтра презентация перед отделом.',
        'Голос будет дрожать, я забуду текст. Все увидят, что я волнуюсь и посчитают непрофессионалом.',
        NOW() - INTERVAL '32 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Страх', 'Тревога', 'Работа', 'Выступление');

-- ---------------------------------------------------------
-- Запись 16: 31 день назад. Выступление прошло.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        8,
        'Провел презентацию. Были вопросы, но я ответил.',
        'Я зря так сильно переживал. Всё прошло нормально, никто не смеялся.',
        NOW() - INTERVAL '31 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Облегчение', 'Гордость', 'Работа', 'Выступление');

-- ---------------------------------------------------------
-- Запись 17: 28 дней назад. Плохое самочувствие.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        3,
        'Заболело горло, поднялась температура.',
        'Только этого не хватало. Теперь все планы насмарку. Я вечно болею в самый неподходящий момент.',
        NOW() - INTERVAL '28 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Грусть', 'Злость', 'Здоровье');

-- ---------------------------------------------------------
-- Запись 18: 25 дней назад. Выздоровление.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        6,
        'Чувствую себя лучше, вышел на улицу.',
        'Как приятно просто дышать носом. Ценю здоровье только когда теряю его.',
        NOW() - INTERVAL '25 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Спокойствие', 'Здоровье', 'Прогулка');

-- ---------------------------------------------------------
-- Запись 19: 22 дня назад. Баг в коде.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        4,
        'Полдня искал ошибку в коде, оказалось - простая опечатка.',
        'Потратил кучу времени зря. Я должен быть внимательнее.',
        NOW() - INTERVAL '22 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Злость', 'Усталость', 'Работа');

-- ---------------------------------------------------------
-- Запись 20: 20 дней назад. Встреча с друзьями.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        9,
        'Играли в настолки с друзьями.',
        'Давно так не смеялся. Забыл обо всех проблемах на работе.',
        NOW() - INTERVAL '20 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Радость', 'Интерес', 'Друзья', 'Хобби');

-- ---------------------------------------------------------
-- Запись 21: 18 дней назад. Одиночество.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        3,
        'Вечер пятницы, я один дома.',
        'Никто не пишет. Я никому не нужен. Так будет всегда.',
        NOW() - INTERVAL '18 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Грусть', 'Одиночество', 'Отдых');

-- ---------------------------------------------------------
-- Запись 22: 15 дней назад. Обучение.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        7,
        'Разобрался с новой технологией на работе.',
        'Было сложно, но я понял суть. Мозг работает!',
        NOW() - INTERVAL '15 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Интерес', 'Удовлетворение', 'Работа', 'Учеба');

-- ---------------------------------------------------------
-- Запись 23: 12 дней назад. Проспал.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        4,
        'Проспал на полчаса, опоздал на дейли.',
        'Стыдно перед командой. День начался наперекосяк.',
        NOW() - INTERVAL '12 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Вина', 'Тревога', 'Работа', 'Сон');

-- ---------------------------------------------------------
-- Запись 24: 10 дней назад. Продуктивность.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        8,
        'Закрыл все задачи из списка на сегодня.',
        'Люблю это чувство завершенности. Я заслужил отдых.',
        NOW() - INTERVAL '10 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Удовлетворение', 'Спокойствие', 'Работа');

-- ---------------------------------------------------------
-- Запись 25: 7 дней назад. Тревога о будущем (Катастрофизация).
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        3,
        'Читал новости об экономике.',
        'Что если компанию закроют? Я не найду новую работу, у меня ипотека. Мы пойдем по миру.',
        NOW() - INTERVAL '7 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Тревога', 'Страх', 'Важное событие');

-- ---------------------------------------------------------
-- Запись 26: 5 дней назад (из примера). Критика кода.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        2,
        'Коллега указал на ошибку в моем коде.',
        'Он считает меня некомпетентным. Я всегда все делаю не так. Я худший в команде.',
        NOW() - INTERVAL '5 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Злость', 'Обида', 'Разочарование', 'Работа', 'Критика', 'Обратная связь');

-- ---------------------------------------------------------
-- Запись 27: 4 дня назад (из примера). Подготовка к отчету.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        3,
        'Начальник попросил подготовить небольшой отчет и выступить с ним завтра на утренней встрече.',
        'Я точно провалюсь. Все будут думать, что я глупый. Мои идеи никому не понравятся, это будет полный позор.',
        NOW() - INTERVAL '4 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Тревога', 'Страх', 'Стыд', 'Работа', 'Выступление', 'Дедлайн');

-- ---------------------------------------------------------
-- Запись 28: 3 дня назад (из примера). Встреча с друзьями.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        8,
        'Встреча с друзьями в кафе.',
        'Было приятно пообщаться после долгого времени. Я скучал по ним.',
        NOW() - INTERVAL '3 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Радость', 'Спокойствие', 'Общение', 'Отдых', 'Друзья');

-- ---------------------------------------------------------
-- Запись 29: 2 дня назад (из примера). Снова ошибка.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        4,
        'Снова сделал ошибку в отчете.',
        'Я никогда не научусь делать это правильно. Я абсолютно бесполезный сотрудник.',
        NOW() - INTERVAL '2 days'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Вина', 'Усталость', 'Разочарование', 'Работа', 'Ошибка');

-- ---------------------------------------------------------
-- Запись 30: Вчера (из примера). Спортзал.
-- ---------------------------------------------------------
WITH new_entry AS (
    INSERT INTO mind_well.journal_entry (id, user_id, mood_score, situation_text, thoughts_text, created_at)
    VALUES (
        gen_random_uuid(),
        '6b8a3ebe-6de2-4927-9e7c-310508a743ba',
        9,
        'Сходил на тренировку в спортзал после долгого перерыва.',
        'Я чувствую себя полным сил. Приятная усталость. Я молодец, что смог себя заставить.',
        NOW() - INTERVAL '1 day'
    ) RETURNING id
)
INSERT INTO mind_well.entry_tags (entry_id, tag_id)
SELECT new_entry.id, tag.id FROM new_entry, mind_well.tag
WHERE tag.name IN ('Радость', 'Удовлетворение', 'Гордость', 'Спорт', 'Здоровье', 'Отдых');
