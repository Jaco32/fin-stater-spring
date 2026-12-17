package edu.jaco.fin_stater.entity;

import edu.jaco.fin_stater.transaction.enums.TransactionSubcategory;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLOrder;

import java.util.Map;

@Entity
@NoArgsConstructor
public class Categorized {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Getter
    private String category;

    @Getter
    private double expense;

    @ElementCollection
    @Getter
    @SQLOrder("subcategory_stat ASC")
    private Map<TransactionSubcategory, Double> subcategoryStat;

    public Categorized(String category,
                       double expense,
                       Map<TransactionSubcategory, Double> subcategoryStat)
    {
        this.category = category;
        this.expense = expense;
        this.subcategoryStat = subcategoryStat;
    }
}
