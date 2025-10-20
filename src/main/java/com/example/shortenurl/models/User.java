package com.example.shortenurl.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity(name = "app_user")
public class User extends BaseModel{
    private String name;
    private String email;
    @Enumerated(EnumType.STRING)
    private UserPlan userPlan;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL) // Optional
    private List<ShortenedUrl> shortenedUrls;
}
