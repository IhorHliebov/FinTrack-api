package com.IhorHliebov.server.dto.settings;

import com.IhorHliebov.server.model.settings.Settings;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class SettingsDTO {

    private String theme;
    private String displayCurrency;
    private String language;

    public static SettingsDTO fromEntity(Settings settings) {
        return new SettingsDTO()
                .setTheme(settings.getTheme())
                .setDisplayCurrency(settings.getDisplayCurrency())
                .setLanguage(settings.getLanguage());
    }

    public void updateEntity(Settings settings) {
        settings
                .setTheme(this.getTheme())
                .setDisplayCurrency(this.getDisplayCurrency())
                .setLanguage(this.getLanguage());
    }
}
