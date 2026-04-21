DROP TABLE IF EXISTS time_records;
DROP TABLE IF EXISTS tasks;

CREATE TABLE tasks (
   id BIGSERIAL PRIMARY KEY,
   title VARCHAR(255) NOT NULL,
   description TEXT,
   status VARCHAR(50) DEFAULT 'NEW',
   created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE time_records (
   id BIGSERIAL PRIMARY KEY,
   employee_id BIGINT NOT NULL,
   task_id BIGINT REFERENCES tasks(id),
   start_time TIMESTAMP NOT NULL,
   end_time TIMESTAMP,
   description TEXT
);