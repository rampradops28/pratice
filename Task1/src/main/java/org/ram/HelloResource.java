package org.ram;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@Path("/hello")
@Produces(MediaType.TEXT_PLAIN)
public class HelloResource {

    @ConfigProperty(name = "app.greeting")
    String greeting;

    @GET
    @Path("/config")
    public String helloFromConfig() {
        return greeting;
    }

    @GET
    public String hello() {
        return "Hello, This is Rampradop from Quarkus!";
    }
}
