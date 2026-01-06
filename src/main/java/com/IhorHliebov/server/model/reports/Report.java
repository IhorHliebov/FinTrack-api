package com.IhorHliebov.server.model.reports;


import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Accessors(chain = true)
@Document(collection = "reports")
public class Report {
    @Id
    private String id;
    private BigDecimal spending;
    private LocalDate date;
    private ReportType type;
    private ReportInterval interval;
    private String description;
}
