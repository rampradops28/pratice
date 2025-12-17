package org.ram;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/env")
public class EnvResource {

    @GET
    public String getProfile() {
        return System.getProperty("quarkus.profile","dev");
    }
}
