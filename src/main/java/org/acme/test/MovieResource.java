package org.acme.test;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Path("/movies")
public class MovieResource {

    public static List<Movie> movies = new ArrayList<>();

//            static {
//
//                movies.add("stranger things");
//                movies.add("little cow");
//                movies.add("IT");
//            }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMovie(){
        return Response.ok(movies).build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/size")
    public Response countMovies(){
        return Response.ok(movies.size()).build();
    }

    @POST
    @Path("/create")
    @Produces(MediaType.TEXT_PLAIN)
    @Consumes(MediaType.TEXT_PLAIN)
    public Response createMovies(Movie newMovie) {
        movies.add(newMovie);
        return Response.ok(movies).build();
    }

    @PUT
    @Path("/edit/{id}}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response editMovies(
            @PathParam("id") Long id,
            @QueryParam("title") String title) {

       movies =  movies.stream().map(movie -> {
           if (movie.getId().equals(id)) {
               movie.setTitle(title);
       }
           return movie;
    }).collect(Collectors.toList());
       return Response.ok(movies).build();
    }

    @DELETE
    @Path("/delete/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response deleteMovies(@PathParam("id") Long id) {
        Optional<Movie> deleteMovie = movies.stream().filter(movie -> movie.getId().equals(id)).findFirst();
        boolean removed = false;
        if (deleteMovie.isPresent()) {
            removed = movies.remove(deleteMovie.get());
        }
        if (removed){
            return Response.notModified().build();
        }
        return Response.status(Response.Status.BAD_REQUEST).build();
        // boolean deleted = movies.remove(deleteMovie);
    }


}
