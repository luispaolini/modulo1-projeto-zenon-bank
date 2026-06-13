package br.com.zenon.model;

import java.math.BigDecimal;

public record Transaction(int step, TransactionType type, BigDecimal amount, String nameOrig, BigDecimal oldBalanceOrg,
                          BigDecimal newBalanceOrg, String nameDest, BigDecimal oldBalanceDest, BigDecimal newBalanceDest,
                          boolean isFraud, boolean isFlaggedFraud) {

}
