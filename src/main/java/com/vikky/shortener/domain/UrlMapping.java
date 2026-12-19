package com.vikky.shortener.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

/** One short link: the code is the primary key, because every redirect looks it up by code. */
@Entity
@Table(name = "url_mapping")
public class UrlMapping {

    @Id
    @Column(length = 16)
    private String code;

    @Column(nullable = false, length = 2048)
    private String longUrl;

    @Column(nullable = false)
    private Instant createdAt;

    protected UrlMapping() {
        // for JPA
    }

    public UrlMapping(String code, String longUrl) {
        this.code = code;
        this.longUrl = longUrl;
        this.createdAt = Instant.now();
    }

    public String getCode() { return code; }
    public String getLongUrl() { return longUrl; }
    public Instant getCreatedAt() { return createdAt; }
}
