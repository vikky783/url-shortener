package com.vikky.shortener.service;

import com.vikky.shortener.domain.UrlMapping;
import com.vikky.shortener.domain.UrlMappingRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UrlService {

    private final UrlMappingRepository repository;
    private final CodeGenerator codeGenerator;

    public UrlService(UrlMappingRepository repository, CodeGenerator codeGenerator) {
        this.repository = repository;
        this.codeGenerator = codeGenerator;
    }

    /** Create flow: generate a new code, store code -> long URL. */
    public UrlMapping shorten(String longUrl) {
        String code = codeGenerator.nextCode();
        return repository.save(new UrlMapping(code, longUrl));
    }

    /** Redirect flow (v1): straight to the database. A cache comes in a later step. */
    public Optional<String> resolve(String code) {
        return repository.findById(code).map(UrlMapping::getLongUrl);
    }
}
