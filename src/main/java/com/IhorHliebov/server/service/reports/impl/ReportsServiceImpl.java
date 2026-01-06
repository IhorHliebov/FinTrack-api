package com.IhorHliebov.server.service.reports.impl;

import com.IhorHliebov.server.dto.reports.ReportDTO;
import com.IhorHliebov.server.service.reports.ReportsService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportsServiceImpl implements ReportsService {

    @Override
    public String create(ReportDTO reportDTO) {
        return "";
    }

    @Override
    public List<ReportDTO> findAll() {
        return List.of();
    }

    @Override
    public ReportDTO update(String id, ReportDTO dto) {
        return null;
    }

    @Override
    public void delete(String id) {

    }
}
