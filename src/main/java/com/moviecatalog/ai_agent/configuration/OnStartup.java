package com.moviecatalog.ai_agent.configuration;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import java.util.Arrays;

@Configuration
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class OnStartup implements ApplicationRunner {

    Environment environment;

    public OnStartup(Environment environment) {
        this.environment = environment;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        String apiKey = environment.getProperty("DEEPSEEK_API_KEY");

        String[] activeProfiles = environment.getActiveProfiles();
        String profiles = activeProfiles.length > 0
                ? Arrays.toString(activeProfiles)
                : Arrays.toString(environment.getDefaultProfiles()) + " (default)";

        boolean apiKeyConfigured = apiKey != null && !apiKey.isBlank();

        log.info("""

                ========================================
                     AI AGENT APPLICATION STARTED
                ========================================
                Active profiles: {}
                Chat model: {}
                DeepSeek API key configured: {}
                ========================================
                """,
                profiles,
                environment.getProperty("spring.ai.model.chat"),
                apiKeyConfigured);
    }
}
