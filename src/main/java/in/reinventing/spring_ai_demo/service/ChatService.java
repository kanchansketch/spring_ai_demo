package in.reinventing.spring_ai_demo.service;

import in.reinventing.spring_ai_demo.model.ChatRequest;
import in.reinventing.spring_ai_demo.model.ChatResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public ChatResponse chat(ChatRequest request){
        return this.chatClient.prompt().system("""
                You are a Technical Expert that answer in what, How, When, Pros, Cons format with 4-5 line max for each.
                """).user(request.message()).call().entity(ChatResponse.class);
    }
}
