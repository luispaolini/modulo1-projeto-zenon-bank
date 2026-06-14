package br.com.zenon.util;

import br.com.zenon.model.Transaction;
import br.com.zenon.model.TransactionType;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class TransactionIngestor {

    private final List<String> invalidTransactions = new ArrayList<>();

    public List<String> getInvalidTransactions() {
        return invalidTransactions;
    }

    // funcao que vai receber um nome de arquivo e vai retornar uma lista de transactions

    public List<Transaction> fileProcessor(String filePath) throws IOException {

        List<Transaction> fraudTransactions = new ArrayList<>();
        long lineCounter = 1;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            reader.readLine(); // pula o cabeçalho
            String line;
            FraudAnalyzer fraudAnalyzer = new FraudAnalyzer();

            // loop para processar cada registro criando uma transaction
            while ((line = reader.readLine()) != null && lineCounter <= 50000) {
                String[] parts = line.split(",");

                if (fraudAnalyzer.isFraud(parts)) {
                    fraudTransactions.add(new Transaction(
                            Integer.parseInt(parts[0]),
                            TransactionType.valueOf(parts[1]),
                            new BigDecimal(parts[2]),
                            parts[3],
                            new BigDecimal(parts[4]),
                            new BigDecimal(parts[5]),
                            parts[6],
                            new BigDecimal(parts[7]),
                            new BigDecimal(parts[8]),
                            true,
                            parts[10].equals("1")
                    ));
                }

                lineCounter++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // imprima as 3 fraudes de maior valor
        System.out.println("1. Total de Fraudes: " + fraudTransactions.size());

        System.out.println("2. Top 3 Fraudes de Maior Valor:");
        fraudTransactions.stream()
                .sorted((a, b) -> b.amount().compareTo(a.amount()))
                .limit(3)
                .forEach(t -> System.out.printf(Locale.US, "%.2f%n", t.amount()));

        // Obter apenas os nomes dos clientes de origem (nameOrig) e gerar lista sem repeticoes com os 5 maiores clientes suspeitos
        System.out.println("3. Clientes Suspeitos:");
        fraudTransactions.stream()
                .collect(Collectors.groupingBy(Transaction::nameOrig,
                        Collectors.reducing(BigDecimal.ZERO, Transaction::amount, BigDecimal::add)))
                .entrySet().stream()
                .sorted(Map.Entry.<String, BigDecimal>comparingByValue().reversed())
                .limit(5)
                .forEach(e -> System.out.println(e.getKey()));

        // Calcule o prejuizo total causado pelas fraudes (soma dos amount)
        BigDecimal prejuizoTotal = fraudTransactions.stream()
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.printf(Locale.US, "4. Prejuízo Total: %.2f%n", prejuizoTotal);

        // Conte quantas fraudes ocorreram por tipo de transacao
        System.out.println("5. Fraudes por Tipo:");
        fraudTransactions.stream()
                .collect(Collectors.groupingBy(Transaction::type, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<TransactionType, Long>comparingByValue().reversed())
                .forEach(e -> System.out.println(" - " + e.getKey() + ": " + e.getValue()));

        return fraudTransactions;
    }

}
