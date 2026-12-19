package com.vikky.shortener.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Base62Test {

    @Test
    void singleDigits() {
        assertEquals("0", Base62.encode(0));
        assertEquals("9", Base62.encode(9));
        assertEquals("a", Base62.encode(10));
        assertEquals("Z", Base62.encode(61));
    }

    @Test
    void carriesIntoTheNextDigit() {
        assertEquals("10", Base62.encode(62));       // like 10 in decimal
        assertEquals("ZZ", Base62.encode(3_843));    // 62*62 - 1
        assertEquals("100", Base62.encode(3_844));   // 62^2
    }

    @Test
    void sevenCharacterCodes() {
        assertEquals("1000000", Base62.encode(56_800_235_584L));    // 62^6: our counter's start
        assertEquals("ZZZZZZZ", Base62.encode(3_521_614_606_207L)); // 62^7 - 1: the last 7-char code
    }
}
