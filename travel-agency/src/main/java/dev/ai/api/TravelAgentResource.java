package dev.ai.api;

import dev.ai.agent.PackageExpert;
import dev.ai.mcp.CurrentUser;
import io.smallrye.common.annotation.Blocking;
import io.smallrye.mutiny.Multi;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.jboss.resteasy.reactive.RestStreamElementType;

@Path("/travel")
public class TravelAgentResource {

    @Inject
    PackageExpert expert;

    @Inject
    CurrentUser currentUser;

    @POST
    @Blocking
    @Consumes(MediaType.TEXT_PLAIN)
    @Produces(MediaType.SERVER_SENT_EVENTS)
    @RestStreamElementType(MediaType.TEXT_PLAIN)
    public Multi<String> ask(String question, @HeaderParam("X-User-Name") String username) {
        if (username == null) {
            return Multi.createFrom().item("Usuário precisa estar logado para fazer perguntas.");
        }
        currentUser.setName(username);
        return expert.chat(username, question);
    }
}
