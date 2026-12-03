package com.moviecatalog.ai_agent.rest;

import com.moviecatalog.ai_agent.dto.MovieSearchCriteriaDTO;
import com.moviecatalog.ai_agent.dto.movie_catalog.MovieResponseDTO;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class MovieCatalogClient {

    RestClient restClient;

    public MovieCatalogClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://localhost:8080")
                .build();
    }

    public List<MovieResponseDTO> getAllMovies() {
        return restClient.get()
                .uri("/api/movies")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }

    public List<MovieResponseDTO> getByCriteria(MovieSearchCriteriaDTO request) {
        return restClient.get()
                .uri(uriBuilder -> {
                    uriBuilder.path("/api/movies/by_criteria");

                    if (request.getReleaseYearFrom() != null)
                        uriBuilder.queryParam("releaseYearFrom", request.getReleaseYearFrom());

                    if (request.getReleaseYearTo() != null)
                        uriBuilder.queryParam("releaseYearTo", request.getReleaseYearTo());

                    if (request.getDurationFrom() != null)
                        uriBuilder.queryParam("durationFrom", request.getDurationFrom());

                    if (request.getDurationTo() != null)
                        uriBuilder.queryParam("durationTo", request.getDurationTo());

                    return uriBuilder.build();
                })
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }
}
