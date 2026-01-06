package com.IhorHliebov.server.model.settings;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Accessors(chain = true)
@Document(collection = "settings")
public class Settings {

    @Id
    private String id;
    private String theme;
    private String displayCurrency;
    private String language;
}