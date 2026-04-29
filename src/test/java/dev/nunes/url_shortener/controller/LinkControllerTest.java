package dev.nunes.url_shortener.controller;

import dev.nunes.url_shortener.dto.request.ShortenUrlRequest;
import dev.nunes.url_shortener.dto.response.LinkResponse;
import dev.nunes.url_shortener.service.LinkService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class LinkControllerTest {

    @Mock
    private LinkService linkService;

    @InjectMocks
    private LinkController linkController;

    public LinkControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shortenUrl_ReturnsShortUrl() {
        ShortenUrlRequest request = new ShortenUrlRequest();
        request.setOriginalUrl("https://exemplo.com");
        LinkResponse response = new LinkResponse("abc123", "https://exemplo.com");

        when(linkService.shortenUrl("https://exemplo.com")).thenReturn(response);

        ResponseEntity<LinkResponse> result = linkController.shortenUrl(request);

        assertEquals("abc123", result.getBody().getShortUrl());
        assertEquals("https://exemplo.com", result.getBody().getOriginalUrl());
    }
}
