package com.moviecatalog.ai_agent.service;

import com.moviecatalog.ai_agent.dto.api.AgentResponse;
import com.moviecatalog.ai_agent.dto.api.ChatRequest;
import com.moviecatalog.ai_agent.enums.ResponseStatus;
import com.moviecatalog.ai_agent.promt.Constants;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ai.chat.client.ChatClient;

import java.util.List;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ChatServiceTest {

    @Mock(answer = Answers.RETURNS_DEEP_STUBS)
    private ChatClient chatClient;

    private ValidatorFactory validatorFactory;
    private ChatService chatService;

    @BeforeEach
    void setUp() {
        validatorFactory = Validation.buildDefaultValidatorFactory();

        Validator validator = validatorFactory.getValidator();

        chatService = new ChatService(
                chatClient,
                List.of(),
                validator
        );
    }

    @AfterEach
    void tearDown() {
        validatorFactory.close();
    }

    private void mockLlmResponse(ChatRequest request, AgentResponse response) {
        when(chatClient.prompt()
                .system(eq(Constants.SYSTEM_PROMPT_V2))
                .user(eq(request.getMessage()))
                .tools(any(Object[].class))
                .advisors(any(Consumer.class))
                .call()
                .entity(AgentResponse.class)
        ).thenReturn(response);
    }

    @Test
    void shouldReturnValidAgentResponse() {
        ChatRequest request = new ChatRequest()
                .setConversationId("test-session")
                .setMessage("Hello");

        AgentResponse expected = new AgentResponse()
                .setAnswer("Hello! How can I help?")
                .setStatus(ResponseStatus.SUCCESS)
                .setMovies(List.of());

        mockLlmResponse(request, expected);

        AgentResponse actual = chatService.sendMessage(request);

        assertSame(expected, actual);
    }

    @Test
    void shouldThrowExceptionWhenAgentResponseIsInvalid() {
        ChatRequest request = new ChatRequest()
                .setConversationId("test-session")
                .setMessage("Hello");

        AgentResponse invalidResponse = new AgentResponse()
                .setAnswer(" ")
                .setStatus(ResponseStatus.SUCCESS)
                .setMovies(List.of());

        mockLlmResponse(request, invalidResponse);

        ConstraintViolationException exception = assertThrows(
                        ConstraintViolationException.class,
                        () -> chatService.sendMessage(request)
                );

        assertEquals(1, exception.getConstraintViolations().size());

        assertEquals("answer", exception.getConstraintViolations()
                .iterator()
                .next()
                .getPropertyPath()
                .toString()
        );
    }
}