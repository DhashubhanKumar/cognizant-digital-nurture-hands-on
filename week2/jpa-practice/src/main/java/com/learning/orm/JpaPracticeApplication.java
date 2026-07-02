package com.learning.orm;

import com.learning.orm.model.*;
import com.learning.orm.repository.SharePriceRepository;
import com.learning.orm.service.*;
import com.learning.orm.service.exception.NationNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@SpringBootApplication
public class JpaPracticeApplication {

    private static final Logger LOGGER = LoggerFactory.getLogger(JpaPracticeApplication.class);

    private static NationService nationService;
    private static AssociateService associateService;
    private static DivisionService divisionService;
    private static CompetencyService competencyService;
    private static SharePriceRepository sharePriceRepository;

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(JpaPracticeApplication.class, args);
        nationService = context.getBean(NationService.class);
        associateService = context.getBean(AssociateService.class);
        divisionService = context.getBean(DivisionService.class);
        competencyService = context.getBean(CompetencyService.class);
        sharePriceRepository = context.getBean(SharePriceRepository.class);

        LOGGER.info("Starting Friend's ORM application checks");

        // Nation checks
        checkNations();

        // Share price checks
        checkSharePrices();

        // Relations checks
        checkAssociates();
    }

    private static void checkNations() {
        LOGGER.info("Start Nations Checks");
        List<Nation> list = nationService.getAllNations();
        LOGGER.debug("All Nations: {}", list);

        try {
            Nation ind = nationService.getNationByCode("IN");
            LOGGER.debug("Found Nation: {}", ind);
        } catch (NationNotFoundException e) {
            LOGGER.error(e.getMessage());
        }

        List<Nation> ou = nationService.searchByName("ou");
        LOGGER.debug("Nations with 'ou': {}", ou);

        List<Nation> startsWithZ = nationService.findStartingWith("Z");
        LOGGER.debug("Nations starting with 'Z': {}", startsWithZ);
        LOGGER.info("End Nations Checks");
    }

    private static void checkSharePrices() {
        LOGGER.info("Start SharePrice Checks");
        List<SharePrice> fbSeptember = sharePriceRepository.findByTickerAndTransactionDateBetween("FB",
                LocalDate.of(2019, 9, 1), LocalDate.of(2019, 9, 30));
        LOGGER.debug("FB September Shares: {}", fbSeptember);

        List<SharePrice> googleHigh = sharePriceRepository.findByTickerAndClosePriceGreaterThan("GOOGL",
                new BigDecimal("1250"));
        LOGGER.debug("Google stocks close > 1250: {}", googleHigh);

        List<SharePrice> topVolume = sharePriceRepository.findTop3ByOrderByVolumeDesc();
        LOGGER.debug("Top 3 volume shares: {}", topVolume);

        List<SharePrice> netflixLow = sharePriceRepository.findTop3ByTickerOrderByClosePriceAsc("NFLX");
        LOGGER.debug("Lowest 3 Netflix shares: {}", netflixLow);
        LOGGER.info("End SharePrice Checks");
    }

    private static void checkAssociates() {
        LOGGER.info("Start Associates Checks");
        Associate rohan = associateService.findById(1);
        LOGGER.debug("Rohan Info: {}", rohan);
        LOGGER.debug("Rohan Division: {}", rohan.getDivision());
        LOGGER.debug("Rohan Competencies: {}", rohan.getCompetencyList());

        double avg = associateService.getAverageSalary();
        LOGGER.debug("Average Associate Salary: {}", avg);

        double avgDiv = associateService.getAverageSalaryByDivision(2);
        LOGGER.debug("Average Salary in Division 2: {}", avgDiv);

        List<Associate> allNative = associateService.getAllAssociatesNative();
        LOGGER.debug("All associates native fetch: {}", allNative);
        LOGGER.info("End Associates Checks");
    }
}
