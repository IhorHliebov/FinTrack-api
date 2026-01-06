package com.IhorHliebov.server.service.work;

import com.IhorHliebov.server.dto.work.WorkDTO;

public interface WorkService {
    public WorkDTO getDashboard(int year, int month);
}
