package com.learning.orm.repository;

import com.learning.orm.model.SharePrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface SharePriceRepository extends JpaRepository<SharePrice, Integer> {
    List<SharePrice> findByTickerAndTransactionDateBetween(String ticker, LocalDate start, LocalDate end);
    List<SharePrice> findByTickerAndClosePriceGreaterThan(String ticker, BigDecimal price);
    List<SharePrice> findTop3ByOrderByVolumeDesc();
    List<SharePrice> findTop3ByTickerOrderByClosePriceAsc(String ticker);
}
