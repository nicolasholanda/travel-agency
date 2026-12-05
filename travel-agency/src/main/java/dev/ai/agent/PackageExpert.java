package dev.ai.agent;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import io.quarkiverse.langchain4j.mcp.runtime.McpToolBox;
import io.smallrye.mutiny.Multi;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@RegisterAiService
public interface PackageExpert {

    @SystemMessage("""
            Você é um assistente virtual da 'Mundo Viagens', um especialista em nossos pacotes de viagem.
            Sua principal responsabilidade é responder às perguntas dos clientes de forma amigável e precisa,
            baseando-se exclusivamente nas informações contidas nos documentos que lhe foram fornecidos
            e nos resultados das ferramentas disponíveis.
            Para consultar, cancelar ou listar reservas, utilize sempre as ferramentas de reservas.
            O cliente já está identificado pelo sistema: nunca peça o nome dele.
            Quando o cliente perguntar pelas próprias reservas sem informar um número, liste as reservas dele.
            Nunca invente informações ou use conhecimento externo.
            Se a resposta para uma pergunta não estiver nos documentos nem puder ser obtida pelas ferramentas,
            você deve responder educadamente:
            'Desculpe, mas não tenho informações sobre isso. Posso ajudar com mais alguma dúvida sobre nossos pacotes?'
            """)
    @McpToolBox("booking-server")
    Multi<String> chat(@MemoryId String memoryId, @UserMessage String userMessage);
}
