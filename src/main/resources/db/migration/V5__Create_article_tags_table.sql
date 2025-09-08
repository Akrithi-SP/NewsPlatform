CREATE TABLE article_tag (
    article_id INTEGER REFERENCES article(id),
    tag_id INTEGER REFERENCES tag(id),
    PRIMARY KEY (article_id, tag_id)
);