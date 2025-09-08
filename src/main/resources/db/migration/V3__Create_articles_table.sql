CREATE TABLE articles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    sub_title VARCHAR(255),
    article_image VARCHAR(255),
    article_type ENUM('TEXT', 'AUDIO', 'VIDEO') NOT NULL,
    description TEXT,
    media_url VARCHAR(255),
    category_id BIGINT,
    author_id BIGINT,
    publish_date DATE,
    FOREIGN KEY (category_id) REFERENCES categories(id),
    FOREIGN KEY (author_id) REFERENCES authors(id)
);