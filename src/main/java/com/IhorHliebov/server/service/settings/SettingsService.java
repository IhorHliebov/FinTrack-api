package com.IhorHliebov.server.service.settings;

import com.IhorHliebov.server.dto.settings.ChangePasswordRequestDTO;
import com.IhorHliebov.server.dto.settings.SettingsDTO;
import com.IhorHliebov.server.model.settings.Settings;

public interface SettingsService {

    Settings getSettings();

    Settings updateSettings(SettingsDTO dto);

    void changePassword(ChangePasswordRequestDTO request);

    void resetLocalData();

}
