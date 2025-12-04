package org.example.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Log {

    private static final Logger log = LoggerFactory.getLogger("TESTS");

    public static void info(String msg) {
        log.info(msg);
    }

    public static void step(String msg) {
        log.info("[STEP] {}", msg);
    }

    public static void pass(String msg) {
        log.info("[PASS] {}", msg);
    }

    public static void fail(String msg) {
        log.error("[FAIL] {}", msg);
    }
}
