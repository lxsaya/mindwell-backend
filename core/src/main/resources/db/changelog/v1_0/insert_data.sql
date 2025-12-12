-- ==========================================
-- 1. КОГНИТИВНЫЕ ИСКАЖЕНИЯ (Негативные)
-- ==========================================

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Черно-белое мышление',
    'Тенденция оценивать свои действия и личность в крайних категориях (всё или ничего).',
    'всегда,никогда,полный,абсолютный,ничтожество,идеально,провал',
    'COGNITIVE_DISTORTION',
    'Мир не делится только на черное и белое. Попробуйте найти "оттенки серого": оцените ситуацию в процентах или по шкале от 1 до 10. Были ли частичные успехи?'
)
ON CONFLICT (title) DO UPDATE SET
keywords = EXCLUDED.keywords,
description = EXCLUDED.description,
default_recommendation = EXCLUDED.default_recommendation;

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Чтение мыслей',
    'Уверенность в том, что вы знаете мысли других людей, без доказательств.',
    'он подумал,они считают,наверняка думает,посмотрел на меня,смеются надо мной',
    'COGNITIVE_DISTORTION',
    'Вы не можете читать мысли. Единственный способ узнать правду — спросить прямо. Подумайте, есть ли другие причины для поведения этого человека?'
)
ON CONFLICT (title) DO UPDATE SET default_recommendation = EXCLUDED.default_recommendation;

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Негативный фокус',
    'Игнорирование позитивных аспектов и концентрация исключительно на проблемах.',
    'все плохо,ничего хорошего,одни проблемы,минусы,только хуже',
    'COGNITIVE_DISTORTION',
    'Попробуйте практику "Зато": "Я опоздал, ЗАТО я успел дочитать главу". Найдите хотя бы одну нейтральную или положительную деталь в ситуации.'
)
ON CONFLICT (title) DO UPDATE SET default_recommendation = EXCLUDED.default_recommendation;

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Катастрофизация',
    'Ожидание худшего сценария развития событий.',
    'провал,кошмар,ужас,это конец,провалюсь,катастрофа,не переживу',
    'COGNITIVE_DISTORTION',
    'Спросите себя: какова реальная вероятность самого страшного исхода? А каков самый вероятный исход? Вспомните, сколько раз ваши страхи не сбывались.'
)
ON CONFLICT (title) DO UPDATE SET default_recommendation = EXCLUDED.default_recommendation;

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Навешивание ярлыков',
    'Присваивание глобальных негативных характеристик себе или другим на основе одной ошибки.',
    'я неудачник,я глупый,он плохой,бездарь,никчемный,дурак',
    'COGNITIVE_DISTORTION',
    'Поступок — это не человек. Ошибка делает вас человеком, который ошибся, а не "неудачником". Замените "Я дурак" на "Я совершил глупость в этот раз".'
)
ON CONFLICT (title) DO UPDATE SET default_recommendation = EXCLUDED.default_recommendation;

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Мышление о должном',
    'Жесткие требования к себе или другим, вызывающие вину или гнев при невыполнении.',
    'я должен,я не должен,обязан,следует,должно быть,надо было',
    'COGNITIVE_DISTORTION',
    'Замените "я должен" на "я бы хотел" или "мне следует". Это снижает давление и чувство вины. Мир не обязан соответствовать нашим ожиданиям.'
)
ON CONFLICT (title) DO UPDATE SET default_recommendation = EXCLUDED.default_recommendation;

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Обобщение',
    'Вывод глобального правила на основе одного изолированного события.',
    'всегда,никогда,постоянно,вечно,снова,каждый раз',
    'COGNITIVE_DISTORTION',
    'Одно событие — это просто событие, а не судьба. Ищите исключения из правила. Действительно ли это случается АБСОЛЮТНО каждый раз?'
)
ON CONFLICT (title) DO UPDATE SET default_recommendation = EXCLUDED.default_recommendation;

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Персонализация',
    'Принятие на себя ответственности за события, которые вы не контролируете.',
    'это из-за меня,я виноват,моя вина,я подвел,все из-за меня',
    'COGNITIVE_DISTORTION',
    'Проверьте факты: действительно ли вы могли это проконтролировать? Не берете ли вы на себя ответственность за чужие решения или случайности?'
)
ON CONFLICT (title) DO UPDATE SET default_recommendation = EXCLUDED.default_recommendation;


