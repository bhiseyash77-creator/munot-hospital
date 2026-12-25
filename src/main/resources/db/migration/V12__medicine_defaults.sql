-- Medicine catalog now remembers the full prescription line (dosage, frequency, duration, instructions)
-- so picking a saved medicine auto-fills everything. V6 had removed these columns; they are added back.
ALTER TABLE medicines
    ADD COLUMN default_dosage       VARCHAR(100) NULL AFTER composition,
  ADD COLUMN default_frequency    VARCHAR(100) NULL AFTER default_dosage,
  ADD COLUMN default_duration     VARCHAR(100) NULL AFTER default_frequency,
  ADD COLUMN default_instructions VARCHAR(300) NULL AFTER default_duration;

-- Backfill: take the most recent prescription line of each already-saved medicine.
UPDATE medicines m
    JOIN (
    SELECT LOWER(pi.medicine_name) AS lname, pi.dosage, pi.frequency, pi.duration, pi.instructions,
    ROW_NUMBER() OVER (PARTITION BY LOWER(pi.medicine_name) ORDER BY pi.id DESC) AS rn
    FROM prescription_items pi
    ) x ON x.lname = LOWER(m.name) AND x.rn = 1
    SET m.default_dosage = NULLIF(TRIM(x.dosage), ''),
        m.default_frequency = NULLIF(TRIM(x.frequency), ''),
        m.default_duration = NULLIF(TRIM(x.duration), ''),
        m.default_instructions = NULLIF(TRIM(x.instructions), '');