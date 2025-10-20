package com.example.shortenurl.controllers;

import com.example.shortenurl.dtos.*;
import com.example.shortenurl.exceptions.UserNotFoundException;
import com.example.shortenurl.models.ShortenedUrl;
import com.example.shortenurl.services.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class UrlController {
    @Autowired
    private UrlService urlService;
    //init url service using constructor and auto wire it
    public ShortenUrlResponseDto shortenUrl(@RequestBody ShortenUrlRequestDto requestDto) {
        ShortenUrlResponseDto responseDto = new ShortenUrlResponseDto();
        try {
            ShortenedUrl shortenedUrl = urlService.shortenUrl(
                    requestDto.getOriginalUrl(), requestDto.getUserId()
            );
            responseDto.setShortUrl(shortenedUrl.getShortUrl());
            responseDto.setStatus(ResponseStatus.SUCCESS);
            responseDto.setExpiresAt(shortenedUrl.getExpiresAt());
        } catch (UserNotFoundException e) {
            responseDto.setStatus(ResponseStatus.FAILURE);
        } catch (Exception e) {
            responseDto.setStatus(ResponseStatus.FAILURE);
        }
        return responseDto;
    }


    public ResolveShortenUrlResponseDto resolveShortenedUrl(ResolveShortenUrlRequestDto requestDto) {
        ResolveShortenUrlResponseDto responseDto = new ResolveShortenUrlResponseDto();
        try {
            String shortenedUrl = urlService.resolveShortenedUrl(requestDto.getShortenUrl());
            responseDto.setOriginalUrl(shortenedUrl);
            responseDto.setStatus(ResponseStatus.SUCCESS);
        } catch (Exception e) {
            responseDto.setStatus(ResponseStatus.FAILURE);
        }
        return responseDto;
    }


}