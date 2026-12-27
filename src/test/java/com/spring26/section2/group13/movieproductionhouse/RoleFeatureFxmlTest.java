package com.spring26.section2.group13.movieproductionhouse;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class RoleFeatureFxmlTest {
    @BeforeAll
    static void startJavaFx() throws InterruptedException {
        CountDownLatch started = new CountDownLatch(1);
        Platform.startup(started::countDown);
        if (!started.await(10, TimeUnit.SECONDS)) {
            throw new IllegalStateException("JavaFX toolkit did not start.");
        }
    }

    @AfterAll
    static void stopJavaFx() {
        Platform.exit();
    }

    @Test
    void everyRoleFeatureScreenLoads() throws Exception {
        loadFxml("login-view.fxml");
        loadFxml("role-dashboard.fxml");

        for (String role : DemoAccountService.getRoles()) {
            for (String resource : RoleDashboardController.getFeatureResources(role).stream().distinct().toList()) {
                loadFxml(resource);
            }
        }
    }

    private void loadFxml(String resource) throws Exception {
        FutureTask<Parent> loadTask = new FutureTask<>(() -> {
            var url = RoleDashboardController.class.getResource(resource);
            assertNotNull(url, resource);
            return new FXMLLoader(url).load();
        });
        Platform.runLater(loadTask);
        loadTask.get(10, TimeUnit.SECONDS);
    }
}
