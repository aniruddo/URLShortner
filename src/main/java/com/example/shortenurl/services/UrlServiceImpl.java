package com.example.shortenurl.services;

import com.example.shortenurl.exceptions.UrlNotFoundException;
import com.example.shortenurl.exceptions.UserNotFoundException;
import com.example.shortenurl.models.*;
import com.example.shortenurl.repositories.*;
import com.example.shortenurl.utils.ShortUrlGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UrlServiceImpl implements UrlService {
    @Autowired
    ShortUrlGenerator shortUrlGenerator;
    @Autowired
    private ShortenedUrlRepository shortenedUrlRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UrlAccessLogRepository urlAccessLogRepository;
    //init the repos using a constructor and autowire it.



    @Override

    public ShortenedUrl shortenUrl(String url, int userId) throws UserNotFoundException {

        Optional<User> userOptional = userRepository.findById(userId);

        if (userOptional.isEmpty()) {

            throw new UserNotFoundException("User not found!");

        }

        int day = switch (userOptional.get().getUserPlan()) {

            case FREE -> 1;

            case TEAM -> 7;

            case BUSINESS -> 30;

            case ENTERPRISE -> 365;

        };

        long planTime = day * 24L * 60 * 60 * 1000;

        ShortenedUrl shortenedUrl = new ShortenedUrl();

        shortenedUrl.setOriginalUrl(url);

        shortenedUrl.setShortUrl(ShortUrlGenerator.generateShortUrl());

        shortenedUrl.setExpiresAt(System.currentTimeMillis() + planTime);

        shortenedUrl.setUser(userOptional.get());

        return shortenedUrlRepository.save(shortenedUrl);

    }



    @Override

    public String resolveShortenedUrl(String shortUrl) throws UrlNotFoundException {

        Optional<ShortenedUrl> urlOptional = shortenedUrlRepository.findByShortUrl(shortUrl);

        if (urlOptional.isEmpty()) {

            throw new UrlNotFoundException("Url not found!");

        }

        ShortenedUrl registeredUrl = urlOptional.get();

        if (registeredUrl.getExpiresAt() < System.currentTimeMillis()) {

            throw new UrlNotFoundException("Url has expired!");

        }

        UrlAccessLog urlAccessLog = new UrlAccessLog();

        urlAccessLog.setShortenedUrl(registeredUrl);

        urlAccessLog.setAccessedAt(System.currentTimeMillis());

        urlAccessLogRepository.save(urlAccessLog);

        return registeredUrl.getOriginalUrl();

    }

}