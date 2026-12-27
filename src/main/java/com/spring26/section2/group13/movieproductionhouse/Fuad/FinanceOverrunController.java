package com.spring26.section2.group13.movieproductionhouse.Fuad;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class FinanceOverrunController {
    @FXML
    private TableView<?> ActionoverrunTable;
    @FXML
    private TableColumn<?, ?> deptCol;
    @FXML
    private TableColumn<?, ?> actualCol;
    @FXML
    private TableColumn<?, ?> varianceCol;
    @FXML
    private TableColumn<?, ?> allocatedCol;

    @FXML
    public void initialize() {
    }

    @FXML
    public void handleApply(ActionEvent actionEvent) {
    }
}