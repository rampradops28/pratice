package org.ram;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/unsecured-data")
@Produces(MediaType.APPLICATION_JSON)
public class UnsecuredDataResource {

    @GET
    public List<String> getData() {
        return List.of("Apple","Banana","Orange");
    }
}
