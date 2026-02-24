CREATE TABLE inspection_task (
    id BIGSERIAL PRIMARY KEY,
    task_no VARCHAR(64) UNIQUE NOT NULL,
    task_type VARCHAR(32) NOT NULL, -- ENTRUST / SUPERVISION
    client_org_id BIGINT,
    entrust_agreement_no VARCHAR(128),
    sampling_form_no VARCHAR(128),
    status VARCHAR(32) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE sample (
    id BIGSERIAL PRIMARY KEY,
    task_id BIGINT NOT NULL REFERENCES inspection_task(id),
    sample_code VARCHAR(64) UNIQUE NOT NULL,
    product_name VARCHAR(128) NOT NULL,
    model VARCHAR(64),
    quantity NUMERIC(12,2),
    unit VARCHAR(32),
    received_at TIMESTAMP
);

CREATE TABLE raw_record (
    id BIGSERIAL PRIMARY KEY,
    sample_id BIGINT NOT NULL REFERENCES sample(id),
    project_code VARCHAR(64) NOT NULL,
    raw_data JSONB NOT NULL,
    recorder_id BIGINT,
    recorded_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE calc_result (
    id BIGSERIAL PRIMARY KEY,
    raw_record_id BIGINT NOT NULL REFERENCES raw_record(id),
    result_data JSONB NOT NULL,
    final_judgement VARCHAR(16) NOT NULL,
    calculated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE inspection_report (
    id BIGSERIAL PRIMARY KEY,
    report_no VARCHAR(64) UNIQUE NOT NULL,
    sample_id BIGINT NOT NULL REFERENCES sample(id),
    report_status VARCHAR(32) NOT NULL,
    report_pdf_url VARCHAR(512),
    approved_by BIGINT,
    approved_at TIMESTAMP
);
