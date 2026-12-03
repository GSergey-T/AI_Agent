package com.moviecatalog.ai_agent.dto.movie_catalog;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
public class MovieRequestDTO {
    
    String title;
    String description;
    Integer releaseYear;
    Integer durationMinutes;
    String ageRating;
    String status;
    List<Long> directorIds;
    List<MovieActorRequestDTO> actors;
}
