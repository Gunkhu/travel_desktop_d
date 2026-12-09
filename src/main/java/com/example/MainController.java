/*
* File: MainController.java
* Author: Csorba Péter
* Copyright: 2026, Csorba Péter
* Group: Szoft II/N
* Date: 2026-12-09
* Github: https://github.com/Gunkhu
* Licenc: MIT
*/
package com.example;

import java.util.List;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {

    @FXML
    private TableColumn<Travel, String> attractionCol;

    @FXML
    private TableColumn<Travel, String> cityCol;

    @FXML
    private TableColumn<Travel, String> countryCol;

    @FXML
    private TableColumn<Travel, Integer> idCol;

    @FXML
    private TableView<Travel> travelTable;


    @FXML

    void initialize(){
        System.out.println("init...");
        startLoad();
        initCols();
        
    }

    void initCols(){
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        cityCol.setCellValueFactory(new PropertyValueFactory<>("city"));
        countryCol.setCellValueFactory(new PropertyValueFactory<>("country"));
        attractionCol.setCellValueFactory(new PropertyValueFactory<>("attraction"));
    }

    void startLoad(){
        TravelRepository repo = new TravelRepository();
        List<Travel> travelList = repo.findAll();
        travelTable.getItems().addAll(travelList);
    }

    @FXML
    void onClickAboutButton(ActionEvent event) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("Travel");
        alert.setContentText("Travel\nVerzió: 1.0\nSzerző: Csorba Péter\nLicenc: MIT\nCsoport: II/N\nDátum: 2026.12.09");
        alert.initOwner(App.currentStage);
        alert.show();
    }

    @FXML
    void onClickExitButton(ActionEvent event) {
        Platform.exit();
    }

}