-- ==========================================
-- 2. ПОЗИТИВНЫЕ ПАТТЕРНЫ (Ресурсные)
-- ==========================================

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Благодарность',
    'Фокусировка на том, что хорошего есть в вашей жизни, и признание ценности этого.',
    'спасибо,благодарен,ценю,повезло,рад,признателен,хорошо что',
    'POSITIVE_PATTERN',
    'Отличная привычка! Практика благодарности научно доказанно повышает уровень счастья и снижает стресс. Продолжайте замечать хорошее.'
)
ON CONFLICT (title) DO UPDATE SET default_recommendation = EXCLUDED.default_recommendation;

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Самосострадание',
    'Доброе и понимающее отношение к себе в моменты неудач или страданий.',
    'себя простил,ничего страшного,я старался,имею право,позаботился о себе,дал себе отдых',
    'POSITIVE_PATTERN',
    'Быть добрым к себе важнее, чем быть строгим. Это создает безопасную базу для роста. Вы — свой лучший друг, а не критик.'
)
ON CONFLICT (title) DO UPDATE SET default_recommendation = EXCLUDED.default_recommendation;

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Мышление роста',
    'Восприятие трудностей как возможностей для обучения и развития.',
    'научился,опыт,в следующий раз,попробую иначе,прогресс,развитие,урок',
    'POSITIVE_PATTERN',
    'Фокус на процессе и обучении — ключ к успеху. Любая ошибка — это просто данные для анализа, а не повод для расстройства.'
)
ON CONFLICT (title) DO UPDATE SET default_recommendation = EXCLUDED.default_recommendation;

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Осознанность (Mindfulness)',
    'Фокусировка внимания на текущем моменте, своих чувствах и ощущениях.',
    'дыхание,заметил,почувствовал,сейчас,наблюдал,слушал,ощутил,момент',
    'POSITIVE_PATTERN',
    'Пребывание "здесь и сейчас" — лучший способ снизить тревогу о будущем. Регулярная практика осознанности меняет структуру мозга к лучшему.'
)
ON CONFLICT (title) DO UPDATE SET default_recommendation = EXCLUDED.default_recommendation;

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Социальная поддержка',
    'Признание важности связей с другими людьми и обращение за помощью.',
    'помог друг,поговорили,поддержали,семья,встретились,обнял,мама,папа,близкие',
    'POSITIVE_PATTERN',
    'Связи с людьми — один из главных факторов психического здоровья. Не бойтесь опираться на других, это признак силы, а не слабости.'
)
ON CONFLICT (title) DO UPDATE SET default_recommendation = EXCLUDED.default_recommendation;

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Фиксация успеха',
    'Признание своих достижений, даже самых маленьких.',
    'сделал,смог,получилось,закончил,справился,горжусь,победа,достиг',
    'POSITIVE_PATTERN',
    'Празднование маленьких побед вызывает выброс дофамина и дает энергию для новых свершений. Вы молодец!'
)
ON CONFLICT (title) DO UPDATE SET default_recommendation = EXCLUDED.default_recommendation;

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Оптимизм и Надежда',
    'Вера в позитивный исход и способность справляться с будущим.',
    'надеюсь,верю,будет лучше,предвкушаю,планирую,мечтаю,справлюсь',
    'POSITIVE_PATTERN',
    'Оптимизм — это не игнорирование проблем, а вера в то, что они решаемы. Это топливо для вашей мотивации.'
)
ON CONFLICT (title) DO UPDATE SET default_recommendation = EXCLUDED.default_recommendation;

INSERT INTO mind_well.pattern (id, title, description, keywords, pattern_type, default_recommendation)
VALUES (
    gen_random_uuid(),
    'Физическая активность',
    'Влияние спорта и движения на улучшение настроения.',
    'спорт,бег,зал,тренировка,йога,прогулка,бассейн,футбол,танцы,фитнес',
    'POSITIVE_PATTERN',
    'Включайте физическую активность в свой распорядок дня, особенно в периоды стресса. Это самый быстрый способ сжечь гормоны стресса.'
)
ON CONFLICT (title) DO UPDATE SET default_recommendation = EXCLUDED.default_recommendation;

-- ============================================================
-- 1. ЭМОЦИИ (EMOTION)
-- Смесь позитивных, негативных и нейтральных
-- ============================================================

INSERT INTO mind_well.tag (id, name, tag_type) VALUES
-- С картинки
(gen_random_uuid(), 'Радость', 'EMOTION'),
(gen_random_uuid(), 'Грусть', 'EMOTION'),
(gen_random_uuid(), 'Тревога', 'EMOTION'),
(gen_random_uuid(), 'Злость', 'EMOTION'),
(gen_random_uuid(), 'Страх', 'EMOTION'),
(gen_random_uuid(), 'Спокойствие', 'EMOTION'),
(gen_random_uuid(), 'Вина', 'EMOTION'),
(gen_random_uuid(), 'Стыд', 'EMOTION'),
(gen_random_uuid(), 'Интерес', 'EMOTION'),
(gen_random_uuid(), 'Усталость', 'EMOTION'),
(gen_random_uuid(), 'Гордость', 'EMOTION'),
(gen_random_uuid(), 'Удовлетворение', 'EMOTION'),
(gen_random_uuid(), 'Обида', 'EMOTION'),
(gen_random_uuid(), 'Разочарование', 'EMOTION'),
(gen_random_uuid(), 'Паника', 'EMOTION'),

