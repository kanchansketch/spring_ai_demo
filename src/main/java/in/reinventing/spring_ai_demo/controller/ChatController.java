package in.reinventing.spring_ai_demo.controller;

import in.reinventing.spring_ai_demo.model.ChatRequest;
import in.reinventing.spring_ai_demo.model.ChatResponse;
import in.reinventing.spring_ai_demo.service.ChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request){
        return this.chatService.chat(request);
    }
}
