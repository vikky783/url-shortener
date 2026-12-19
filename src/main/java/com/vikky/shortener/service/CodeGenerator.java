package com.vikky.shortener.service;

import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicLong;

/**
 * v1: a counter in memory, turned into Base62.
 *
 * Starting at 62^6 means the very first code is already 7 characters long ("1000000"),
 * so every code has the same length.
 *
 * KNOWN LIMITATION (we fix this in a later step): the counter lives inside ONE running
 * instance. Restart the app, or run two instances behind a load balancer, and they will
 * hand out the same codes.
 */
@Component
public class CodeGenerator {

    private static final long START = 56_800_235_584L; // 62^6

    private final AtomicLong counter = new AtomicLong(START);

    public String nextCode() {
        return Base62.encode(counter.getAndIncrement());
    }
}
