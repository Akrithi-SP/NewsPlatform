package com.news.platform.enums;


import lombok.Getter;

@Getter
public enum ArticleType {
    TEXT(1),
    AUDIO(2),
    VIDEO(3);

    private final int value;

    ArticleType(int value) {
        this.value = value;
    }

    public static ArticleType fromValue(int value) {
        for (ArticleType type : ArticleType.values()) {
            if (type.getValue() == value) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unexpected value: " + value);
    }
}
