package com.Project;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Application started");
        for (int i = 1; i <= 5; i++) {
            logger.debug("Value of i: {}", i);
        }
        logger.info("Application finished");
    }
}
