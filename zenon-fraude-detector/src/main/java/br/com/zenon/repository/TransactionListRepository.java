package br.com.zenon.repository;

import br.com.zenon.model.Transaction;

import java.util.List;
import java.util.Optional;

public class TransactionListRepository implements TransactionRepository {

    private final List<Transaction> transactions;

    public TransactionListRepository(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public Optional<Transaction> findByNameOrig(String nameOrig) {
        return transactions.stream()
                .filter(t -> t.nameOrig().equals(nameOrig))
                .findFirst();
    }
}
