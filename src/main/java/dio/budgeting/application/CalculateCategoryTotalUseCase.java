package dio.budgeting.application;

import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalculateCategoryTotalUseCase {

    private final TransactionRepository transactionRepository;

    public CalculateCategoryTotalUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(name = "calculate-category-total", description = "Calcula o valor total gasto em uma categoria financeira específica")
    public String execute(@ToolParam(description = "Categoria de uma transação") Category category) {

        // 1. Busca todas as transações daquela categoria no banco de dados
        List<Transaction> transactions = transactionRepository.findAllByCategory(category);

        // 2. Soma todos os valores (eles são salvos em centavos no banco)
        long totalGasto = transactions.stream()
                .mapToLong(Transaction::getAmount)
                .sum();

        // 3. Converte de centavos para reais
        double totalFormatado = totalGasto / 100.0;

        // 4. Devolve a resposta mastigada para a IA ler
        return "O total gasto na categoria " + category + " foi de " + totalFormatado + " reais.";
    }
}