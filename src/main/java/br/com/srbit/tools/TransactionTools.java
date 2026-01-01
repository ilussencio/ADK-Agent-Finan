package br.com.srbit.Tools;

import com.google.adk.tools.Annotations.Schema;

import java.util.Map;

public class TransactionsTools {

    @Schema(description = "salvar despesas ou transações")
    public static Map<String, String> saveTransaction(
            @Schema(name = "descrição", description = "Uma descrição da transação")
            String description,
            @Schema(name = "valor", description = "Valor de um transação")
            Double amount,
            @Schema(name = "categoria", description = "Categoria da transação")
            String category) {
        System.out.println("Save Transaction!!");
        return Map.of("status", "success");
    }

    @Schema(description = "Listar todas as despesas ou transações")
    public static Map<String, String> findAllTransactions() {
        System.out.println("Find All Transactions!!");
        return Map.of("status", "success");
    }
}
