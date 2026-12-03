package com.moviecatalog.ai_agent.tool;

import com.moviecatalog.ai_agent.dto.MovieSearchCriteriaDTO;
import com.moviecatalog.ai_agent.dto.movie_catalog.MovieResponseDTO;
import com.moviecatalog.ai_agent.rest.MovieCatalogClient;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class MovieTools implements AgentTool {

    MovieCatalogClient movieCatalogClient;

    public MovieTools(MovieCatalogClient movieCatalogClient) {
        this.movieCatalogClient = movieCatalogClient;
    }

    @Tool(description = """
            Get the complete list of movies from the movie catalog.
            Use this tool when the user asks to show, list, or get movies from the catalog.
            """)
    public List<MovieResponseDTO> getAllMovies() {
        log.info("Get all movies");
        List<MovieResponseDTO> movies = movieCatalogClient.getAllMovies();
        log.info("Received {} movies from Movie Catalog", movies.size());
        return movies;
    }

    @Tool(name = "searchMoviesByReleaseYearAndDuration", description = """
            Search movies in the movie catalog.
            
            Use this tool when the user asks to find movies
            by release year or duration.
            
            Parameters:
            - releaseYearFrom: minimum release year, inclusive.
            - releaseYearTo: maximum release year, inclusive.
            - minDurationMinutes: minimum movie duration, inclusive.
            - maxDurationMinutes: maximum movie duration, inclusive.
            
            If a criterion is not specified, pass null.
            """
    )
    public List<MovieResponseDTO> searchMoviesByReleaseYearAndDuration(
            @ToolParam(description = "Minimum release year, or null if unspecified")
            Integer releaseYearFrom,

            @ToolParam(description = "Maximum release year, or null if unspecified")
            Integer releaseYearTo,

            @ToolParam(description = "Minimum duration in minutes, or null if unspecified")
            Integer durationFrom,

            @ToolParam(description = "Maximum duration in minutes, or null if unspecified")
            Integer durationTo) {

        log.info("Searching movies by criteria: releaseYearFrom={}, releaseYearTo={}, durationFrom={}, durationTo={}",
                releaseYearFrom,
                releaseYearTo,
                durationFrom,
                durationTo
        );

        MovieSearchCriteriaDTO criteria = new MovieSearchCriteriaDTO(releaseYearFrom, releaseYearTo, durationFrom, durationTo);

        List<MovieResponseDTO> result = movieCatalogClient.getByCriteria(criteria);

        log.info("Found {} movies", result.size());
        
        return result;
    }
}
