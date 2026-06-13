package br.com.zenon;

import br.com.zenon.model.Transaction;
import br.com.zenon.model.TransactionType;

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
        List<Transaction> transactions = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            reader.readLine(); // pula o cabeçalho
            String line;

            // loop para processar cada registro criando uma transaction
            while ((line = reader.readLine()) != null) {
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
            }
        }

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
