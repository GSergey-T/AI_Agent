package com.moviecatalog.ai_agent.dto;

import lombok.*;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
public class MovieToolResult {

    String title;
    Integer releaseYear;
    Integer durationMinutes;
}
