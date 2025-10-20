package com.example.shortenurl.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data

@Entity
public class ShortenedUrl extends BaseModel {
    private String originalUrl;
    private String shortUrl;
    private long expiresAt;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(mappedBy = "shortenedUrl", cascade = CascadeType.ALL)
    private List<UrlAccessLog> accessLogs;

}
