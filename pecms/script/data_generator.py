import random

n = 1000000
file_name = "data.sql"
statuses = ["OUTBOX", "SENT", "RECEIVED", "ERROR"]

with open(file_name, "w", encoding="utf-8") as f:
    for i in range(1, n + 1):
        status = random.choice(statuses)
        f.write(
            f"INSERT INTO pec_emails (from_email, to_email, subject, body, attachments, created_at, updated_at, deleted_at, status) VALUES ('sender{i}@pec.it', 'recipient{i}@pec.it', 'Subject {i}', 'Body {i}', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, NULL, '{status}');\n"
        )

print(f"{n} generated rows in '{file_name}'")
