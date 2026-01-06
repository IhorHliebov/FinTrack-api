package com.IhorHliebov.server.controller.work;


import com.IhorHliebov.server.dto.work.WorkDTO;
import com.IhorHliebov.server.service.work.WorkService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/work")
@RequiredArgsConstructor
public class WorkRestController {

    private final WorkService workService;

    @GetMapping
    public WorkDTO getDashboard(@RequestParam(required = false) Integer year, @RequestParam(required = false) Integer month) {
        LocalDate now = LocalDate.now();

        int y = (year != null) ? year: now.getYear();
        int m = (month != null) ? month: now.getMonthValue();

        return workService.getDashboard(y, m);

    }

}
