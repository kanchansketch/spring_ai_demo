package in.reinventing.spring_ai_demo.controller;

import in.reinventing.spring_ai_demo.service.LearningService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/learning")
@Validated
public class LearningController {

    private final LearningService learningService;

    public LearningController(LearningService learningService) {
        this.learningService = learningService;
    }

    public record ExplainTopicRequest(
            @NotBlank(message = "topic must not be blank")
            @Size(max = 120, message = "topic must be at most 120 characters")
            String conversationId,
            @NotBlank(message = "topic must not be blank")
            @Size(max = 120, message = "topic must be at most 120 characters")
            String topic,
            @NotBlank(message = "level must not be blank")
            @Size(max = 40, message = "level must be at most 40 characters")
            String level
    ) {}

    public record ExplainTopicResponse( String conversationId,String topic, String level, String explanation) {}

    @PostMapping("/explain")
    public ExplainTopicResponse explain(@RequestBody @Validated ExplainTopicRequest request) {
        String explanation = learningService.explainTopic(request.conversationId(), request.topic(), request.level());
        return new ExplainTopicResponse(request.conversationId().strip(),request.topic().strip(), request.level().strip(), explanation);
    }

    @GetMapping("/health")
    public String health() {
        return "Learning API ready";
    }
}