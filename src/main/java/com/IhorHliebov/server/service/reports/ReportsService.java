package com.IhorHliebov.server.service.reports;

import com.IhorHliebov.server.dto.reports.ReportDTO;

import java.util.List;

public interface ReportsService {

    String create(ReportDTO reportDTO);

    List<ReportDTO> findAll();

    ReportDTO update(String id, com.IhorHliebov.server.dto.reports.ReportDTO dto);

    void delete( String id);


}
