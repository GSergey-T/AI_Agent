package com.moviecatalog.ai_agent.service;

import com.moviecatalog.ai_agent.promt.Constants;
import com.moviecatalog.ai_agent.dto.api.ChatRequest;
import com.moviecatalog.ai_agent.dto.api.ChatResponse;
import com.moviecatalog.ai_agent.tool.AgentTool;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ChatService {

    ChatClient chatClient;
    List<AgentTool> tools;

    public ChatService(ChatClient chatClient, List<AgentTool> tools) {
        this.chatClient = chatClient;
        this.tools = tools;
    }

    public ChatResponse sendMessage(ChatRequest request) {
        String answer = chatClient.prompt()
                .system(Constants.SYSTEM_PROMPT_V2)
                .user(request.getMessage())
                .tools(tools)
                .advisors(SessionAdvisors.session(request.getConversationId()))
                .call()
                .content();
        
        return new ChatResponse(answer);
    }

    public Flux<String> streamMessage(ChatRequest request) {
        return chatClient.prompt()
                .system(Constants.SYSTEM_PROMPT_V2)
                .user(request.getMessage())
                .tools(tools)
                .advisors(SessionAdvisors.session(request.getConversationId()))
                .stream()
                .content();
    }

//    public MovieSearchCriteria extractMovieCriteria(ChatRequest request) {
//        return chatClient.prompt()
//                .system("""
//                    Extract movie search criteria from the user's message.
//                    Return releaseYearFrom and maxDurationMinutes.
//                    If a value is not specified, return null.
//                    """)
//                .advisors(SessionAdvisors.session(request.getConversationId()))
//                .user(request.getMessage())
//                .call()
//                .entity(MovieSearchCriteria.class);
//    }
}
