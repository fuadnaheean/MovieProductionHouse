package com.spring26.section2.group13.movieproductionhouse.alif;

import com.spring26.section2.group13.movieproductionhouse.LoggedInSession;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class AudienceWalletViewController {

    @FXML private Label currentBalanceLabel;
    @FXML private TextField rechargeAmountTF;
    @FXML private ComboBox<String> paymentMethodCB;

    private Subscriber currentSubscriber;

    @FXML
    public void initialize() {
        paymentMethodCB.getItems().addAll("Credit Card", "Debit Card", "bKash", "Nagad");
        loadUserFromBin();
    }

    private void loadUserFromBin() {
        String email = LoggedInSession.getInstance().getEmail();
        try {
            currentSubscriber = SubscriberRepository.loadAll(new File("data/subscribers.bin")).stream()
                    .filter(subscriber -> subscriber.getEmail().equalsIgnoreCase(email))
                    .findFirst()
                    .orElse(null);
            currentBalanceLabel.setText(currentSubscriber == null
                    ? "Audience account not found"
                    : "$" + String.format("%.2f", currentSubscriber.getWalletBalance()));
        } catch (IOException e) {
            currentBalanceLabel.setText("Wallet unavailable");
            showAlert(Alert.AlertType.ERROR, "Wallet Error", "Could not load wallet: " + e.getMessage());
        }
    }

    @FXML
    public void topUpWallet(ActionEvent actionEvent) {
        if (currentSubscriber == null) {
            showAlert(Alert.AlertType.ERROR, "Wallet Error", "Sign in with an audience account first.");
            return;
        }
        if (paymentMethodCB.getValue() == null) {
            showAlert(Alert.AlertType.WARNING, "Payment Method Required", "Select a payment method.");
            return;
        }

        try {
            double amount = Double.parseDouble(rechargeAmountTF.getText());
            if (!Double.isFinite(amount) || amount <= 0) {
                showAlert(Alert.AlertType.WARNING, "Invalid Amount", "Enter a finite amount greater than zero.");
                return;
            }

            double previousBalance = currentSubscriber.getWalletBalance();
            currentSubscriber.setWalletBalance(currentSubscriber.getWalletBalance() + amount);
            try {
                saveAllToBin();
            } catch (IOException e) {
                currentSubscriber.setWalletBalance(previousBalance);
                throw e;
            }
            currentBalanceLabel.setText("$" + String.format("%.2f", currentSubscriber.getWalletBalance()));
            rechargeAmountTF.clear();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.WARNING, "Invalid Amount", "Enter a valid numeric amount.");
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Wallet Error", "Could not save wallet: " + e.getMessage());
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
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}