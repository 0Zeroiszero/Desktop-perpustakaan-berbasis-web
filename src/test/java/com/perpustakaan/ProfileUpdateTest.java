package com.perpustakaan;

import com.perpustakaan.config.AppContext;
import com.perpustakaan.exception.AppException;
import com.perpustakaan.model.User;
import com.perpustakaan.service.AuthService;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Menguji edit profil diri dan reset password admin tanpa mengubah akun seed.
 */
class ProfileUpdateTest {

    @Test
    void selfProfileUpdatesIdentityAndPasswordWithOldPasswordCheck() {
        AppContext app = AppContext.get();
        String email = "profil-" + UUID.randomUUID().toString().substring(0, 8) + "@email.com";
        User registered = app.getAuthService().register(new AuthService.RegisterRequest(
                email, "Pengguna Profil", "password123"));

        User renamed = app.getAuthService().updateProfile(registered, new AuthService.ProfileUpdateData(
                "Nama Baru", email, null, null, null));
        assertEquals("Nama Baru", renamed.getNamaLengkap());
        assertEquals(email, renamed.getEmail());
        assertNotEquals("ADMIN", renamed.getRole().databaseValue());

        assertThrows(AppException.class, () -> app.getAuthService().login(email, "salahpass"));

        User withPassword = app.getAuthService().updateProfile(renamed, new AuthService.ProfileUpdateData(
                "Nama Baru", email, "password123", "passwordbaru123", "passwordbaru123"));
        assertEquals("Nama Baru", withPassword.getNamaLengkap());
        assertThrows(AppException.class, () -> app.getAuthService().login(email, "password123"));
        assertEquals(email, app.getAuthService().login(email, "passwordbaru123").getEmail());

        assertThrows(AppException.class, () -> app.getAuthService().updateProfile(withPassword,
                new AuthService.ProfileUpdateData("Nama Lain", email, "password123",
                        "passwordlagi123", "passwordlagi123")));
    }

    @Test
    void adminResetPasswordCreatesRandomTemporaryPassword() {
        AppContext app = AppContext.get();
        User admin = app.getAuthService().login("admin@pustaka.com", "admin123");
        String email = "reset-" + UUID.randomUUID().toString().substring(0, 8) + "@email.com";
        User registered = app.getAuthService().register(new AuthService.RegisterRequest(
                email, "Pengguna Reset", "password123"));

        String temporary = app.getUserService().resetPassword(admin, registered.getIdUser());
        assertEquals(12, temporary.length());
        assertTrue(temporary.chars().allMatch(Character::isLetterOrDigit));
        assertNotEquals("password123", temporary);

        assertThrows(AppException.class, () -> app.getAuthService().login(email, "password123"));
        assertEquals(email, app.getAuthService().login(email, temporary).getEmail());
    }
}
