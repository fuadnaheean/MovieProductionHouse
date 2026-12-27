package com.spring26.section2.group13.movieproductionhouse.alif;

import com.spring26.section2.group13.movieproductionhouse.LoggedInSession;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class AudiencePremiumViewController {

    @FXML private ComboBox<String> planCB;
    @FXML private TextField cardNumberTF, expiryDateTF, cvvTF;

    private Subscriber currentSubscriber;

    @FXML
    public void initialize() {
        planCB.getItems().addAll("Premium Monthly - $9.99", "Premium Annual - $99.99");
        loadUserFromBin();
    }

    private void loadUserFromBin() {
        String email = LoggedInSession.getInstance().getEmail();
        try {
            currentSubscriber = SubscriberRepository.loadAll(new File("data/subscribers.bin")).stream()
                    .filter(subscriber -> subscriber.getEmail().equalsIgnoreCase(email))
                    .findFirst()
                    .orElse(null);
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Account Error", "Could not load audience account: " + e.getMessage());
        }
    }

    @FXML
    public void purchaseSubscription(ActionEvent actionEvent) {
        if (currentSubscriber == null) {
            showAlert(Alert.AlertType.ERROR, "Account Error", "Sign in with an audience account first.");
            return;
        }

        String plan = planCB.getValue();
        if (plan == null || cardNumberTF.getText().isEmpty()
                || expiryDateTF.getText().isEmpty() || cvvTF.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Error", "Missing information.");
            return;
        }

        double cost = plan.contains("99.99") ? 99.99 : 9.99;

        // CRA VR (Verification): Check if wallet has enough money
        if (currentSubscriber.getWalletBalance() >= cost) {
            double previousBalance = currentSubscriber.getWalletBalance();
            String previousPlan = currentSubscriber.getSubscriptionPlan();
            currentSubscriber.setWalletBalance(currentSubscriber.getWalletBalance() - cost);
            currentSubscriber.setSubscriptionPlan("Premium");

            try {
                saveAllToBin();
            } catch (IOException e) {
                currentSubscriber.setWalletBalance(previousBalance);
                currentSubscriber.setSubscriptionPlan(previousPlan);
                showAlert(Alert.AlertType.ERROR, "Account Error", "Could not save subscription: " + e.getMessage());
                return;
            }

            showAlert(Alert.AlertType.INFORMATION, "Success", "You are now a Premium member!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Insufficient Balance", "Please top up your wallet first.");
        }
    }

    private void saveAllToBin() throws IOException {
        File file = new File("data/subscribers.bin");
        List<Subscriber> subscribers = SubscriberRepository.loadAll(file);
        boolean replaced = false;
        for (int i = 0; i < subscribers.size(); i++) {
            if (subscribers.get(i).getEmail().equalsIgnoreCase(currentSubscriber.getEmail())) {
                subscribers.set(i, currentSubscriber);
                replaced = true;
                break;
            }
        }
        if (!replaced) {
            throw new IOException("The audience account no longer exists.");
        }
        SubscriberRepository.saveAll(file, subscribers);
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
