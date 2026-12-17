package com.moviecatalog.ai_agent.dto.api;

import com.moviecatalog.ai_agent.enums.ResponseStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AgentResponse {

    @NotBlank
    String answer;
    
    @NotNull
    ResponseStatus status;
    
    @NotNull
    List<@NotNull @Valid MovieInfo> movies = new ArrayList<>();
}
