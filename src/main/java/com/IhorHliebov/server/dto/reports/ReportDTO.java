package com.IhorHliebov.server.dto.reports;

import com.IhorHliebov.server.model.reports.Report;
import com.IhorHliebov.server.model.reports.ReportInterval;
import com.IhorHliebov.server.model.reports.ReportType;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Accessors(chain = true)
public class ReportDTO {

    private String id;
    private BigDecimal spending;
    private LocalDate date;
    private ReportType type;
    private ReportInterval interval;
    private String description;

    public Report toEntity() {
        Report report = new Report();
        report.setId(id);
        report.setSpending(spending);
        report.setDate(date);
        report.setType(type);
        report.setInterval(interval);
        report.setDescription(description);
        return report;
    }

    public static ReportDTO fromEntity(Report report) {
        ReportDTO reportDTO = new ReportDTO();
        reportDTO.setId(report.getId());
        reportDTO.setSpending(report.getSpending());
        reportDTO.setDate(report.getDate());
        reportDTO.setType(report.getType());
        reportDTO.setInterval(report.getInterval());
        reportDTO.setDescription(report.getDescription());
        return reportDTO;
    }

    public Report mergeEntity(Report report) {
        if (report.getId() == null) {
            report.setId(getId());
        }

        report.setSpending(getSpending());
        report.setDate(getDate());
        report.setType(getType());
        report.setInterval(getInterval());
        report.setDescription(getDescription());

        return report;
    }
}
