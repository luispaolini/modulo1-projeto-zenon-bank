package br.com.zenon;

import br.com.zenon.model.Transaction;
import br.com.zenon.repository.TransactionListRepository;
import br.com.zenon.repository.TransactionMapRepository;
import br.com.zenon.util.TransactionIngestor;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) throws IOException {

        String filePath = "src/main/java/br/com/zenon/data/PS_20174392719_1491204439457_log.csv";
        TransactionIngestor transactionIngestor = new TransactionIngestor();
        List<Transaction> transactions = transactionIngestor.fileProcessor(filePath);

        String clientePiorCaso = "C1868032458";

        // busca com Lista — O(n), percorre até o ultimo elemento
        TransactionListRepository listRepository = new TransactionListRepository(transactions);
        long inicioLista = System.nanoTime();
        Optional<Transaction> resultadoLista = listRepository.findByNameOrig(clientePiorCaso);
        long fimLista = System.nanoTime();

        System.out.println("=== Busca com Lista ===");
        System.out.println(resultadoLista.map(Transaction::toString)
                .orElse("Transação não encontrada para o cliente " + clientePiorCaso));
        System.out.println("Tempo: " + (fimLista - inicioLista) + " ns");

        // busca com Map — O(1), independente da posicao do elemento
        TransactionMapRepository mapRepository = new TransactionMapRepository(transactions);
        long inicioMap = System.nanoTime();
        Optional<Transaction> resultadoMap = mapRepository.findByNameOrig(clientePiorCaso);
        long fimMap = System.nanoTime();

        System.out.println("\n=== Busca com Map ===");
        System.out.println(resultadoMap.map(Transaction::toString)
                .orElse("Transação não encontrada para o cliente " + clientePiorCaso));
        System.out.println("Tempo: " + (fimMap - inicioMap) + " ns");
    }
}
