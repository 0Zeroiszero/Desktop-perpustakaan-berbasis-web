package com.perpustakaan.controller.admin;

import com.perpustakaan.controller.BaseController;
import com.perpustakaan.exception.AppException;
import com.perpustakaan.model.Role;
import com.perpustakaan.model.User;
import com.perpustakaan.service.UserService;
import com.perpustakaan.util.AppLogger;
import com.perpustakaan.view.DialogUtil;
import com.perpustakaan.view.Icons;
import com.perpustakaan.view.Ui;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/**
 * Form tambah/ubah pengguna oleh admin.
 */
public class UserFormController extends BaseController {

    @FXML private Label formTitle;
    @FXML private Label passwordHint;
    @FXML private Label errorLabel;
    @FXML private TextField emailField;
    @FXML private TextField displayNameField;
    @FXML private javafx.scene.layout.VBox passwordFieldBox;
    @FXML private PasswordField passwordField;
    @FXML private TextField visiblePasswordField;
    @FXML private Button togglePasswordButton;
    @FXML private Button resetPasswordButton;
    @FXML private Label passwordRequiredMark;
    @FXML private ComboBox<Role> roleCombo;

    private final BooleanProperty saveDisabled = new SimpleBooleanProperty(true);
    private User editing;

    @FXML
    private void initialize() {
        roleCombo.getItems().setAll(Role.ADMIN, Role.MEMBER);
        hideError();
        togglePasswordButton.setGraphic(Icons.icon(Icons.EYE, 16));
        togglePasswordButton.setTooltip(new javafx.scene.control.Tooltip("Tampilkan password"));
        togglePasswordButton.setOnAction(event -> togglePassword());
        passwordField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (visiblePasswordField.getText().equals(oldValue == null ? "" : oldValue)) {
                visiblePasswordField.setText(newValue);
            }
        });
        visiblePasswordField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (passwordField.getText().equals(oldValue == null ? "" : oldValue)) {
                passwordField.setText(newValue);
            }
        });
        emailField.textProperty().addListener((observable, oldValue, newValue) -> refreshSaveState());
        displayNameField.textProperty().addListener((observable, oldValue, newValue) -> refreshSaveState());
        passwordField.textProperty().addListener((observable, oldValue, newValue) -> refreshSaveState());
        roleCombo.valueProperty().addListener((observable, oldValue, newValue) -> refreshSaveState());
        refreshSaveState();
    }

    public BooleanProperty saveDisabledProperty() {
        return saveDisabled;
    }

    public void configure(User user) {
        this.editing = user;
        formTitle.setText(user == null ? "Tambah Pengguna" : "Ubah Pengguna");
        passwordHint.setText(user == null
                ? "Password minimal 8 karakter."
                : "Gunakan tombol Reset Password untuk mengganti password pengguna.");
        passwordRequiredMark.setVisible(user == null);
        passwordRequiredMark.setManaged(user == null);
        emailField.setText(user == null ? "" : safe(user.getEmail()));
        displayNameField.setText(user == null ? "" : safe(user.getNamaLengkap()));
        passwordField.clear();
        visiblePasswordField.clear();
        if (user == null) {
            setPasswordVisible(false);
        }
        passwordFieldBox.setVisible(user == null);
        passwordFieldBox.setManaged(user == null);
        resetPasswordButton.setVisible(user != null);
        resetPasswordButton.setManaged(user != null);
        roleCombo.getSelectionModel().select(user == null ? Role.MEMBER : user.getRole());
        hideError();
        refreshSaveState();
        emailField.requestFocus();
    }

    private void togglePassword() {
        setPasswordVisible(!visiblePasswordField.isVisible());
    }

    private void setPasswordVisible(boolean visible) {
        if (visible) {
            visiblePasswordField.setText(passwordField.getText());
            passwordField.setVisible(false);
            passwordField.setManaged(false);
            visiblePasswordField.setVisible(true);
            visiblePasswordField.setManaged(true);
            visiblePasswordField.requestFocus();
            visiblePasswordField.positionCaret(visiblePasswordField.getText().length());
            togglePasswordButton.setGraphic(Icons.icon(Icons.EYE_OFF, 16));
            togglePasswordButton.setTooltip(new javafx.scene.control.Tooltip("Sembunyikan password"));
        } else {
            passwordField.setText(visiblePasswordField.getText());
            visiblePasswordField.setVisible(false);
            visiblePasswordField.setManaged(false);
            passwordField.setVisible(true);
            passwordField.setManaged(true);
            passwordField.requestFocus();
            passwordField.positionCaret(passwordField.getText().length());
            togglePasswordButton.setGraphic(Icons.icon(Icons.EYE, 16));
            togglePasswordButton.setTooltip(new javafx.scene.control.Tooltip("Tampilkan password"));
        }
    }

    @FXML
    private void handleResetPassword() {
        if (editing == null) {
            return;
        }
        if (!confirm("Reset Password",
                "Reset password akun \"" + editing.getNamaLengkap() + "\"? Password lama tidak akan berlaku "
                        + "dan password sementara baru akan dibuat.", "Reset Password", true)) {
            return;
        }
        try {
            String temporaryPassword = app.getUserService().resetPassword(currentUser(), editing.getIdUser());
            passwordField.clear();
            visiblePasswordField.clear();
            setPasswordVisible(false);
            showTemporaryPassword(editing, temporaryPassword);
            success("Password " + editing.getNamaLengkap() + " berhasil direset.");
        } catch (RuntimeException e) {
            handleError(e);
        }
    }

    private void showTemporaryPassword(User user, String temporaryPassword) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Password Sementara");
        alert.setHeaderText("Password " + user.getNamaLengkap() + " berhasil direset");
        Label info = new Label("Berikan password sementara ini kepada pengguna dan minta untuk segera "
                + "menggantinya lewat menu Profil Saya.");
        info.setWrapText(true);
        info.setMaxWidth(420);
        TextField passwordValue = new TextField(temporaryPassword);
        passwordValue.setEditable(false);
        passwordValue.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
        VBox content = new VBox(10, info, passwordValue);
        alert.getDialogPane().setContent(content);
        alert.getDialogPane().getButtonTypes().setAll(ButtonType.OK);
        DialogUtil.apply(alert.getDialogPane());
        DialogUtil.stylePrimaryButton(alert.getDialogPane(), ButtonType.OK, false);
        if (window(displayNameField) != null) {
            alert.initOwner(window(displayNameField));
        }
        alert.showAndWait();
    }

    public boolean save() {
        hideError();
        if (!requiredFieldsFilled()) {
            showError("Lengkapi kolom bertanda * terlebih dahulu.");
            return false;
        }
        if (!emailField.getText().trim().contains("@")) {
            showError("Email tidak valid.");
            emailField.requestFocus();
            return false;
        }
        if (editing == null && passwordField.getText().length() < 8) {
            showError("Password minimal 8 karakter.");
            passwordField.requestFocus();
            return false;
        }
        try {
            UserService.UserFormData data = new UserService.UserFormData(
                    emailField.getText().trim(),
                    displayNameField.getText().trim(),
                    editing == null && !isBlank(passwordField.getText()) ? passwordField.getText() : null,
                    roleCombo.getValue());
            if (editing == null) {
                app.getUserService().create(currentUser(), data);
            } else {
                User updated = app.getUserService().update(currentUser(), editing.getIdUser(), data);
                if (updated.getIdUser().equals(currentUser().getIdUser())) {
                    session.updateCurrentUser(updated);
                    Ui.refreshUser();
                }
            }
            return true;
        } catch (AppException e) {
            showError(e.getMessage());
            return false;
        } catch (RuntimeException e) {
            AppLogger.error("Gagal menyimpan pengguna.", e);
            showError("Pengguna gagal disimpan. Silakan coba lagi.");
            return false;
        }
    }

    private boolean requiredFieldsFilled() {
        return !isBlank(emailField.getText()) && !isBlank(displayNameField.getText())
                && roleCombo.getValue() != null
                && (editing != null || !isBlank(passwordField.getText()));
    }

    private void refreshSaveState() {
        saveDisabled.set(!requiredFieldsFilled());
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private String safe(String value) {
        return value == null ? "" : value;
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
