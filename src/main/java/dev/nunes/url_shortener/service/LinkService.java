package dev.nunes.url_shortener.service;

import dev.nunes.url_shortener.dto.response.LinkResponse;
import dev.nunes.url_shortener.model.Link;
import dev.nunes.url_shortener.repository.LinkRepository;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LinkService {

    @Autowired
    private LinkRepository linkRepository;

    public LinkResponse shortenUrl(String originalUrl) {
        Link link = new Link();
        link.setOriginalUrl(originalUrl);
        link.setShortUrl(generateShortUrl());
        link.setCreatedAt(LocalDateTime.now());
        linkRepository.save(link);

        LinkResponse response = new LinkResponse();
        response.setOriginalUrl(link.getOriginalUrl());
        response.setShortUrl(link.getShortUrl());

        return response;
    }

    private String generateShortUrl() {
       try {
           String shortUrl = RandomStringUtils.randomAlphanumeric(5, 10);
           return shortUrl;
       } catch (Exception e) {
           throw new RuntimeException("Error generating short URL", e);
       }
    }

    public String getOriginalUrl(String shortUrl) {
        Link link = linkRepository.findByShortUrl(shortUrl);
        if (link != null) {
            return link.getOriginalUrl();
        } else {
            throw new RuntimeException("Short URL not found");
        }
    }

}
