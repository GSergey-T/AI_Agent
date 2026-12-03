package com.moviecatalog.ai_agent.dto;

import lombok.*;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class MovieSearchCriteriaDTO {

    Integer releaseYearFrom;
    Integer releaseYearTo;
    Integer durationFrom;
    Integer durationTo;
}
