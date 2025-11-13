package org.acme;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/secure")
public class SecuredResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String secureEndpoint() {
        return "Hello, this is a SECURE endpoint! Access granted after OIDC login.";
    }
}