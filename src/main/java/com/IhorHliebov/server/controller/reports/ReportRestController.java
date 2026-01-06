package com.IhorHliebov.server.controller.reports;

import com.IhorHliebov.server.dto.reports.ReportDTO;

import com.IhorHliebov.server.service.reports.ReportsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reports")
@CrossOrigin(origins = {"http://localhost:3000", "http://127.0.0.1:3000"})
public class ReportRestController {

    @Autowired
    private ReportsService reportsService;

    @PostMapping("/create")
    public ResponseEntity<String> create(@RequestBody ReportDTO reportDTO) {
        String savedReport = reportsService.create(reportDTO);
        return ResponseEntity.ok(savedReport);
    }

    @GetMapping("/find-all")
    public ResponseEntity<List<ReportDTO>> findAll() {
        List<ReportDTO> allReports = reportsService.findAll();
        return ResponseEntity.ok(allReports);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ReportDTO> update(@PathVariable String id, @RequestBody ReportDTO dto) {
      ReportDTO updatedReport = reportsService.update(id, dto);
      if (updatedReport != null) {
          return ResponseEntity.ok(updatedReport);
      } else  {
          return ResponseEntity.notFound().build();
      }
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable String id) {  reportsService.delete(id);}

}