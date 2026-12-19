package edu.jaco.fin_stater.transaction.enums;

public enum TransactionSubcategory {
    SPOZYWCZE_ZAMAWIANE ("Zamawiane"),
    SPOZYWCZE_SLODKOSCI ("Słodkości"),
    SPOZYWCZE_MARKETY ("Markety"),
    SPOZYWCZE_OTHER ("Pozostałe"),
    CIALO_ZDROWIE ("Zdrowie"),
    CIALO_HIGIENA ("Higiena"),
    CIALO_BEAUTY ("Beauty"),
    CIALO_OTHER ("Pozostałe"),
    TRANSPORT_AUTO_PALIWO ("Auto - Paliwo"),
    TRANSPORT_AUTO_SERWIS ("Auto - Serwis"),
    TRANSPORT_BILETY ("Bilety"),
    TRANSPORT_PARKING ("Parkingi"),
    TRANSPORT_OTHER ("Pozostałe"),
    DZIECI_PLACOWKI ("Placówki"),
    DZIECI_OTHER ("Pozostałe"),
    OPLATY_SUBSKRYPCJE ("Subskrypcje"),
    OPLATY_OTHER ("Pozostałe"),
    OTHER ("Pozostałe");

    private final String transactionSubcategory;

    TransactionSubcategory(String transactionSubcategory) {
        this.transactionSubcategory = transactionSubcategory;
    }

    @Override
    public String toString() {
        return transactionSubcategory;
    }
}
