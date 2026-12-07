package in.reinventing.spring_ai_demo.service;

import in.reinventing.spring_ai_demo.Config.PromptConfig;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.DefaultResourceLoader;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class PromptServiceTest {

    private PromptService promptService;

    @BeforeEach
    void setUp() {
        promptService = new PromptService(new DefaultResourceLoader());
    }

    @Test
    void shouldRenderSystemPromptWithDynamicVariable() {
        String rendered = promptService.render(
                String.format("chat/%s-%s.st", PromptConfig.SYSTEM_PROMPT_ID, PromptConfig.SYSTEM_PROMPT_VERSION),
                Map.of("responseStyle", "Concise and direct")
        );

        assertTrue(rendered.contains("Concise and direct"));
        assertFalse(rendered.contains("{responseStyle}"));
    }

    @Test
    void shouldRenderTopicPromptForSelectedDifficulty() {
        String rendered = promptService.render(
                String.format("learning/%s-%s.st", PromptConfig.USER_PROMPT_ID, PromptConfig.USER_PROMPT_VERSION),
                Map.of(
                        "topic", "CompletableFuture",
                        "level", "Intermediate",
                        "technology", "Java 21"
                )
        );

        assertTrue(rendered.contains("CompletableFuture"));
        assertTrue(rendered.contains("Intermediate"));
        assertTrue(rendered.contains("Java 21"));
        assertFalse(rendered.contains("{topic}"));
        assertFalse(rendered.contains("{level}"));
        assertFalse(rendered.contains("{technology}"));
    }

    @Test
    void shouldFailWhenTemplateDoesNotExist() {
        assertThrows(Exception.class, () ->
                promptService.render("learning/non-existent-v99.st", Map.of())
        );
    }
}