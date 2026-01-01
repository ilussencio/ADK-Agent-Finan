package br.com.srbit;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;
import com.google.adk.tools.FunctionTool;

import br.com.srbit.Tools.TransactionTools;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TransactionAgent {

    public static BaseAgent ROOT_AGENT = initAgent();
    public static List<Map<String, Double>> transactions = new ArrayList<>();

    private static BaseAgent initAgent() {
        return LlmAgent.builder()
                .name("Agente de Transações")
                .description("Registrar e consultar transações")
                .instruction("""
                        Você é um assistente útil que registra e consulta transações
                        Use a ferramenta 'saveTransaction' para salvar transações e 'findAllTransaction' para listar todas as trasacoes
                        """)
                .model("gemini-3-flash-preview")
                .tools(FunctionTool.create(TransactionTools.class, "saveTransaction"),
                        FunctionTool.create(TransactionTools.class, "findAllTransactions"))
                .build();
    }
}