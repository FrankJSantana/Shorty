package com.frank.urlshortener.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UrlResponse {
    private String originalUrl;
    private String shortUrl;
    private String shortCode;
    private long clickCount;
}
