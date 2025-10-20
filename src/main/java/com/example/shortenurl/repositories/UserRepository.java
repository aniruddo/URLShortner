package com.example.shortenurl.repositories;
import java.util.Optional;

import com.example.shortenurl.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    public Optional<User> findById(long id);
    public User save(User user);
}