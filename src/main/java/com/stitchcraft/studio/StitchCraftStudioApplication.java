package com.stitchcraft.studio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * StitchCraft Studio - Main Application
 *
 * A dual-layer multi-agent system for managing a sewing/crafts business.
 *
 * Build-Time Layer: AI agents that construct the application
 * Runtime Layer: AI agents that provide intelligent business operations
 */
@SpringBootApplication
public class StitchCraftStudioApplication {

    public static void main(String[] args) {
        SpringApplication.run(StitchCraftStudioApplication.class, args);
    }
}
