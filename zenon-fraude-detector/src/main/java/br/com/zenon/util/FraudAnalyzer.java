package br.com.zenon.util;

public class FraudAnalyzer {

    public boolean isFraud (String[] parts) {
        return parts[9].trim().equals("1");
    }

}
