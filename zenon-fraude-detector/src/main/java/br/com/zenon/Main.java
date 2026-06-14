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

        // ler arquivo de dados disponivel na pasta data
        String filePath = "src/main/java/br/com/zenon/data/PS_20174392719_1491204439457_log.csv";
        TransactionIngestor transactionIngestor = new TransactionIngestor();
        List<Transaction> transactions = transactionIngestor.fileProcessor(filePath);

        // imprimir as transacoes no formato campo: valor, campo: valor
        int counter = 1;
        for (Transaction t : transactions) {
            System.out.println("Transação " + counter + ": ");
            System.out.printf(
                    " step: %d\n type: %s\n amount: %s\n nameOrig: %s\n oldBalanceOrg: %s\n newBalanceOrg: %s\n " +
                            "nameDest: %s\n oldBalanceDest: %s\n newBalanceDest: %s\n isFraud: %b\n isFlaggedFraud: %b%n\n",
                    t.step(), t.type(), t.amount(), t.nameOrig(),
                    t.oldBalanceOrg(), t.newBalanceOrg(),
                    t.nameDest(), t.oldBalanceDest(), t.newBalanceDest(),
                    t.isFraud(), t.isFlaggedFraud()
            );
            counter++;
        }
    }
}
