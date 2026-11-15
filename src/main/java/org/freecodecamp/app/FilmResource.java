package org.freecodecamp.app;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/")
public class FilmResource {

    @GET
    @Path("/hello-world")
    @Produces(MediaType.TEXT_PLAIN)
    public String helloWorld() {
        return "hello world";
    }

    @GET
    @Path("/hello-world-2")
    @Produces(MediaType.TEXT_PLAIN)
    public String helloWorld2() {
        return "hello world 2!!";
    }
}
