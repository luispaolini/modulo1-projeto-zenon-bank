package br.com.zenon;

import br.com.zenon.model.Transaction;
import br.com.zenon.model.TransactionType;
import br.com.zenon.util.TransactionIngestor;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {

        // ler arquivo de dados disponível na pasta data
        String filePath = "src/main/java/br/com/zenon/data/PS_20174392719_1491204439457_log.csv";
        TransactionIngestor transactionIngestor = new TransactionIngestor();
        List<Transaction> transactions = transactionIngestor.fileProcessor(filePath);

        List<String> invalidTransactions = transactionIngestor.getInvalidTransactions();

    }
}
