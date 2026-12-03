package com.moviecatalog.ai_agent.dto.movie_catalog;

import lombok.*;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class MovieActorResponseDTO {

    Long id;
    String firstName;
    String lastName;
    String characterName;
}
