package in.reinventing.spring_ai_demo.controller;

import in.reinventing.spring_ai_demo.model.ChatRequest;
import in.reinventing.spring_ai_demo.model.ChatResponse;
import in.reinventing.spring_ai_demo.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {
        ChatResponse response = chatService.chat(request);
        System.out.println("CONTROLLER OUT -> id=" + request.conversationId() + ", answer=" + response.answer());
        return response;
    }
}