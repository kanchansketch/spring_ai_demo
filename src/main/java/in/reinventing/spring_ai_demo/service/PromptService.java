package in.reinventing.spring_ai_demo.service;

import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class PromptService {

    private final ResourceLoader resourceLoader;

    public PromptService(ResourceLoader resourceLoader) {
        this.resourceLoader = resourceLoader;
    }

    public String render(
            String location,
            Map<String, Object> variables) {

        Resource resource =
            resourceLoader.getResource(
                "classpath:prompts/" + location
            );

        PromptTemplate template =
            new PromptTemplate(resource);

        return template.render(variables);
    }
}