package com.moviecatalog.ai_agent;

import com.moviecatalog.ai_agent.dto.api.AgentResponse;
import com.moviecatalog.ai_agent.dto.api.MovieInfo;
import com.moviecatalog.ai_agent.enums.ResponseStatus;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AgentResponseValidationTest {

    @Test
    void shouldDetectInvalidFields() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {

            Validator validator = factory.getValidator();

            AgentResponse response = new AgentResponse()
                    .setAnswer(" ")
                    .setStatus(null)
                    .setMovies(Arrays.asList(
                            new MovieInfo()
                                    .setTitle(" ")
                                    .setReleaseYear(-100),
                            null
                    ));

            Set<ConstraintViolation<AgentResponse>> violations = validator.validate(response);

            violations.forEach(violation ->
                    System.out.println(
                            violation.getPropertyPath()
                                    + " -> "
                                    + violation.getMessage()
                    )
            );

            assertEquals(5, violations.size());
        }
    }

    @Test
    void shouldRejectNullMoviesList() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {

            Validator validator = factory.getValidator();

            AgentResponse response = new AgentResponse()
                    .setAnswer("Test")
                    .setStatus(ResponseStatus.SUCCESS)
                    .setMovies(null);

            Set<ConstraintViolation<AgentResponse>> violations =
                    validator.validate(response);

            assertEquals(1, violations.size());

            violations.forEach(violation ->
                    System.out.println(
                            violation.getPropertyPath()
                                    + " -> "
                                    + violation.getMessage()
                    )
            );
        }
    }
}
