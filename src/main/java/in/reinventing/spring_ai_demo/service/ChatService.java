package in.reinventing.spring_ai_demo.service;

import in.reinventing.spring_ai_demo.model.ChatRequest;
import in.reinventing.spring_ai_demo.model.ChatResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.api.MemoryAdvisor;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public ChatResponse chat(ChatRequest request){
        System.out.println("BEFORE -> id=" + request.conversationId() + ", msg=" + request.message());
        ChatResponse response = this.chatClient.prompt()
                .user(request.message())
                .advisors(SessionAdvisors.session(request.conversationId()))
                .call()
                .entity(ChatResponse.class);
        System.out.println("AFTER  -> id=" + request.conversationId() + ", resp=" + response);
        return response;
    }
}
