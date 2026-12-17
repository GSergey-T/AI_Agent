package com.moviecatalog.ai_agent.service;

import com.moviecatalog.ai_agent.dto.api.AgentResponse;
import com.moviecatalog.ai_agent.promt.Constants;
import com.moviecatalog.ai_agent.dto.api.ChatRequest;
import com.moviecatalog.ai_agent.tool.AgentTool;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Set;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ChatService {

    ChatClient chatClient;
    List<AgentTool> tools;
    Validator validator;

    public ChatService(ChatClient chatClient, List<AgentTool> tools, Validator validator) {
        this.chatClient = chatClient;
        this.tools = tools;
        this.validator = validator;
    }

    public AgentResponse sendMessage(ChatRequest request) {
        AgentResponse response = chatClient.prompt()
                .system(Constants.SYSTEM_PROMPT_V2)
                .user(request.getMessage())
                .tools(tools)
                .advisors(SessionAdvisors.session(request.getConversationId()))
                .call()
                .entity(AgentResponse.class);

        Set<ConstraintViolation<AgentResponse>> violations = validator.validate(response);

        if (!violations.isEmpty())
            throw new ConstraintViolationException("Invalid response from LLM", violations);
        
        return response;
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
}
