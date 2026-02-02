package com.frank.urlshortener.service;

import com.frank.urlshortener.model.Url;
import com.frank.urlshortener.repository.UrlRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class UrlService {

    private final UrlRepository urlRepository;
    private final Random random = new Random();
    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int CODE_LENGTH = 6;

    @Transactional
    public Url shortenUrl(String originalUrl) {
        // Check if URL already exists
        return urlRepository.findByOriginalUrl(originalUrl)
                .orElseGet(() -> {
                    String shortCode = generateUniqueShortCode();
                    Url url = Url.builder()
                            .originalUrl(originalUrl)
                            .shortCode(shortCode)
                            .clickCount(0)
                            .build();
                    return urlRepository.save(url);
                });
    }

    @Transactional
    public Optional<Url> getOriginalUrl(String shortCode) {
        return urlRepository.findByShortCode(shortCode)
                .map(url -> {
                    url.setClickCount(url.getClickCount() + 1);
                    return urlRepository.save(url);
                });
    }

    private String generateUniqueShortCode() {
        String code;
        do {
            code = generateCode();
        } while (urlRepository.findByShortCode(code).isPresent());
        return code;
    }

    private String generateCode() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < CODE_LENGTH; i++) {
            sb.append(ALPHABET.charAt(random.nextInt(ALPHABET.length())));
        }
        return sb.toString();
    }
}
