package com.vikky.shortener.api;

import com.vikky.shortener.domain.UrlMapping;
import com.vikky.shortener.service.UrlService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
public class UrlController {

    private final UrlService urlService;
    private final String baseUrl;

    public UrlController(UrlService urlService, @Value("${app.base-url}") String baseUrl) {
        this.urlService = urlService;
        this.baseUrl = baseUrl;
    }

    /** POST /api/urls  {"longUrl": "https://..."}  ->  201 Created */
    @PostMapping("/api/urls")
    public ResponseEntity<CreateUrlResponse> create(@Valid @RequestBody CreateUrlRequest request) {
        UrlMapping saved = urlService.shorten(request.longUrl());
        CreateUrlResponse body = new CreateUrlResponse(
                saved.getCode(), baseUrl + saved.getCode(), saved.getLongUrl());
        return ResponseEntity.created(URI.create(body.shortUrl())).body(body);
    }

    /** GET /{code}  ->  302 Found with Location: <long URL>, or 404 */
    @GetMapping("/{code:[0-9a-zA-Z]{1,16}}")
    public ResponseEntity<Void> redirect(@PathVariable String code) {
        return urlService.resolve(code)
                .map(longUrl -> ResponseEntity.status(HttpStatus.FOUND)
                        .header(HttpHeaders.LOCATION, longUrl)
                        .<Void>build())
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