-- Дополнительные позитивные (для баланса)
(gen_random_uuid(), 'Вдохновение', 'EMOTION'),
(gen_random_uuid(), 'Благодарность', 'EMOTION'),
(gen_random_uuid(), 'Любовь', 'EMOTION'),
(gen_random_uuid(), 'Надежда', 'EMOTION'),
(gen_random_uuid(), 'Уверенность', 'EMOTION'),
(gen_random_uuid(), 'Восхищение', 'EMOTION'),
(gen_random_uuid(), 'Эйфория', 'EMOTION'),
(gen_random_uuid(), 'Облегчение', 'EMOTION'),
(gen_random_uuid(), 'Нежность', 'EMOTION'),
(gen_random_uuid(), 'Азарт', 'EMOTION'),
(gen_random_uuid(), 'Предвкушение', 'EMOTION'),
(gen_random_uuid(), 'Счастье', 'EMOTION'),

-- Дополнительные сложные чувства
(gen_random_uuid(), 'Одиночество', 'EMOTION'),
(gen_random_uuid(), 'Зависть', 'EMOTION'),
(gen_random_uuid(), 'Отвращение', 'EMOTION'),
(gen_random_uuid(), 'Беспомощность', 'EMOTION'),
(gen_random_uuid(), 'Раздражение', 'EMOTION'),
(gen_random_uuid(), 'Скука', 'EMOTION'),
(gen_random_uuid(), 'Растерянность', 'EMOTION'),
(gen_random_uuid(), 'Подавленность', 'EMOTION')

ON CONFLICT (name) DO NOTHING;


-- ============================================================
-- 2. АКТИВНОСТИ И КОНТЕКСТ (ACTIVITY)
-- Ресурсы, быт, работа и стрессоры
-- ============================================================

INSERT INTO mind_well.tag (id, name, tag_type) VALUES
-- С картинки
(gen_random_uuid(), 'Работа', 'ACTIVITY'),
(gen_random_uuid(), 'Учеба', 'ACTIVITY'),
(gen_random_uuid(), 'Спорт', 'ACTIVITY'),
(gen_random_uuid(), 'Отдых', 'ACTIVITY'),
(gen_random_uuid(), 'Общение', 'ACTIVITY'),
(gen_random_uuid(), 'Семья', 'ACTIVITY'),
(gen_random_uuid(), 'Хобби', 'ACTIVITY'),
(gen_random_uuid(), 'Сон', 'ACTIVITY'),
(gen_random_uuid(), 'Прогулка', 'ACTIVITY'),
(gen_random_uuid(), 'Еда', 'ACTIVITY'),
(gen_random_uuid(), 'Выступление', 'ACTIVITY'),
(gen_random_uuid(), 'Дедлайн', 'ACTIVITY'),
(gen_random_uuid(), 'Критика', 'ACTIVITY'),
(gen_random_uuid(), 'Обратная связь', 'ACTIVITY'),
(gen_random_uuid(), 'Ошибка', 'ACTIVITY'),
(gen_random_uuid(), 'Важное событие', 'ACTIVITY'),
(gen_random_uuid(), 'Йога', 'ACTIVITY'),
(gen_random_uuid(), 'Друзья', 'ACTIVITY'),
(gen_random_uuid(), 'Здоровье', 'ACTIVITY'),

-- Дополнительные (Ресурсные и Хобби)
(gen_random_uuid(), 'Медитация', 'ACTIVITY'),
(gen_random_uuid(), 'Чтение', 'ACTIVITY'),
(gen_random_uuid(), 'Творчество', 'ACTIVITY'),
(gen_random_uuid(), 'Музыка', 'ACTIVITY'),
(gen_random_uuid(), 'Фильмы/Сериалы', 'ACTIVITY'),
(gen_random_uuid(), 'Игры', 'ACTIVITY'),
(gen_random_uuid(), 'Уборка', 'ACTIVITY'),
(gen_random_uuid(), 'Шоппинг', 'ACTIVITY'),
(gen_random_uuid(), 'Путешествие', 'ACTIVITY'),
(gen_random_uuid(), 'Природа', 'ACTIVITY'),
(gen_random_uuid(), 'Свидание', 'ACTIVITY'),
(gen_random_uuid(), 'Волонтерство', 'ACTIVITY'),

-- Дополнительные (Стрессоры)
(gen_random_uuid(), 'Ссора', 'ACTIVITY'),
(gen_random_uuid(), 'Болезнь', 'ACTIVITY'),
(gen_random_uuid(), 'Экзамен', 'ACTIVITY'),
(gen_random_uuid(), 'Новости', 'ACTIVITY'),
(gen_random_uuid(), 'Пробка/Дорога', 'ACTIVITY'),
(gen_random_uuid(), 'Финансы', 'ACTIVITY'),
(gen_random_uuid(), 'Бессонница', 'ACTIVITY')

ON CONFLICT (name) DO NOTHING;