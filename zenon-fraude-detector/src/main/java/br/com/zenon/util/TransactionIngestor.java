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

    public List<Transaction> fileProcessor(String filePath) throws IOException {

        List<Transaction> transactions = new ArrayList<>();
        long lineCounter = 1;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            reader.readLine(); // pula o cabeçalho
            String line;
            FraudAnalyzer fraudAnalyzer = new FraudAnalyzer();

            // loop para processar cada registro criando uma transaction
            while ((line = reader.readLine()) != null && lineCounter <= 100000) {
                String[] parts = line.split(",");

                Transaction transaction = new Transaction(
                        Integer.parseInt(parts[0]),
                        TransactionType.valueOf(parts[1]),
                        new BigDecimal(parts[2]),
                        parts[3],
                        new BigDecimal(parts[4]),
                        new BigDecimal(parts[5]),
                        parts[6],
                        new BigDecimal(parts[7]),
                        new BigDecimal(parts[8]),
                        parts[9].equals("1"),
                        parts[10].equals("1")
                );
                transactions.add(transaction);
                lineCounter++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return transactions;
    }

}
