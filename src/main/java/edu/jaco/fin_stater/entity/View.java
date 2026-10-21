package edu.jaco.fin_stater.entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class View {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "view_name")
    private String viewName;

    @Column(name = "from_date")
    private LocalDate fromDate;

    @Column(name = "to_date")
    private LocalDate toDate;

    private double income;
    private double expenses;
    private double excluded;

    @Column(name = "period_balance")
    private double periodBalance;

    @Column(name = "avarage_income")
    private double avarageIncome;

    @Column(name = "avarage_expenses")
    private double avarageExpenses;

    @Column(name = "avarage_balance")
    private double avarageBalance;

    public View(String viewName,
                LocalDate from,
                LocalDate to,
                double income,
                double expenses,
                double excluded,
                double periodBalance,
                double avarageIncome,
                double avarageExpenses,
                double avarageBalance)
    {
        this.viewName = viewName;
        this.fromDate = from;
        this.toDate = to;
        this.income = income;
        this.expenses = expenses;
        this.excluded = excluded;
        this.periodBalance = periodBalance;
        this.avarageIncome = avarageIncome;
        this.avarageExpenses = avarageExpenses;
        this.avarageBalance = avarageBalance;
    }
}
