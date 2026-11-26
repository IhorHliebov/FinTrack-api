package com.IhorHliebov.server.service.settings.impl;

import com.IhorHliebov.server.dto.settings.ChangePasswordRequestDTO;
import com.IhorHliebov.server.dto.settings.SettingsDTO;
import com.IhorHliebov.server.model.settings.Settings;
import com.IhorHliebov.server.repository.budgets.BudgetsRepository;
import com.IhorHliebov.server.repository.reports.ReportRepository;
import com.IhorHliebov.server.repository.settings.SettingsRepository;
import com.IhorHliebov.server.repository.transactions.TransactionsRepository;
import com.IhorHliebov.server.service.settings.SettingsService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SettingsServiceImpl implements SettingsService {

    private static final String SETTINGS_ID = "default";

    @Autowired
    private SettingsRepository settingsRepository;

    @Autowired
    private BudgetsRepository budgetsRepository;

    @Autowired
    private TransactionsRepository transactionsRepository;

    @Autowired
    private ReportRepository reportRepository;

    public Settings getSettings() {
        return settingsRepository.findById(SETTINGS_ID)
                .orElseGet(() -> settingsRepository.save(
                        new Settings()
                                .setId(SETTINGS_ID)
                                .setTheme("light")
                                .setDisplayCurrency("UAH")
                                .setLanguage("uk")
                ));
    }

    public Settings updateSettings(SettingsDTO dto) {
        Settings settings = getSettings();
        dto.updateEntity(settings);
        return settingsRepository.save(settings);
    }

    public void changePassword(ChangePasswordRequestDTO request) {
    }

    public void resetLocalData() {
        budgetsRepository.deleteAll();
        transactionsRepository.deleteAll();
        reportRepository.deleteAll();
    }
}
