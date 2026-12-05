package dev.ai.mcp;

import jakarta.enterprise.context.RequestScoped;

@RequestScoped
public class CurrentUser {

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
