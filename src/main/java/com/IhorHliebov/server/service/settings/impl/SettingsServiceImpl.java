package com.IhorHliebov.server.service.settings.impl;

import com.IhorHliebov.server.dto.settings.ChangePasswordRequestDTO;
import com.IhorHliebov.server.dto.settings.SettingsDTO;
import com.IhorHliebov.server.model.settings.Settings;
import com.IhorHliebov.server.repository.budgets.BudgetsRepository;
import com.IhorHliebov.server.repository.reports.ReportRepository;
import com.IhorHliebov.server.repository.settings.SettingsRepository;
import com.IhorHliebov.server.repository.transactions.TransactionsRepository;
import com.IhorHliebov.server.repository.users.UsersRepository;
import com.IhorHliebov.server.service.settings.SettingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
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

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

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
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getName() == null || auth.getName().isBlank()) {
            throw new IllegalArgumentException("Not authenticated");
        }
        if (request == null || request.getOldPassword() == null || request.getNewPassword() == null) {
            throw new IllegalArgumentException("Password is required");
        }
        if (request.getNewPassword().length() < 8) {
            throw new IllegalArgumentException("Password is too short");
        }
        if (request.getNewPassword().equals(request.getOldPassword())) {
            throw new IllegalArgumentException("New password must be different");
        }

        var user = usersRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Old password is incorrect");
        }
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        usersRepository.save(user);
    }

    public void resetLocalData() {
        budgetsRepository.deleteAll();
        transactionsRepository.deleteAll();
        reportRepository.deleteAll();
    }
}
