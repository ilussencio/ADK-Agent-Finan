package br.com.srbit;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;
import com.google.adk.tools.FunctionTool;
import com.google.adk.tools.Annotations.Schema;

import java.util.Map;

public class HelloTimeAgent {

    public static BaseAgent ROOT_AGENT = initAgent();

    private static BaseAgent initAgent() {
        return LlmAgent.builder()
                .name("hello-time-agent")
                .description("Mostra a hora atual em um cidade específica")
                .instruction("""
                        Você é um assistente útil que informa a hora atual em uma cidade.
                        Use a ferramenta 'getCurrentTime' para isso.
                        """)
                .model("gemini-2.5-flash")
                .tools(FunctionTool.create(HelloTimeAgent.class, "getCurrentTime"))
                .build();
    }

    @Schema(description = "Obtenha a hora atual de uma determinada cidade.")
    public static Map<String, String> getCurrentTime(
            @Schema(name="cidade", description = "Nome da cidade para obter o horário.")
            String city
    ){
        return Map.of("city", city,
                "forecast", "A hora e 10:30am"
        );
    }
}