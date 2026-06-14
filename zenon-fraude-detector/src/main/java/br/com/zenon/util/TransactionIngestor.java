package br.com.zenon.util;

import br.com.zenon.model.Transaction;
import br.com.zenon.model.TransactionType;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class TransactionIngestor {

    private final List<String> invalidTransactions = new ArrayList<>();

    public List<String> getInvalidTransactions() {
        return invalidTransactions;
    }

    // funcao que vai receber um nome de arquivo e vai retornar uma lista de transactions

    public List<Transaction> fileProcessor(String filePath) throws IOException{

        List<Transaction> transactions = new ArrayList<>();
        long lineCounter = 1;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            reader.readLine(); // pula o cabeçalho
            String line;

            // loop para processar cada registro criando uma transaction
            while ((line = reader.readLine()) != null && lineCounter <= 1000) {
                String[] parts = line.split(",");
                if (transactionValidator(parts)) {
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
                } else {
                    invalidTransactions.add(line);
                }
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return transactions;
    }

    public boolean transactionValidator(String[] parts) {

        try {
            // verifica se tem valores nulos no parts array
            if (parts.length < 11) return false;
            for (String part : parts) {
                if (part == null || part.isBlank()) return false;
            }

            // step deve ser maior que 0
            if (Integer.parseInt(parts[0]) <= 0) return false;

            // os outros numeros nao podem ser negativos mas podem ser 0
            int[] numericIndices = {2, 4, 5, 7, 8};
            for (int i : numericIndices) {
                if (new BigDecimal(parts[i]).compareTo(BigDecimal.ZERO) < 0) return false;
            }

            // o campo categoria deve ter um dos valores previstos no enum TransactionType
            TransactionType.valueOf(parts[1]);

            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
