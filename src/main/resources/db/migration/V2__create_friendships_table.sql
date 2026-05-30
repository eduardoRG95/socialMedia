CREATE TABLE friendships (
         id          BIGSERIAL  NOT NULL,
         sender_id   BIGSERIAL  NOT NULL,
         receiver_id BIGSERIAL  NOT NULL,
         status      VARCHAR(20)  NOT NULL DEFAULT 'PENDING',
         created_at  TIMESTAMP    NOT NULL DEFAULT NOW(),

         CONSTRAINT pk_friendships PRIMARY KEY (id),
         CONSTRAINT fk_friendships_sender   FOREIGN KEY (sender_id)   REFERENCES users(id),
         CONSTRAINT fk_friendships_receiver FOREIGN KEY (receiver_id) REFERENCES users(id),
         CONSTRAINT uq_friendships_sender_receiver UNIQUE (sender_id, receiver_id)
);