-- Services
INSERT INTO services (id, description, created_at, updated_at, deleted_at) VALUES ('PEC', 'PEC Service', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, null);
INSERT INTO services (id, description, created_at, updated_at, deleted_at) VALUES ('CONSERVATION', 'Conservation Service', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, null);
INSERT INTO services (id, description, created_at, updated_at, deleted_at) VALUES ('DIGITAL_SIGN', 'Digital Sign Service', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, null);

-- Roles
INSERT INTO roles (id, description, created_at, updated_at, deleted_at) VALUES ('USER', 'Common user', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, null);
INSERT INTO roles (id, description, created_at, updated_at, deleted_at) VALUES ('ADMIN', 'Administrator user', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, null);

-- Preferences
INSERT INTO preferences (id, description, created_at, updated_at, deleted_at) VALUES ('SEMANTIC_INDEX', 'Semantic index user preference', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, null);

-- Users
INSERT INTO users (id, username, email, password, created_at, updated_at, deleted_at) VALUES (0, 'marte.vfalcone', 'marte.vfalcone@gmail.com', '$2a$12$//v7x/uhg6PXsQoPg7zL9OITOAYM9JaSrv2kL9FPX2wEBVlht9IIm', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, null);

-- User roles
INSERT INTO user_role (user_id, role_id, created_at, updated_at, deleted_at) VALUES (0,'ADMIN', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, null); -- pw: s3cretp4ssword
