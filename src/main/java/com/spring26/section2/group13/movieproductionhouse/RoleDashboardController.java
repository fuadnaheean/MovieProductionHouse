package com.spring26.section2.group13.movieproductionhouse;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import javafx.event.ActionEvent;

public class RoleDashboardController {
    private record Feature(String name, String resource) {}

    private static final Map<String, List<Feature>> FEATURES = Map.of(
            "Actor", List.of(
                    new Feature("View Scripts", "Fuad/ActorViewScript.fxml"),
                    new Feature("Rehearsal Schedule", "Fuad/ActorAttendRehearsal.fxml"),
                    new Feature("Shooting Status", "Fuad/ActorShootSchedule.fxml"),
                    new Feature("Full Calendar", "Fuad/ActorShootSchedule.fxml"),
                    new Feature("Director Feedback", "Fuad/ActorPerformanceFeedback.fxml"),
                    new Feature("Costume & Makeup", "Fuad/ActorMakeupCostume.fxml"),
                    new Feature("Promotion Tasks", "Fuad/ActorPromotions.fxml"),
                    new Feature("Career Progress", "Fuad/ActorCareerDashboard.fxml")
            ),
            "Finance", List.of(
                    new Feature("Create Budget", "Fuad/FinanceCreateBudget.fxml"),
                    new Feature("Track Expenses", "Fuad/FinanceTrackExpenses.fxml"),
                    new Feature("Process Payments", "Fuad/FinanceProcessPayments.fxml"),
                    new Feature("Manage Investors", "Fuad/FinanceManageInvestors.fxml"),
                    new Feature("Generate Reports", "Fuad/FinanceGenerateReports.fxml"),
                    new Feature("Budget Overruns", "Fuad/FinanceBudgetOverruns.fxml"),
                    new Feature("Approve Purchases", "Fuad/FinanceApprovePurchases.fxml"),
                    new Feature("Daily Cashflow", "Fuad/FinanceDailyCashflow.fxml")
            ),
            "Director", List.of(
                    new Feature("Production Dashboard", "Safin/Director-Dash-view.fxml"),
                    new Feature("Ongoing Production", "Safin/Director-OngoingProduction-view.fxml"),
                    new Feature("Production Alerts", "Safin/Director-Alerts-view.fxml"),
                    new Feature("Daily Footage", "Safin/Director-Dailies-view.fxml"),
                    new Feature("Requests", "Safin/Director-Request-view.fxml"),
                    new Feature("Crew Assignment", "Safin/Director-Request-view.fxml"),
                    new Feature("Equipment & Set Logs", "Safin/Director-OngoingProduction-view.fxml"),
                    new Feature("Task Board", "Safin/Director-Dailies-view.fxml")
            ),
            "Producer", List.of(
                    new Feature("Daily Call Sheet", "Safin/Producer-CallSheet-view.fxml"),
                    new Feature("Log Incident", "Safin/Producer-CallSheet-view.fxml"),
                    new Feature("Emergency Resource Request", "Safin/Producer-CallSheet-view.fxml"),
                    new Feature("Set Location", "Safin/Producer-CallSheet-view.fxml"),
                    new Feature("Inventory Status", "Safin/Producer-CallSheet-view.fxml"),
                    new Feature("Component Completion", "Safin/Producer-CallSheet-view.fxml"),
                    new Feature("Secure Messaging", "Safin/Producer-CallSheet-view.fxml"),
                    new Feature("Directives", "Safin/Producer-CallSheet-view.fxml")
            ),
            "Executive", List.of(
                    new Feature("Review Pitches", "akkhorik/ExecutivePortal.fxml"),
                    new Feature("Approve Budgets", "akkhorik/ExecutivePortal.fxml"),
                    new Feature("Monitor Production", "akkhorik/ExecutivePortal.fxml"),
                    new Feature("Analyze Market Trends", "akkhorik/ExecutivePortal.fxml"),
                    new Feature("Approve Talent Deals", "akkhorik/ExecutivePortal.fxml"),
                    new Feature("Manage Milestones", "akkhorik/ExecutivePortal.fxml"),
                    new Feature("Review Test Screenings", "akkhorik/ExecutivePortal.fxml"),
                    new Feature("Evaluate ROI", "akkhorik/ExecutivePortal.fxml")
            ),
            "Exhibitor", List.of(
                    new Feature("Browse Films", "akkhorik/ExhibitorPortal.fxml"),
                    new Feature("Request Film Licenses", "akkhorik/ExhibitorPortal.fxml"),
                    new Feature("Download DCP", "akkhorik/ExhibitorPortal.fxml"),
                    new Feature("Schedule Screenings", "akkhorik/ExhibitorPortal.fxml"),
                    new Feature("Track Box Office", "akkhorik/ExhibitorPortal.fxml"),
                    new Feature("Manage KDM", "akkhorik/ExhibitorPortal.fxml"),
                    new Feature("End Engagement", "akkhorik/ExhibitorPortal.fxml"),
                    new Feature("Generate Settlement", "akkhorik/ExhibitorPortal.fxml")
            ),
            "Audience", List.of(
                    new Feature("Browse & Search Movies", "alif/audience-dash-view.fxml"),
                    new Feature("Watch a Movie", "alif/audience-player-view.fxml"),
                    new Feature("Playback History", "alif/audience-history-view.fxml"),
                    new Feature("Submit a Review", "alif/audience-review-view.fxml"),
                    new Feature("Premium Subscription", "alif/audience-premium-view.fxml"),
                    new Feature("Wallet", "alif/audience-wallet-view.fxml"),
                    new Feature("File a Complaint", "alif/audience-complaint-view.fxml"),
                    new Feature("Register an Audience Account", "alif/audience-signup-view.fxml")
            ),
            "Compliance Officer", List.of(
                    new Feature("Compliance Dashboard", "alif/compliance-dash-view.fxml"),
                    new Feature("Approve Content", "alif/compliance-approve-view.fxml"),
                    new Feature("Review Complaints", "alif/compliance-complaints-view.fxml"),
                    new Feature("Flag Content", "alif/compliance-flag-view.fxml"),
                    new Feature("Manage Guidelines", "alif/compliance-guidelines-view.fxml"),
                    new Feature("Assign Ratings", "alif/compliance-rating-view.fxml"),
                    new Feature("Generate Reports", "alif/compliance-reports-view.fxml"),
                    new Feature("Suspend Content", "alif/compliance-suspend-view.fxml")
            )
    );

