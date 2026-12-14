/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package com.mycompany.advanced_project;

import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author David
 */
public class ProgramUI extends Application {

    private Manager admin;
    private Airline egyptAir;
    private final List<Flights> flightsList = new ArrayList<>();
    private final List<Passengers> passengersList = new ArrayList<>();
    private final List<Booking> bookingsList = new ArrayList<>();
    private final List<Seat> seatsList = new ArrayList<>();

    // --- Manager Tab Controls ---
    private TextArea liveScreenArea;
    private ComboBox<String> flightCombo;
    private ComboBox<String> bookingCombo;
    private ComboBox<String> passengerCombo;
    private ComboBox<String> seatCombo;

    private TextField destField;
    private TextField priceField;
    private TextField dateField;

    // --- Passenger Usage Tab Controls ---
    private ComboBox<String> userPassengerCombo;
    private ComboBox<String> userFlightCombo;
    private ComboBox<String> userSeatCombo;
    private TextField userBookingDateField;
    private TextArea userBookingsArea;

    private TextField newPassIdField;
    private TextField newPassNameField;
    private TextField newPassEmailField;
    private TextField newPassportField;
    private TextField newPhoneField;

    @Override
    public void start(Stage primaryStage) {
        try {
            initSampleData();

            Tab managerTab = new Tab("Manager Live Monitor", buildManagerView());
            managerTab.setClosable(false);

            Tab passengerTab = new Tab("Passenger Usage", buildPassengerView());
            passengerTab.setClosable(false);

            TabPane tabPane = new TabPane(managerTab, passengerTab);
            tabPane.getSelectionModel().selectedItemProperty().addListener((obs, oldTab, newTab) -> {
                refreshSelectors();
                refreshScreen();
                refreshPassengerView();
            });

            refreshSelectors();
            refreshScreen();
            refreshPassengerView();

            Scene scene = new Scene(tabPane, 920, 620);
            primaryStage.setTitle("Airport Management System");
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (Exception ex) {
            showError("Startup Error: " + ex.getMessage());
        }
    }

    private VBox buildManagerView() {
        Label titleLabel = new Label("Airport Manager Live Monitor");
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        liveScreenArea = new TextArea();
        liveScreenArea.setEditable(false);
        liveScreenArea.setPrefRowCount(15);
        liveScreenArea.setStyle("-fx-font-family: 'Consolas', 'Courier New', monospace;");

        flightCombo = new ComboBox<>();
        bookingCombo = new ComboBox<>();
        passengerCombo = new ComboBox<>();
        seatCombo = new ComboBox<>();

        destField = new TextField("London Heathrow");
        destField.setPromptText("New Destination");

        priceField = new TextField("900.0");
        priceField.setPromptText("New Price");

        dateField = new TextField("2026-12-21");
        dateField.setPromptText("New Date (YYYY-MM-DD)");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(8);
        formGrid.setVgap(8);

        formGrid.add(new Label("Flight:"), 0, 0);
        formGrid.add(flightCombo, 1, 0);
        formGrid.add(new Label("New Dest:"), 2, 0);
        formGrid.add(destField, 3, 0);
        formGrid.add(new Label("New Price:"), 4, 0);
        formGrid.add(priceField, 5, 0);

        formGrid.add(new Label("Booking:"), 0, 1);
        formGrid.add(bookingCombo, 1, 1);
        formGrid.add(new Label("New Date:"), 2, 1);
        formGrid.add(dateField, 3, 1);
        formGrid.add(new Label("New Seat:"), 4, 1);
        formGrid.add(seatCombo, 5, 1);

        formGrid.add(new Label("Passenger:"), 0, 2);
        formGrid.add(passengerCombo, 1, 2);

        Button viewBtn = new Button("Refresh Screen");
        Button addFlightBtn = new Button("Add Flight");
        Button modifyFlightBtn = new Button("Modify Flight");
        Button modifyBookingBtn = new Button("Modify Booking");
        Button cancelBookingBtn = new Button("Cancel Booking");
        Button dropFlightBtn = new Button("Drop Flight");
        Button dropPassengerBtn = new Button("Drop Passenger");

        viewBtn.setOnAction(e -> refreshScreen());
        addFlightBtn.setOnAction(e -> handleAddFlight());
        modifyFlightBtn.setOnAction(e -> handleModifyFlight());
        modifyBookingBtn.setOnAction(e -> handleModifyBooking());
        cancelBookingBtn.setOnAction(e -> handleCancelBooking());
        dropFlightBtn.setOnAction(e -> handleDropFlight());
        dropPassengerBtn.setOnAction(e -> handleDropPassenger());

        HBox actionBar1 = new HBox(8, viewBtn, addFlightBtn, modifyFlightBtn, modifyBookingBtn);
        HBox actionBar2 = new HBox(8, cancelBookingBtn, dropFlightBtn, dropPassengerBtn);

        VBox box = new VBox(10, titleLabel, formGrid, actionBar1, actionBar2, liveScreenArea);
        box.setPadding(new Insets(14));
        return box;
    }

    private VBox buildPassengerView() {
        Label titleLabel = new Label("Passenger Booking & Profile Usage");
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // --- Quick Passenger Registration ---
        Label regLabel = new Label("1. Register New Passenger");
        regLabel.setStyle("-fx-font-weight: bold;");

        newPassIdField = new TextField();
        newPassIdField.setPromptText("User ID (e.g. 5)");
        newPassNameField = new TextField();
        newPassNameField.setPromptText("Full Name");
        newPassEmailField = new TextField();
        newPassEmailField.setPromptText("Email");
        newPassportField = new TextField();
        newPassportField.setPromptText("Passport ID");
        newPhoneField = new TextField();
        newPhoneField.setPromptText("Phone Number");

        Button registerBtn = new Button("Register Passenger");
        registerBtn.setOnAction(e -> handleRegisterPassenger());

        GridPane regGrid = new GridPane();
        regGrid.setHgap(8);
        regGrid.setVgap(8);
        regGrid.add(new Label("ID:"), 0, 0);
        regGrid.add(newPassIdField, 1, 0);
        regGrid.add(new Label("Name:"), 2, 0);
        regGrid.add(newPassNameField, 3, 0);
        regGrid.add(new Label("Email:"), 4, 0);
        regGrid.add(newPassEmailField, 5, 0);

        regGrid.add(new Label("Passport:"), 0, 1);
        regGrid.add(newPassportField, 1, 1);
        regGrid.add(new Label("Phone:"), 2, 1);
        regGrid.add(newPhoneField, 3, 1);
        regGrid.add(registerBtn, 4, 1);

        // --- Create Booking Form ---
        Label bookLabel = new Label("2. Create a Booking");
        bookLabel.setStyle("-fx-font-weight: bold;");

        userPassengerCombo = new ComboBox<>();
        userFlightCombo = new ComboBox<>();
        userSeatCombo = new ComboBox<>();
        userBookingDateField = new TextField("2026-12-25");
        userBookingDateField.setPromptText("Date (YYYY-MM-DD)");

        userPassengerCombo.setOnAction(e -> refreshPassengerView());

        Button createBookingBtn = new Button("Create Booking");
        Button refreshUserBtn = new Button("Refresh My View");
        createBookingBtn.setOnAction(e -> handleCreateBooking());
        refreshUserBtn.setOnAction(e -> refreshPassengerView());

        GridPane bookGrid = new GridPane();
        bookGrid.setHgap(8);
        bookGrid.setVgap(8);
        bookGrid.add(new Label("Passenger:"), 0, 0);
        bookGrid.add(userPassengerCombo, 1, 0);
        bookGrid.add(new Label("Flight:"), 2, 0);
        bookGrid.add(userFlightCombo, 3, 0);
        bookGrid.add(new Label("Seat:"), 4, 0);
        bookGrid.add(userSeatCombo, 5, 0);

        bookGrid.add(new Label("Date:"), 0, 1);
        bookGrid.add(userBookingDateField, 1, 1);
        bookGrid.add(createBookingBtn, 2, 1);
        bookGrid.add(refreshUserBtn, 3, 1);

        userBookingsArea = new TextArea();
        userBookingsArea.setEditable(false);
        userBookingsArea.setPrefRowCount(12);
        userBookingsArea.setStyle("-fx-font-family: 'Consolas', 'Courier New', monospace;");

        VBox box = new VBox(10, titleLabel, regLabel, regGrid, bookLabel, bookGrid, userBookingsArea);
        box.setPadding(new Insets(14));
        return box;
    }

    private void initSampleData() {
        try {
            egyptAir = new Airline(1, "EgyptAir");

            Flights f101 = new Flights(101, "Cairo", 850.0, "London", "10:00", "15:30");
            Flights f102 = new Flights(102, "Cairo", 420.0, "Dubai", "12:00", "17:00");
            flightsList.add(f101);
            flightsList.add(f102);

            Seat s12A = new Economy("12A", true);
            Seat s14B = new Business("14B", true);
            Seat s15C = new Economy("15C", true);
            seatsList.add(s12A);
            seatsList.add(s14B);
            seatsList.add(s15C);

            admin = new Manager(1, "Omar Hassan", "omar.admin@gmail.com");
            admin.addAirline(egyptAir);
            admin.addFlight(f101);
            admin.addFlight(f102);

            Passengers p1 = new Passengers(
                    3,
                    "David Ossama",
                    "david.ossama@gmail.com",
                    "A12345678",
                    "01012345678"
            );
            passengersList.add(p1);

            Booking b1 = new Booking("2026-12-20", s12A);
            p1.CreateBooking(b1);
            admin.addBooking(b1, p1);
            bookingsList.add(b1);
        } catch (Exception ex) {
            showError("Initialization Error: " + ex.getMessage());
        }
    }

    private void handleRegisterPassenger() {
        try {
            int id = Integer.parseInt(newPassIdField.getText().trim());
            String name = newPassNameField.getText().trim();
            String email = newPassEmailField.getText().trim();
            String passport = newPassportField.getText().trim();
            String phone = newPhoneField.getText().trim();

            Passengers newPassenger = new Passengers(id, name, email, passport, phone);
            passengersList.add(newPassenger);

            newPassIdField.clear();
            newPassNameField.clear();
            newPassEmailField.clear();
            newPassportField.clear();
            newPhoneField.clear();

            refreshSelectors();
            userPassengerCombo.getSelectionModel().selectLast();
            refreshPassengerView();
            refreshScreen();
        } catch (NumberFormatException ex) {
            showError("User ID must be a valid integer!");
        } catch (Exception ex) {
            showError("Registration Error: " + ex.getMessage());
        }
    }

    private void handleCreateBooking() {
        try {
            int pIdx = userPassengerCombo.getSelectionModel().getSelectedIndex();
            int sIdx = userSeatCombo.getSelectionModel().getSelectedIndex();
            if (pIdx < 0 || pIdx >= passengersList.size()) {
                throw new IllegalStateException("Select a passenger first!");
            }
            if (sIdx < 0 || sIdx >= seatsList.size()) {
                throw new IllegalStateException("Select a seat first!");
            }

            Passengers selectedPassenger = passengersList.get(pIdx);
            Seat selectedSeat = seatsList.get(sIdx);
            String date = userBookingDateField.getText().trim();

            Booking newBooking = new Booking(date, selectedSeat);
            selectedPassenger.CreateBooking(newBooking);
            admin.addBooking(newBooking, selectedPassenger);
            bookingsList.add(newBooking);

            refreshSelectors();
            refreshPassengerView();
            refreshScreen();
        } catch (Exception ex) {
            showError("Create Booking Error: " + ex.getMessage());
        }
    }

    private void handleAddFlight() {
        try {
            int nextId = 100 + flightsList.size() + 1;
            String dest = destField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            Flights newFlight = new Flights(nextId, "Cairo", price, dest, "14:00", "19:00");
            flightsList.add(newFlight);
            admin.addFlight(newFlight);
            refreshSelectors();
            refreshScreen();
        } catch (NumberFormatException ex) {
            showError("Price must be a valid number!");
        } catch (Exception ex) {
            showError("Add Flight Error: " + ex.getMessage());
        }
    }

    private void handleModifyFlight() {
        try {
            int idx = flightCombo.getSelectionModel().getSelectedIndex();
            if (idx < 0 || idx >= flightsList.size()) {
                throw new IllegalStateException("Select a flight first!");
            }
            Flights selected = flightsList.get(idx);
            String newDest = destField.getText().trim();
            double newPrice = Double.parseDouble(priceField.getText().trim());
            admin.modifyFlight(selected, newDest, newPrice, true);
            refreshSelectors();
            refreshScreen();
        } catch (NumberFormatException ex) {
            showError("Price must be a valid number!");
        } catch (Exception ex) {
            showError("Modify Flight Error: " + ex.getMessage());
        }
    }

    private void handleModifyBooking() {
        try {
            int bIdx = bookingCombo.getSelectionModel().getSelectedIndex();
            int sIdx = seatCombo.getSelectionModel().getSelectedIndex();
            if (bIdx < 0 || bIdx >= bookingsList.size()) {
                throw new IllegalStateException("Select a booking first!");
            }
            if (sIdx < 0 || sIdx >= seatsList.size()) {
                throw new IllegalStateException("Select a seat first!");
            }
            Booking selectedBooking = bookingsList.get(bIdx);
            Seat selectedSeat = seatsList.get(sIdx);
            String newDate = dateField.getText().trim();
            admin.modifyBooking(selectedBooking, newDate, selectedSeat);
            refreshSelectors();
            refreshScreen();
            refreshPassengerView();
        } catch (Exception ex) {
            showError("Modify Booking Error: " + ex.getMessage());
        }
    }

    private void handleCancelBooking() {
        try {
            int bIdx = bookingCombo.getSelectionModel().getSelectedIndex();
            if (bIdx < 0 || bIdx >= bookingsList.size()) {
                throw new IllegalStateException("Select a booking first!");
            }
            Booking selectedBooking = bookingsList.get(bIdx);
            admin.cancelBooking(selectedBooking);
            refreshSelectors();
            refreshScreen();
            refreshPassengerView();
        } catch (Exception ex) {
            showError("Cancel Booking Error: " + ex.getMessage());
        }
    }

    private void handleDropFlight() {
        try {
            int idx = flightCombo.getSelectionModel().getSelectedIndex();
            if (idx < 0 || idx >= flightsList.size()) {
                throw new IllegalStateException("Select a flight first!");
            }
            Flights selected = flightsList.get(idx);
            admin.dropFlight(selected);
            flightsList.remove(idx);
            refreshSelectors();
            refreshScreen();
        } catch (Exception ex) {
            showError("Drop Flight Error: " + ex.getMessage());
        }
    }

    private void handleDropPassenger() {
        try {
            int idx = passengerCombo.getSelectionModel().getSelectedIndex();
            if (idx < 0 || idx >= passengersList.size()) {
                throw new IllegalStateException("Select a passenger first!");
            }
            Passengers selected = passengersList.get(idx);
            admin.dropPassenger(selected);
            passengersList.remove(idx);
            refreshSelectors();
            refreshScreen();
            refreshPassengerView();
        } catch (Exception ex) {
            showError("Drop Passenger Error: " + ex.getMessage());
        }
    }

    private void refreshSelectors() {
        int prevPassIdx = userPassengerCombo != null ? userPassengerCombo.getSelectionModel().getSelectedIndex() : -1;

        flightCombo.getItems().clear();
        userFlightCombo.getItems().clear();
        for (Flights f : flightsList) {
            String label = "#" + f.getflightID() + " -> " + f.getDestination();
            flightCombo.getItems().add(label);
            userFlightCombo.getItems().add(label);
        }
        if (!flightCombo.getItems().isEmpty()) {
            flightCombo.getSelectionModel().selectFirst();
            userFlightCombo.getSelectionModel().selectFirst();
        }

        bookingCombo.getItems().clear();
        for (int i = 0; i < bookingsList.size(); i++) {
            Booking b = bookingsList.get(i);
            bookingCombo.getItems().add("Booking #" + (i + 1) + " (" + b.bookingDate + ")");
        }
        if (!bookingCombo.getItems().isEmpty()) {
            bookingCombo.getSelectionModel().selectFirst();
        }

        passengerCombo.getItems().clear();
        userPassengerCombo.getItems().clear();
        for (Passengers p : passengersList) {
            String pLabel = p.getName() + " [" + p.getPassportID() + "]";
            passengerCombo.getItems().add(pLabel);
            userPassengerCombo.getItems().add(pLabel);
        }
        if (!passengerCombo.getItems().isEmpty()) {
            passengerCombo.getSelectionModel().selectFirst();
            if (prevPassIdx >= 0 && prevPassIdx < userPassengerCombo.getItems().size()) {
                userPassengerCombo.getSelectionModel().select(prevPassIdx);
            } else {
                userPassengerCombo.getSelectionModel().selectFirst();
            }
        }

        seatCombo.getItems().clear();
        userSeatCombo.getItems().clear();
        for (Seat s : seatsList) {
            String sLabel = s.seatNumber + " (Avail: " + s.getisAvailable() + ")";
            seatCombo.getItems().add(sLabel);
            userSeatCombo.getItems().add(sLabel);
        }
        if (!seatCombo.getItems().isEmpty()) {
            seatCombo.getSelectionModel().selectFirst();
            userSeatCombo.getSelectionModel().selectFirst();
        }
    }

    private void refreshPassengerView() {
        try {
            if (userBookingsArea == null) {
                return;
            }
            int pIdx = userPassengerCombo.getSelectionModel().getSelectedIndex();
            StringBuilder sb = new StringBuilder();
            sb.append("================ PASSENGER PORTAL ================\n");

            if (pIdx >= 0 && pIdx < passengersList.size()) {
                Passengers p = passengersList.get(pIdx);
                sb.append("Selected Passenger: ").append(p.getName())
                  .append(" | Passport: ").append(p.getPassportID()).append("\n\n");
            } else {
                sb.append("No passenger selected.\n\n");
            }

            sb.append("--- Available Flights ---\n");
            for (Flights f : flightsList) {
                sb.append("Flight #").append(f.getflightID())
                  .append(" | Dest: ").append(f.getDestination()).append("\n");
            }

            sb.append("\n--- All System Bookings ---\n");
            for (int i = 0; i < bookingsList.size(); i++) {
                Booking b = bookingsList.get(i);
                sb.append("Booking #").append(i + 1)
                  .append(" | Date: ").append(b.bookingDate)
                  .append(" | Seat: ").append(b.seat != null ? b.seat.seatNumber : "None")
                  .append(" | Active: ").append(b.status).append("\n");
            }
            sb.append("==================================================\n");

            userBookingsArea.setText(sb.toString());
        } catch (Exception ex) {
            showError("Passenger View Error: " + ex.getMessage());
        }
    }

    private void refreshScreen() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("================ MANAGER LIVE SCREEN ================\n");
            sb.append("Operator: ").append(admin.name).append("\n\n");

            sb.append("--- Flights (").append(flightsList.size()).append(") ---\n");
            for (Flights f : flightsList) {
                sb.append("Flight #").append(f.getflightID())
                  .append(" | Dest: ").append(f.getDestination()).append("\n");
            }

            sb.append("\n--- Passengers (").append(passengersList.size()).append(") ---\n");
            for (Passengers p : passengersList) {
                sb.append(p.getName()).append(" | Passport: ").append(p.getPassportID()).append("\n");
            }

            sb.append("\n--- Bookings (").append(bookingsList.size()).append(") ---\n");
            for (int i = 0; i < bookingsList.size(); i++) {
                Booking b = bookingsList.get(i);
                sb.append("Booking #").append(i + 1)
                  .append(" | Date: ").append(b.bookingDate)
                  .append(" | Seat: ").append(b.seat != null ? b.seat.seatNumber : "None")
                  .append(" | Active: ").append(b.status).append("\n");
            }

            sb.append("\n--- Seats ---\n");
            for (Seat s : seatsList) {
                sb.append("Seat ").append(s.seatNumber)
                  .append(" | Available: ").append(s.getisAvailable()).append("\n");
            }
            sb.append("====================================================\n");

            liveScreenArea.setText(sb.toString());
        } catch (Exception ex) {
            showError("Screen Refresh Error: " + ex.getMessage());
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("System Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}