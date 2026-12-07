package com.IhorHliebov.server.controller.users;

public record ResetPasswordRequest(String token, String password) {
}
