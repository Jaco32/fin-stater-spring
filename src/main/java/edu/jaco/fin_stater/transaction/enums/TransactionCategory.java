package edu.jaco.fin_stater.transaction.enums;

public enum TransactionCategory {
    SPOZYWCZE ("Jedzenie"),
    CIALO ("Ciało"),
    TRANSPORT ("Transport"),
    OPLATY ("Opłaty stałe"),
    DZIECI ("Dzieci"),
    DOM ("Dom"),
    ROWER ("Rower"),
    BANKOMAT ("Wypłaty z bankomatu"),
    KARTA_KREDYTOWA ("Karta kredytowa"),
    WAKACJE ("Wakacje"),
    OTHER ("Inne");

    private final String transactionCategory;

    TransactionCategory(String transactionCategory) {
        this.transactionCategory = transactionCategory;
    }

    @Override
    public String toString() {
        return transactionCategory;
    }
}
