package in.reinventing.spring_ai_demo.service;

import in.reinventing.spring_ai_demo.Config.PromptConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.metadata.ChatResponseMetadata;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class LearningService {
    private static final Logger log = LoggerFactory.getLogger(LearningService.class);
    private final ChatClient chatClient;
    private final PromptService promptService;


    public LearningService(
            ChatClient chatClient,
            PromptService promptService) {
        this.chatClient = chatClient;
        this.promptService = promptService;
    }

    public String explainTopic(
            String conversationId,
            String topic,
            String level) {

        if (topic == null || topic.isBlank()) {
            throw new IllegalArgumentException("Topic must not be blank");
        }
        if (level == null || level.isBlank()) {
            throw new IllegalArgumentException("Difficulty level must not be blank");
        }

        String systemPrompt = promptService.render(
            String.format("chat/%s-%s.st",PromptConfig.SYSTEM_PROMPT_ID,PromptConfig.SYSTEM_PROMPT_VERSION),
            Map.of("responseStyle", "Professional and concise")
        );

        String userPrompt = promptService.render(
            String.format("learning/%s-%s.st", PromptConfig.USER_PROMPT_ID,PromptConfig.USER_PROMPT_VERSION),
            Map.of(
                "topic", topic.strip(),
                "level", level.strip(),
                "technology", "Java 21"
            )
        );

        long startNanos = System.nanoTime();
        ChatResponse chatResponse = chatClient.prompt()
                .system(systemPrompt)
                .user(userPrompt)
                .advisors(SessionAdvisors.session(conversationId))
                .call()
                .chatResponse();
        long latencyMs = (System.nanoTime() - startNanos) / 1_000_000;

        ChatResponseMetadata metadata = chatResponse != null ? chatResponse.getMetadata() : null;
        String model = (metadata != null && metadata.getModel() != null) ? metadata.getModel() : "unknown";
        Usage usage = metadata != null ? metadata.getUsage() : null;
        Integer promptTokens = usage != null ? usage.getPromptTokens() : null;
        Integer completionTokens = usage != null ? usage.getCompletionTokens() : null;
        Integer totalTokens = usage != null ? usage.getTotalTokens() : null;

        log.info(
                "LLM call completed: systemPrompt={}:{}, userPrompt={}:{}, model={}, latencyMs={}, promptTokens={}, completionTokens={}, totalTokens={}",
                PromptConfig.SYSTEM_PROMPT_ID,
                PromptConfig.SYSTEM_PROMPT_VERSION,
                PromptConfig.USER_PROMPT_ID,
                PromptConfig.USER_PROMPT_VERSION,
                model,
                latencyMs,
                promptTokens,
                completionTokens,
                totalTokens
        );

        if (chatResponse == null || chatResponse.getResult() == null || chatResponse.getResult().getOutput() == null) {
            return "";
        }
        return chatResponse.getResult().getOutput().getText();
    }
}