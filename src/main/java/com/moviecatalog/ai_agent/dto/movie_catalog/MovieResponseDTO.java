package com.moviecatalog.ai_agent.dto.movie_catalog;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MovieResponseDTO {

    Long id;
    String title;
    String description;
    Integer releaseYear;
    Integer durationMinutes;
    String ageRating;
    String status;
    LocalDateTime createdAt;
    List<MovieDirectorResponseDTO> directors;
    List<MovieActorResponseDTO> actors;
}
