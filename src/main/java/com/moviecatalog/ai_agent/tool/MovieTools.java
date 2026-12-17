package com.moviecatalog.ai_agent.tool;

import com.moviecatalog.ai_agent.dto.MovieSearchCriteriaDTO;
import com.moviecatalog.ai_agent.dto.MovieToolResult;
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
            Retrieve the complete list of movies from the Movie Catalog.
            
            Use this tool when the user asks to:
            - Show all movies.
            - List all movies in the catalog.
            - Get an overview of the movie catalog.
            
            Do not use this tool when the user specifies
            filtering criteria such as release year or duration.
            Use the searchMoviesByReleaseYearAndDuration tool instead.
            """
            //            , returnDirect = true
    )
    public List<MovieToolResult> getAllMovies() {
        log.info("Get all movies");
        List<MovieResponseDTO> response = movieCatalogClient.getAllMovies();
        log.info("Received {} movies from Movie Catalog", response.size());
        List<MovieToolResult> result = response.stream()
                .map(el -> new MovieToolResult(el.getTitle(), el.getReleaseYear(), el.getDurationMinutes()))
                .toList();
        return result;
    }

    @Tool(name = "searchMoviesByReleaseYearAndDuration",
            description = """
                    Search for movies in the Movie Catalog using release year and/or duration criteria.
                    
                    Use this tool when the user asks to find movies
                    based on their release year or running time.
                    
                    Do not use this tool for filtering by title, actor,
                    director, genre, or other criteria that are not supported.
                    
                    All specified range boundaries are inclusive.
                    
                    Interpret user requests carefully:
                    - "After 2010" means releaseYearFrom = 2011.
                    - "Before 2010" means releaseYearTo = 2009.
                    - "More than 130 minutes" means minDurationMinutes = 131.
                    - "At least 130 minutes" means minDurationMinutes = 130.
                    
                    Only provide parameters corresponding to criteria specified by the user.
                    Omit parameters for unspecified criteria.
                    """
//            , returnDirect = true
    )
    public List<MovieToolResult> searchMoviesByReleaseYearAndDuration(
            @ToolParam(
                    description = "Minimum release year, inclusive",
                    required = false
            )
            Integer releaseYearFrom,

            @ToolParam(
                    description = "Maximum release year, inclusive",
                    required = false
            )
            Integer releaseYearTo,

            @ToolParam(
                    description = "Minimum movie duration in minutes, inclusive",
                    required = false
            )
            Integer durationFrom,

            @ToolParam(
                    description = "Maximum movie duration in minutes, inclusive",
                    required = false
            )
            Integer durationTo) {

        log.info("Searching movies by criteria: releaseYearFrom={}, releaseYearTo={}, durationFrom={}, durationTo={}",
                releaseYearFrom,
                releaseYearTo,
                durationFrom,
                durationTo
        );

        MovieSearchCriteriaDTO criteria = new MovieSearchCriteriaDTO(releaseYearFrom, releaseYearTo, durationFrom, durationTo);

        List<MovieResponseDTO> response = movieCatalogClient.getByCriteria(criteria);
        
        log.info("Found {} movies", response.size());
        
        List<MovieToolResult> result = response.stream()
                .map(el -> new MovieToolResult(el.getTitle(), el.getReleaseYear(), el.getDurationMinutes()))
                .toList();

        return result;
    }
}
