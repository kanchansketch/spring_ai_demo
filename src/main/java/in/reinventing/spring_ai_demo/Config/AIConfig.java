package in.reinventing.spring_ai_demo.Config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AIConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder, SessionService sessionService){
        return builder .defaultSystem("""
                You are a professional technical assistant.
                Answer accurately and clearly.
                Use previous conversation context
                when relevant.
                """)
                .defaultAdvisors(
                        SessionAdvisors.builder(sessionService).build()
                )
                .build();
    }
}
