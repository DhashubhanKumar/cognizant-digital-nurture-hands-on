package com.learning.orm.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "share_prices")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SharePrice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "share_id")
    private int id;

    @Column(name = "share_code")
    private String ticker;

    @Column(name = "share_date")
    private LocalDate transactionDate;

    @Column(name = "share_open")
    private BigDecimal openPrice;

    @Column(name = "share_close")
    private BigDecimal closePrice;

    @Column(name = "share_volume")
    private long volume;

    @Override
    public String toString() {
        return "SharePrice [ticker=" + ticker + ", date=" + transactionDate +
                ", open=" + openPrice + ", close=" + closePrice + ", volume=" + volume + "]";
    }
}
