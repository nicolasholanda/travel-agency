package dev.ai.mcp;

import io.quarkiverse.langchain4j.mcp.auth.McpClientAuthProvider;
import io.quarkus.arc.Arc;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class BookingServerAuthProvider implements McpClientAuthProvider {

    @Inject
    CurrentUser currentUser;

    @Override
    public String getAuthorization(Input input) {
        if (!Arc.container().requestContext().isActive() || currentUser.getName() == null) {
            return null;
        }
        return "User " + currentUser.getName();
    }
}
