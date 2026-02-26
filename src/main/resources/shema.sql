CREATE TABLE users (
                       id          BIGSERIAL PRIMARY KEY,
                       uuid        UUID NOT NULL DEFAULT gen_random_uuid() UNIQUE,
                       email       VARCHAR(100) NOT NULL UNIQUE,
                       password    VARCHAR(255) NOT NULL,
                       name        VARCHAR(50)  NOT NULL,
                       balance     DECIMAL(15, 2) NOT NULL DEFAULT 0,
                       created_at  TIMESTAMP NOT NULL DEFAULT NOW(),
                       updated_at  TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE services (
                          id          BIGSERIAL PRIMARY KEY,
                          uuid        UUID NOT NULL DEFAULT gen_random_uuid() UNIQUE,
                          name        VARCHAR(100)   NOT NULL,
                          price       DECIMAL(15, 2) NOT NULL,
                          description TEXT,
                          created_at  TIMESTAMP NOT NULL DEFAULT NOW(),
                          updated_at  TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE reservations (
                              id          BIGSERIAL PRIMARY KEY,
                              uuid        UUID NOT NULL DEFAULT gen_random_uuid() UNIQUE,
                              user_id     BIGINT NOT NULL REFERENCES users(id),
                              service_id  BIGINT NOT NULL REFERENCES services(id),
                              status      VARCHAR(20) NOT NULL DEFAULT 'PENDING',
                              reserved_at TIMESTAMP NOT NULL,
                              created_at  TIMESTAMP NOT NULL DEFAULT NOW(),
                              updated_at  TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE payments (
                          id              BIGSERIAL PRIMARY KEY,
                          uuid            UUID NOT NULL DEFAULT gen_random_uuid() UNIQUE,
                          reservation_id  BIGINT         NOT NULL REFERENCES reservations(id),
                          amount          DECIMAL(15, 2) NOT NULL,
                          status          VARCHAR(20)    NOT NULL DEFAULT 'PENDING',
                          paid_at         TIMESTAMP,
                          created_at      TIMESTAMP NOT NULL DEFAULT NOW(),
                          updated_at      TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE refunds (
                         id          BIGSERIAL PRIMARY KEY,
                         uuid        UUID NOT NULL DEFAULT gen_random_uuid() UNIQUE,
                         payment_id  BIGINT         NOT NULL REFERENCES payments(id),
                         amount      DECIMAL(15, 2) NOT NULL,
                         reason      TEXT,
                         refunded_at TIMESTAMP NOT NULL DEFAULT NOW(),
                         created_at  TIMESTAMP NOT NULL DEFAULT NOW()
);

-- 인덱스
CREATE INDEX idx_reservations_user_id    ON reservations(user_id);
CREATE INDEX idx_reservations_service_id ON reservations(service_id);
CREATE INDEX idx_payments_reservation_id ON payments(reservation_id);
CREATE INDEX idx_refunds_payment_id      ON refunds(payment_id);

-- 샘플 데이터
INSERT INTO services (name, price, description) VALUES
                                                    ('1시간 상담', 50000, '전문가와 1시간 상담 서비스'),
                                                    ('헬스장 1일권', 15000, '헬스장 하루 이용권'),
                                                    ('회의실 대여 (2시간)', 30000, '소규모 회의실 2시간 대여');