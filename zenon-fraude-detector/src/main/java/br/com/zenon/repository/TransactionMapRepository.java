package br.com.zenon.repository;

import br.com.zenon.model.Transaction;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class TransactionMapRepository implements TransactionRepository {

    private final Map<String, Transaction> transactionMap;

    public TransactionMapRepository(List<Transaction> transactions) {
        transactionMap = new HashMap<>();
        for (Transaction t : transactions) {
            transactionMap.put(t.nameOrig(), t);
        }
    }

    @Override
    public Optional<Transaction> findByNameOrig(String nameOrig) {
        return Optional.ofNullable(transactionMap.get(nameOrig));
    }
}
