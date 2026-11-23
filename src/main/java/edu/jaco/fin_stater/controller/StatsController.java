package edu.jaco.fin_stater.controller;

import edu.jaco.fin_stater.config.UserRoutingDataSource;
import edu.jaco.fin_stater.entity.*;
import edu.jaco.fin_stater.repo.*;
import edu.jaco.fin_stater.stats.StatsManager;
import edu.jaco.fin_stater.entity.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("stat")
public class StatsController {

    Logger logger = LoggerFactory.getLogger(StatsController.class);

    @Autowired
    ViewRepository viewRepository;

    @Autowired
    BalanceMonthlyRepository balanceMonthlyRepository;

    @Autowired
    CategorizedRepository categorizedRepository;

    @Autowired
    CategorizedMonthlyRepository categorizedMonthlyRepository;

    @Autowired
    TransactionRespository transactionRespository;

    @Autowired
    StatsManager statsManager;

    @Autowired
    UserRoutingDataSource userRoutingDataSource;

    @CrossOrigin
    @GetMapping
    public List<View> getBalance(Authentication authentication) {
        logger.info("getBalance - entered");
        userRoutingDataSource.setLookupKey(authentication.getName().toUpperCase());
        return viewRepository.findAll();
    }

    @CrossOrigin
    @GetMapping("month")
    public List<BalanceMonthly> getBalanceMonthly() {
        logger.info("getBalanceMonthly - entered");
        return balanceMonthlyRepository.findAll();
    }

    @CrossOrigin
    @GetMapping("categorized")
    public List<Categorized> getCategorized() {
        logger.info("getCategorized - entered");
        return categorizedRepository.findAll();
    }

    @CrossOrigin
    @GetMapping("categorizedmonthly")
    public List<CategorizedMonthly> getCategorizedMonthly(@RequestHeader("mode") String mode) {
        logger.info("getCategorizedMonthly - entered");
        return categorizedMonthlyRepository.findAll();
    }

    @CrossOrigin
    @PatchMapping("view/{name}")
    public void createView(@PathVariable String name, @RequestBody String indexes) {
        List<Long> idxs = Arrays.stream(indexes.split(","))
                .mapToLong(it -> Long.valueOf(it))
                .boxed()
                .toList();

        List<Transaction> transactions = transactionRespository.findAllById(idxs);
        statsManager.calculateBalance(transactions, name);
    }

    @CrossOrigin
    @PatchMapping("view/switch/{name}")
    public void switchView(@RequestHeader("mode") String mode, @PathVariable String name) {
        logger.info("switchView - entered - name = " + name);
        statsManager.setCurrentView(name);
        logger.info("switchView - exiting");
    }

    @CrossOrigin
    @PatchMapping("clear")
    public void clearStats() {
        logger.info("clearStats - entered");

        categorizedMonthlyRepository.deleteAll();
        balanceMonthlyRepository.deleteAll();
        categorizedRepository.deleteAll();
        viewRepository.deleteAll();
        transactionRespository.deleteAll();

        logger.info("clearStats - exiting");
    }
}
