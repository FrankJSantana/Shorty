package com.frank.urlshortener.controller;

import com.frank.urlshortener.dto.UrlRequest;
import com.frank.urlshortener.dto.UrlResponse;
import com.frank.urlshortener.model.Url;
import com.frank.urlshortener.service.UrlService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@Tag(name = "URL Shortener", description = "Endpoints for shortening URLs and redirecting")
public class UrlController {

    private final UrlService urlService;

    @PostMapping("/api/shorten")
    @Operation(summary = "Create a short URL", description = "Receives a long URL and returns a shortened code and URL")
    public ResponseEntity<UrlResponse> shortenUrl(@RequestBody UrlRequest request) {
        Url url = urlService.shortenUrl(request.getUrl());

        UrlResponse response = UrlResponse.builder()
                .originalUrl(url.getOriginalUrl())
                .shortCode(url.getShortCode())
                .shortUrl(org.springframework.web.servlet.support.ServletUriComponentsBuilder.fromCurrentContextPath()
                        .path("/" + url.getShortCode()).toUriString())
                .clickCount(url.getClickCount())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{shortCode:[a-zA-Z0-9]{6}}")
    @Operation(summary = "Redirect to original URL", description = "Receives a short code and redirects the user to the original long URL")
    public void redirectToOriginalUrl(@PathVariable String shortCode, HttpServletResponse response) throws IOException {
        urlService.getOriginalUrl(shortCode)
                .ifPresentOrElse(url -> {
                    try {
                        response.sendRedirect(url.getOriginalUrl());
                    } catch (IOException e) {
                        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                    }
                }, () -> response.setStatus(HttpServletResponse.SC_NOT_FOUND));
    }
}
