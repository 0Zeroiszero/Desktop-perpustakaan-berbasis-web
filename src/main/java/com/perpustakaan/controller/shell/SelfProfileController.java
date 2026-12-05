package com.perpustakaan.controller.shell;

import com.perpustakaan.controller.BaseController;
import com.perpustakaan.exception.AppException;
import com.perpustakaan.model.User;
import com.perpustakaan.service.AuthService;
import com.perpustakaan.util.AppLogger;
import com.perpustakaan.view.Icons;
import com.perpustakaan.view.Ui;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;

/**
 * Form profil akun sendiri (admin dan anggota), dibuka dari avatar di header.
 */
public class SelfProfileController extends BaseController {

    @FXML private Label formSubtitle;
    @FXML private Label errorLabel;
    @FXML private Label roleValueLabel;
    @FXML private TextField displayNameField;
    @FXML private TextField emailField;
    @FXML private PasswordField currentPasswordField;
    @FXML private PasswordField newPasswordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private TextField visibleCurrentPasswordField;
    @FXML private TextField visibleNewPasswordField;
    @FXML private TextField visibleConfirmPasswordField;
    @FXML private Button toggleCurrentPasswordButton;
    @FXML private Button toggleNewPasswordButton;
    @FXML private Button toggleConfirmPasswordButton;

    private final BooleanProperty saveDisabled = new SimpleBooleanProperty(true);

    @FXML
    private void initialize() {
        hideError();
        wirePassword(currentPasswordField, visibleCurrentPasswordField, toggleCurrentPasswordButton);
        wirePassword(newPasswordField, visibleNewPasswordField, toggleNewPasswordButton);
        wirePassword(confirmPasswordField, visibleConfirmPasswordField, toggleConfirmPasswordButton);
        displayNameField.textProperty().addListener((observable, oldValue, newValue) -> refreshSaveState());
        emailField.textProperty().addListener((observable, oldValue, newValue) -> refreshSaveState());
        newPasswordField.textProperty().addListener((observable, oldValue, newValue) -> refreshSaveState());
        currentPasswordField.textProperty().addListener((observable, oldValue, newValue) -> refreshSaveState());
        confirmPasswordField.textProperty().addListener((observable, oldValue, newValue) -> refreshSaveState());
        refreshSaveState();
    }

    public BooleanProperty saveDisabledProperty() {
        return saveDisabled;
    }

    public void configure(User user) {
        roleValueLabel.setText(user.getRole().displayName());
        formSubtitle.setText("Perbarui data akun " + user.getEmail()
                + ". Role tidak dapat diubah di sini.");
        displayNameField.setText(user.getNamaLengkap() == null ? "" : user.getNamaLengkap());
        emailField.setText(user.getEmail() == null ? "" : user.getEmail());
        currentPasswordField.clear();
        visibleCurrentPasswordField.clear();
        newPasswordField.clear();
        visibleNewPasswordField.clear();
        confirmPasswordField.clear();
        visibleConfirmPasswordField.clear();
        hideError();
        refreshSaveState();
        displayNameField.requestFocus();
    }

    public boolean save() {
        hideError();
        if (isBlank(displayNameField.getText()) || isBlank(emailField.getText())) {
            showError("Lengkapi kolom bertanda * terlebih dahulu.");
            return false;
        }
        if (!emailField.getText().trim().contains("@")) {
            showError("Email tidak valid.");
            emailField.requestFocus();
            return false;
        }
        String newPassword = isBlank(newPasswordField.getText()) ? null : newPasswordField.getText();
        if (newPassword != null) {
            if (isBlank(currentPasswordField.getText())) {
                showError("Password lama wajib diisi untuk mengubah password.");
                currentPasswordField.requestFocus();
                return false;
            }
            if (newPassword.length() < 8) {
                showError("Password baru minimal 8 karakter.");
                newPasswordField.requestFocus();
                return false;
            }
            if (!newPassword.equals(confirmPasswordField.getText())) {
                showError("Konfirmasi password baru tidak sama.");
                confirmPasswordField.requestFocus();
                return false;
            }
        }
        try {
            User updated = app.getAuthService().updateProfile(currentUser(), new AuthService.ProfileUpdateData(
                    displayNameField.getText().trim(),
                    emailField.getText().trim(),
                    isBlank(currentPasswordField.getText()) ? null : currentPasswordField.getText(),
                    newPassword,
                    isBlank(confirmPasswordField.getText()) ? null : confirmPasswordField.getText()));
            session.updateCurrentUser(updated);
            Ui.refreshUser();
            return true;
        } catch (AppException e) {
            showError(e.getMessage());
            return false;
        } catch (RuntimeException e) {
            AppLogger.error("Gagal memperbarui profil pengguna.", e);
            showError("Profil gagal disimpan. Silakan coba lagi.");
            return false;
        }
    }

    private void wirePassword(PasswordField passwordField, TextField visibleField, Button toggleButton) {
        toggleButton.setGraphic(Icons.icon(Icons.EYE, 16));
        toggleButton.setTooltip(new Tooltip("Tampilkan password"));
        toggleButton.setOnAction(event -> setPasswordVisible(passwordField, visibleField, toggleButton,
                !visibleField.isVisible()));
        passwordField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (visibleField.getText().equals(oldValue == null ? "" : oldValue)) {
                visibleField.setText(newValue);
            }
        });
        visibleField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (passwordField.getText().equals(oldValue == null ? "" : oldValue)) {
                passwordField.setText(newValue);
            }
        });
    }

    private void setPasswordVisible(PasswordField passwordField, TextField visibleField,
                                    Button toggleButton, boolean visible) {
        if (visible) {
            visibleField.setText(passwordField.getText());
            passwordField.setVisible(false);
            passwordField.setManaged(false);
            visibleField.setVisible(true);
            visibleField.setManaged(true);
            visibleField.requestFocus();
            visibleField.positionCaret(visibleField.getText().length());
            toggleButton.setGraphic(Icons.icon(Icons.EYE_OFF, 16));
            toggleButton.setTooltip(new Tooltip("Sembunyikan password"));
        } else {
            passwordField.setText(visibleField.getText());
            visibleField.setVisible(false);
            visibleField.setManaged(false);
            passwordField.setVisible(true);
            passwordField.setManaged(true);
            passwordField.requestFocus();
            passwordField.positionCaret(passwordField.getText().length());
            toggleButton.setGraphic(Icons.icon(Icons.EYE, 16));
            toggleButton.setTooltip(new Tooltip("Tampilkan password"));
        }
    }

    private void refreshSaveState() {
        saveDisabled.set(isBlank(displayNameField.getText()) || isBlank(emailField.getText()));
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
    }

    private void hideError() {
        errorLabel.setVisible(false);
        errorLabel.setManaged(false);
    }
}
