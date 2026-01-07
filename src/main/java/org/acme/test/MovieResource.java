package org.acme.test;

import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Path("/movies")
@Tag(name = "Movie Resource ", description = "Movie Rest APIs")
public class MovieResource {

    public static List<Movie> movies = new ArrayList<>();
    private static final AtomicLong ID_GENERATOR = new AtomicLong(1);

//            static {
//
//                movies.add("stranger things");
//                movies.add("little cow");
//                movies.add("IT");
//            }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
            operationId = "getMovies",
            summary = "Get Movies",
            description = "Get All movies inside the list"
    )
    @APIResponse(
            responseCode = "200",
            description = "operation complete",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
    )
    public Response getMovie() {
        return Response.ok(movies).build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/size")
    @Operation(
            operationId = "countMovies",
            summary = "Count Movies",
            description = "Size of the list movies"
    )
    @APIResponse(
            responseCode = "200",
            description = "operation complete",
            content = @Content(mediaType = MediaType.TEXT_PLAIN)
    )
    public Response countMovies() {
        return Response.ok(movies.size()).build();
    }

    @POST
    @Path("/create")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(
            operationId = "createMovie",
            summary = "Create a new Movie",
            description = "Create a new movie to add inside the list"
    )
    @APIResponse(
            responseCode = "201",
            description = "Movie created",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
    )
    public Response createMovies(@RequestBody(
            description = "Movie create",
            required = true,
            content = @Content(mediaType = MediaType.APPLICATION_JSON)) Movie newMovie) {
        newMovie.setId(ID_GENERATOR.getAndIncrement());
        movies.add(newMovie);
        return Response.status(Response.Status.CREATED).entity(newMovie).build();
    }

    @PUT
    @Path("/{id}}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(
            operationId = "updateMovie",
            summary = "Update an existing movie",
            description = "Update a new movie inside the list"
    )
    @APIResponse(
            responseCode = "200",
            description = "Movie Updated",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
    )
    public Response editMovies(
            @Parameter(
                    description = "Movie id",
                    required = true)
            @PathParam("id") Long id,
            @Parameter(
                    description = "Movie title",
                    required = true)
            @QueryParam("title") String title) {

        movies = movies.stream().map(movie -> {
            if (movie.getId().equals(id)) {
                movie.setTitle(title);
            }
            return movie;
        }).collect(Collectors.toList());
        return Response.ok(movies).build();
    }

    @DELETE
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(
            operationId = "deleteMovie",
            summary = "Delete an existing movie",
            description = "Delete a new movie inside the list"
    )
    @APIResponse(
            responseCode = "204",
            description = "Movie deleted",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
    )
    @APIResponse(
            responseCode = "400",
            description = "Movie not valid",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
    )
    public Response deleteMovies(
            @PathParam("id") Long id) {
        Optional<Movie> deleteMovie = movies.stream().filter(movie -> movie.getId().equals(id)).findFirst();
        boolean removed = false;
        if (deleteMovie.isPresent()) {
            removed = movies.remove(deleteMovie.get());
        }
        if (removed) {
            return Response.noContent().build();
        }
        return Response.status(Response.Status.BAD_REQUEST).build();
        // boolean deleted = movies.remove(deleteMovie);
    }


}
