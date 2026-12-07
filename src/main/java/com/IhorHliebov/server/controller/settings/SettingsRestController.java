package com.IhorHliebov.server.controller.settings;

import com.IhorHliebov.server.dto.settings.ChangePasswordRequestDTO;
import com.IhorHliebov.server.dto.settings.SettingsDTO;
import com.IhorHliebov.server.dto.settings.UpdateProfileRequest;
import com.IhorHliebov.server.dto.settings.UserInfoResponse;
import com.IhorHliebov.server.model.settings.Settings;
import com.IhorHliebov.server.service.AuthenticationService;
import com.IhorHliebov.server.service.settings.SettingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/settings")
@CrossOrigin(origins = "http://localhost:3000")
public class SettingsRestController {

    @Autowired
    private SettingsService settingsService;

    @Autowired
    private AuthenticationService authenticationService;

    @GetMapping("/find-all") //TODO:change url in UI
    public ResponseEntity<SettingsDTO> getSettings() {
        Settings settings = settingsService.getSettings();
        return ResponseEntity.ok(SettingsDTO.fromEntity(settings));
    }

    @PutMapping("/update") //TODO:change url in UI
    public ResponseEntity<SettingsDTO> updateSettings(@RequestBody SettingsDTO dto) {
        Settings updated = settingsService.updateSettings(dto);
        return ResponseEntity.ok(SettingsDTO.fromEntity(updated));
    }

    @PostMapping("/change-password")
    public ResponseEntity<Void> changePassword(@RequestBody ChangePasswordRequestDTO dto) {
        settingsService.changePassword(dto);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/current-user")
    public ResponseEntity<UserInfoResponse> currentUser() {
        return ResponseEntity.ok(authenticationService.currentUser());
    }

    @PutMapping("/profile")
    public ResponseEntity<UserInfoResponse> updateProfile(@RequestBody UpdateProfileRequest request) {
        return ResponseEntity.ok(authenticationService.updateFirstName(request.firstName()));
    }

    @PostMapping("/reset-local-data")
    public ResponseEntity<Void> resetLocalData() {
        settingsService.resetLocalData();
        return ResponseEntity.accepted().build();
    }
}
