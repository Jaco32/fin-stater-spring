package edu.jaco.fin_stater.transaction.intf;

import edu.jaco.fin_stater.dictionaries.cats.*;
import edu.jaco.fin_stater.dictionaries.cats.body.CialoDictionary;
import edu.jaco.fin_stater.dictionaries.cats.body.subcats.BeautyDictionary;
import edu.jaco.fin_stater.dictionaries.cats.body.subcats.HigienaDictionary;
import edu.jaco.fin_stater.dictionaries.cats.body.subcats.ZdrowieDictionary;
import edu.jaco.fin_stater.dictionaries.cats.transport.TransportDictionary;
import edu.jaco.fin_stater.dictionaries.cats.transport.subcats.BiletyDictionary;
import edu.jaco.fin_stater.dictionaries.cats.transport.subcats.PaliwoDictionary;
import edu.jaco.fin_stater.dictionaries.cats.transport.subcats.ParkingDictionary;
import edu.jaco.fin_stater.dictionaries.cats.transport.subcats.SerwisDictionary;
import edu.jaco.fin_stater.dictionaries.cats.food.SpozywczeDictionary;
import edu.jaco.fin_stater.dictionaries.cats.food.subcats.MarketyDictionary;
import edu.jaco.fin_stater.dictionaries.cats.food.subcats.SlodkosciDictionary;
import edu.jaco.fin_stater.dictionaries.cats.kids.DzieciDictionary;
import edu.jaco.fin_stater.dictionaries.cats.kids.subcats.PlacowkiDictionary;
import edu.jaco.fin_stater.dictionaries.cats.oplaty.OplatyDictionary;
import edu.jaco.fin_stater.dictionaries.cats.oplaty.subcats.SubskrypcjeDictionary;
import edu.jaco.fin_stater.dictionaries.freqs.*;
import edu.jaco.fin_stater.dictionaries.cats.food.subcats.ZamawianeDictionary;
import com.opencsv.exceptions.CsvValidationException;
import edu.jaco.fin_stater.entity.Transaction;
import edu.jaco.fin_stater.repo.TransactionRespository;
import edu.jaco.fin_stater.transaction.enums.TransactionCategory;
import edu.jaco.fin_stater.transaction.enums.TransactionFrequency;
import edu.jaco.fin_stater.transaction.enums.TransactionSubcategory;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public abstract class TransactionManager {

    @Autowired
    protected TransactionRespository transactionRespository;

    public abstract void loadTransactions(String path) throws IOException, CsvValidationException, ParseException;

    public List<Transaction> excludeTransactionsByExcelRowNumber(List<Transaction> transactions, List<Integer> excelRowNumbers)
    {
        return IntStream.range(0, transactions.size())
                .filter(i -> !excelRowNumbers.contains(i+2))
                .mapToObj(i -> transactions.get(i))
                .collect(Collectors.toList());
    }

    public List<Transaction> excludeTransactionsByDescription(List<Transaction> transactions, String description) {
        return transactions.stream()
                .filter(tr -> !tr.getDescription().contains(description))
                .collect(Collectors.toList());
    }

    public List<Transaction> excludeTransactionsByReceiver(List<Transaction> transactions, String receiver) {
        return transactions.stream()
                .filter(tr -> !tr.getReceiver().contains(receiver))
                .collect(Collectors.toList());
    }

    public List<Transaction> excludeIncome(List<Transaction> transactions) {
        return transactions.stream()
                .filter(tr -> tr.getAmount() > 0.0)
                .collect(Collectors.toList());
    }

    public List<Transaction> findTransactionsBySender(String sender, List<Transaction> transactions) {
        return transactions.stream()
                .filter(tr -> tr.getSender() != null)
                .filter(tr -> tr.getSender().contains(sender))
                .collect(Collectors.toList());
    }

    public List<Transaction> findTransactionsByDescription(String description, List<Transaction> transactions) {
        return transactions.stream()
                .filter(tr -> tr.getDescription() != null)
                .filter(tr -> tr.getDescription().contains(description))
                .collect(Collectors.toList());
    }

    public List<Transaction> findTransactionsByReceiver(String receiver, List<Transaction> transactions) {
        return transactions.stream()
                .filter(tr -> tr.getReceiver() != null)
                .filter(tr -> tr.getReceiver().contains(receiver))
                .collect(Collectors.toList());
    }
/*
    private Set<TransactionRow> excludeTransactionsByIndex() {

    }

    private Set<TransactionRow> excludeTransactionsByData() {

    }
*/

    protected void categorizeRow(Transaction transactionRow)
    {
        if(SpozywczeDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setCategory(TransactionCategory.SPOZYWCZE.toString());
        } else if(CialoDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setCategory(TransactionCategory.CIALO.toString());
        } else if(TransportDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setCategory(TransactionCategory.TRANSPORT.toString());
        } else if(RowerDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setCategory(TransactionCategory.ROWER.toString());
        } else if(DzieciDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setCategory(TransactionCategory.DZIECI.toString());
        } else if(OplatyDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setCategory(TransactionCategory.OPLATY.toString());
        } else if(KartaKredytowaDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setCategory(TransactionCategory.KARTA_KREDYTOWA.toString());
        } else if(DomDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setCategory(TransactionCategory.DOM.toString());
        } else if(BankomatDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setCategory(TransactionCategory.BANKOMAT.toString());
        } else {
            transactionRow.setCategory(TransactionCategory.OTHER.toString());
        }
    }

    protected void subCategorizeRow(Transaction transactionRow) {
        if(ZamawianeDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setSubcategory(TransactionSubcategory.SPOZYWCZE_ZAMAWIANE.toString());
        } else if(SlodkosciDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setSubcategory(TransactionSubcategory.SPOZYWCZE_SLODKOSCI.toString());
        } else if(MarketyDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setSubcategory(TransactionSubcategory.SPOZYWCZE_MARKETY.toString());
        } else if(PaliwoDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setSubcategory(TransactionSubcategory.TRANSPORT_AUTO_PALIWO.toString());
        } else if(SerwisDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setSubcategory(TransactionSubcategory.TRANSPORT_AUTO_SERWIS.toString());
        } else if(ParkingDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setSubcategory(TransactionSubcategory.TRANSPORT_PARKING.toString());
        } else if(BiletyDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setSubcategory(TransactionSubcategory.TRANSPORT_BILETY.toString());
        } else if(HigienaDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setSubcategory(TransactionSubcategory.CIALO_HIGIENA.toString());
        } else if(ZdrowieDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setSubcategory(TransactionSubcategory.CIALO_ZDROWIE.toString());
        } else if(BeautyDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setSubcategory(TransactionSubcategory.CIALO_BEAUTY.toString());
        } else if(PlacowkiDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setSubcategory(TransactionSubcategory.DZIECI_PLACOWKI.toString());
        } else if(SubskrypcjeDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setSubcategory(TransactionSubcategory.OPLATY_SUBSKRYPCJE.toString());
        } else {
            if(transactionRow.getCategory() == TransactionCategory.SPOZYWCZE.toString())
                transactionRow.setSubcategory(TransactionSubcategory.SPOZYWCZE_OTHER.toString());
            else if(transactionRow.getCategory() == TransactionCategory.TRANSPORT.toString())
                transactionRow.setSubcategory(TransactionSubcategory.TRANSPORT_OTHER.toString());
            else if(transactionRow.getCategory() == TransactionCategory.CIALO.toString())
                transactionRow.setSubcategory(TransactionSubcategory.CIALO_OTHER.toString());
            else if(transactionRow.getCategory() == TransactionCategory.DZIECI.toString())
                transactionRow.setSubcategory(TransactionSubcategory.DZIECI_OTHER.toString());
            else if(transactionRow.getCategory() == TransactionCategory.OPLATY.toString())
                transactionRow.setSubcategory(TransactionSubcategory.OPLATY_OTHER.toString());
            else
                transactionRow.setSubcategory(TransactionSubcategory.OTHER.toString());
        }
    }

    protected void setTransactionFrequency(Transaction transactionRow) {
        if(MonthlyDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setFrequency(TransactionFrequency.MONTHLY);
        } else if(YearlyDictionary.matchTransactionRow(transactionRow)) {
            transactionRow.setFrequency(TransactionFrequency.YEARLY);
        } else {
            transactionRow.setFrequency(TransactionFrequency.OTHER);
        }
    }
}
