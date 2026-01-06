package com.IhorHliebov.server.repository.settings;

import com.IhorHliebov.server.model.settings.Settings;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SettingsRepository extends MongoRepository<Settings, String> {

}
