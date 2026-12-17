-- Flyway V2: advanced database objects.
-- Safe for the existing project database, where these objects were created manually.
-- The materialized view and procedure are dropped/recreated to avoid "already exists".

CREATE OR REPLACE VIEW vw_conference_paper_details AS
SELECT
    c.conference_id,
    c.name AS conference_name,
    c.city,
    c.country,
    s.session_id,
    s.title AS session_title,
    s.room_name,
    p.paper_id,
    p.title AS paper_title,
    p.status AS paper_status,
    p.submission_date,
    w.author_order,
    pt.participant_id,
    pt.first_name,
    pt.last_name,
    pt.email
FROM conference c
LEFT JOIN session s
    ON s.conference_id = c.conference_id
LEFT JOIN paper p
    ON p.conference_id = c.conference_id
   AND (p.session_id = s.session_id OR p.session_id IS NULL)
LEFT JOIN writes w
    ON w.paper_id = p.paper_id
LEFT JOIN participant pt
    ON pt.participant_id = w.participant_id;

DROP MATERIALIZED VIEW IF EXISTS mv_conference_paper_status_counts;
CREATE MATERIALIZED VIEW mv_conference_paper_status_counts AS
SELECT
    c.conference_id,
    c.name AS conference_name,
    p.status AS paper_status,
    COUNT(p.paper_id)::BIGINT AS paper_count
FROM conference c
LEFT JOIN paper p
    ON p.conference_id = c.conference_id
GROUP BY c.conference_id, c.name, p.status;

CREATE OR REPLACE FUNCTION fn_count_papers_by_conference(p_conference_id INTEGER)
RETURNS BIGINT
LANGUAGE plpgsql
AS $$
DECLARE
    v_count BIGINT;
BEGIN
    SELECT COUNT(*)
      INTO v_count
      FROM paper
     WHERE conference_id = p_conference_id;
    RETURN v_count;
END;
$$;

DROP PROCEDURE IF EXISTS sp_add_paper_to_session(INTEGER, INTEGER);
CREATE PROCEDURE sp_add_paper_to_session(
    p_paper_id INTEGER,
    p_session_id INTEGER
)
LANGUAGE plpgsql
AS $$
DECLARE
    v_paper_conference_id INTEGER;
    v_session_conference_id INTEGER;
BEGIN
    SELECT conference_id
      INTO v_paper_conference_id
      FROM paper
     WHERE paper_id = p_paper_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Paper ID % does not exist', p_paper_id;
    END IF;

    SELECT conference_id
      INTO v_session_conference_id
      FROM session
     WHERE session_id = p_session_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Session ID % does not exist', p_session_id;
    END IF;

    IF v_paper_conference_id <> v_session_conference_id THEN
        RAISE EXCEPTION
            'Paper % and session % belong to different conferences',
            p_paper_id, p_session_id;
    END IF;

    UPDATE paper
       SET session_id = p_session_id
     WHERE paper_id = p_paper_id;
END;
$$;

CREATE INDEX IF NOT EXISTS idx_paper_conference_status
    ON paper (conference_id, status);