    public static List<String> getFeatureNames(String role) {
        return FEATURES.getOrDefault(role, List.of()).stream()
                .map(Feature::name)
                .toList();
    }

    public static List<String> getFeatureResources(String role) {
        return FEATURES.getOrDefault(role, List.of()).stream()
                .map(Feature::resource)
                .toList();
    }

    @FXML private Label welcomeLabel;
    @FXML private VBox featuresBox;

    @FXML
    private void initialize() {
        LoggedInSession session = LoggedInSession.getInstance();
        String role = session.getUserRole();
        if (role == null) {
            welcomeLabel.setText("Please sign in to continue.");
            return;
        }

        welcomeLabel.setText("Welcome, " + session.getUserName() + "  |  " + role);
        List<Feature> features = FEATURES.get(role);
        if (features == null || features.size() != 8) {
            throw new IllegalStateException("No eight-feature dashboard is configured for role: " + role);
        }

        for (Feature feature : features) {
            Button button = new Button(feature.name());
            button.setMaxWidth(Double.MAX_VALUE);
            button.setOnAction(event -> openFeature(feature));
            featuresBox.getChildren().add(button);
        }
    }

    private void openFeature(Feature feature) {
        var resource = getClass().getResource(feature.resource());
        if (resource == null) {
            showError("Feature screen is missing: " + feature.resource());
            return;
        }

        try {
            Parent root = new FXMLLoader(resource).load();
            Stage featureStage = new Stage();
            featureStage.initOwner(featuresBox.getScene().getWindow());
            featureStage.setTitle(feature.name());
            featureStage.setScene(new javafx.scene.Scene(root, 850, 600));
            featureStage.show();
        } catch (IOException e) {
            showError("Could not open " + feature.name() + ": " + e.getMessage());
        }
    }

    @FXML
    private void logout(ActionEvent event) {
        try {
            com.spring26.section2.group13.movieproductionhouse.helpers.SceneSwitcher.sceneSwitch(
                    event, "login-view.fxml", "Movie Production House - Sign In");
            LoggedInSession.logout();
        } catch (IOException e) {
            showError("Could not return to sign in: " + e.getMessage());
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.setHeaderText("Unable to continue");
        alert.showAndWait();
    }
}
