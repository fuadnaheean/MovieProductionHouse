package com.spring26.section2.group13.movieproductionhouse;

import com.spring26.section2.group13.movieproductionhouse.alif.Subscriber;
import com.spring26.section2.group13.movieproductionhouse.alif.SubscriberRepository;
import com.spring26.section2.group13.movieproductionhouse.helpers.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class LoginViewController {

    @FXML private TextField emailTF;
    @FXML private PasswordField passwordPF;
    @FXML private Label errorLabel;

    @FXML
    public void handleLogin(ActionEvent event) {
        String enteredEmail = emailTF.getText().trim();
        String enteredPassword = passwordPF.getText();

        if (enteredEmail.isEmpty() || enteredPassword.isEmpty()) {
            errorLabel.setText("Please enter both Email and Password.");
            return;
        }

        var demoAccount = DemoAccountService.authenticate(enteredEmail, enteredPassword);
        if (demoAccount.isPresent()) {
            var account = demoAccount.get();
            if ("Audience".equals(account.role())) {
                try {
                    ensureDemoAudienceAccount(account);
                } catch (IOException e) {
                    errorLabel.setText("Could not prepare the audience account: " + e.getMessage());
                    return;
                }
            }
            LoggedInSession.login(account.id(), account.name(), account.role(), account.email());
            openRoleDashboard(event);
            return;
        }

        if (authenticateAudience(enteredEmail, enteredPassword, event)) {
            return;
        }

        errorLabel.setText("Invalid Email or Password.");
    }

    private boolean authenticateAudience(String email, String password, ActionEvent event) {
        try {
            File subscriberFile = new File("data/subscribers.bin");
            var subscribers = SubscriberRepository.loadAll(subscriberFile);
            for (var subscriber : subscribers) {
                if (subscriber.getEmail().equalsIgnoreCase(email) && subscriber.matchesPassword(password)) {
                    if (!subscriber.hasHashedPassword()) {
                        subscriber.setPassword(password);
                        SubscriberRepository.saveAll(subscriberFile, subscribers);
                    }
                    LoggedInSession.login("AUD-00X", subscriber.getName(), "Audience", subscriber.getEmail());
                    openRoleDashboard(event);
                    return true;
                }
            }
            return false;
        } catch (IOException e) {
            errorLabel.setText("Could not read audience accounts: " + e.getMessage());
            return true;
        }
    }

    private void ensureDemoAudienceAccount(DemoAccountService.DemoAccount account) throws IOException {
        File subscriberFile = new File("data/subscribers.bin");
        var subscribers = new ArrayList<>(SubscriberRepository.loadAll(subscriberFile));
        var existingAccount = subscribers.stream()
                .filter(subscriber -> subscriber.getEmail().equalsIgnoreCase(account.email()))
                .findFirst();
        if (existingAccount.isEmpty()) {
            subscribers.add(new Subscriber(
                    account.name(),
                    account.email(),
                    account.password(),
                    LocalDate.of(1995, 5, 20),
                    "Drama",
                    50.0,
                    "Free"
            ));
            SubscriberRepository.saveAll(subscriberFile, subscribers);
        } else if (!existingAccount.get().hasHashedPassword()) {
            Subscriber legacyAccount = existingAccount.get();
            legacyAccount.setPassword(legacyAccount.getPassword());
            SubscriberRepository.saveAll(subscriberFile, subscribers);
        }
    }

    private void openRoleDashboard(ActionEvent event) {
        try {
            SceneSwitcher.sceneSwitch(event, "role-dashboard.fxml", "Movie Production House");
        } catch (java.io.IOException e) {
            errorLabel.setText("Could not open dashboard: " + e.getMessage());
        }
    }

    @FXML
    public void goToSignUp(ActionEvent event) {
        try {
            SceneSwitcher.sceneSwitch(event, "alif/audience-signup-view.fxml", "Sign Up");
        } catch (java.io.IOException e) {
            errorLabel.setText("Could not open sign up: " + e.getMessage());
        }
    }
}