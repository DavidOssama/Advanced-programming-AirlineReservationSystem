/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package com.mycompany.advanced_project;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author David
 */
public class ProgramUI extends Application {

    // ==================== 1. RUNTIME DATA & STATE ====================
    private final Manager admin = new Manager(1, "Omar Hassan", "omar.admin@gmail.com");
    private final List<Airline> airlines = new ArrayList<>();
    private final List<Flights> flights = new ArrayList<>();
    private final List<Passengers> passengers = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();
    private final List<Seat> seats = new ArrayList<>();

    private final Map<Integer, List<Seat>> flightSeatsMap = new HashMap<>();
    private final Map<Integer, String> flightDatesMap = new HashMap<>();
    private final Map<Integer, Airline> flightAirlineMap = new HashMap<>();
    private int nextPassengerId = 1;

    // ==================== 2. MANAGER UI CONTROLS ====================
    private TextField airlineNameField;
    private ComboBox<String> mgrAirlineBox;
    private TextField flightIdField, originField, destField, priceField, flightDateField, depField, arrField;
    private TextField econSeatsField, busSeatsField;
    private ComboBox<String> mgrFlightBox, mgrBookingBox, mgrSeatBox;
    private TextField modDestField, modPriceField, modDateField;
    private ListView<String> mgrAirlinesList, mgrFlightsList, mgrBookingsList;
    private Label mgrStatsLabel;

    // ==================== 3. PASSENGER UI CONTROLS ====================
    private TextField pNameField, pEmailField, pPassportField, pPhoneField;
    private ComboBox<String> userPassengerBox, userFlightBox, userSeatBox;
    private TextField bookDateField;
    private Label userProfileCardLabel;
    private ListView<String> userFlightsList, userSeatsList, userBookingsList;

    // ==================== 4. STAGE & TAB SETUP ====================
    @Override
    public void start(Stage primaryStage) {
        Tab managerTab = new Tab("  Manager Portal  ", buildManagerPortal());
        Tab userTab = new Tab("  Passenger Portal  ", buildPassengerPortal());
        managerTab.setClosable(false);
        userTab.setClosable(false);

        TabPane tabPane = new TabPane(managerTab, userTab);
        tabPane.setStyle("-fx-font-size: 13px; -fx-background-color: #f4f6f9;");
        tabPane.getSelectionModel().selectedItemProperty().addListener((obs, oldT, newT) -> refreshAll());

        refreshAll();
        primaryStage.setTitle("Airport Management System");
        primaryStage.setScene(new Scene(tabPane, 1120, 760));
        primaryStage.show();
    }

    // ==================== 5. MANAGER PORTAL LAYOUT ====================
    private BorderPane buildManagerPortal() {
        BorderPane layout = new BorderPane();
        layout.setPadding(new Insets(16));
        layout.setStyle("-fx-background-color: #f4f6f9;");

        layout.setTop(headerBlock(
                "Airport Operations — Manager Portal",
                "Add airlines, schedule flights with date & times, and manage operations with buttons."
        ));

        // -- Partition 5A: Airlines Setup Card --
        airlineNameField = styledField("e.g. EgyptAir");
        Button addAirlineBtn = primaryButton("Add Airline");
        addAirlineBtn.setOnAction(e -> addAirline());

        GridPane sec1Grid = twoColumnGrid();
        sec1Grid.add(fieldLabel("Airline Name"), 0, 0);
        sec1Grid.add(airlineNameField, 1, 0);
        sec1Grid.add(addAirlineBtn, 1, 1);

        // -- Partition 5B: Create Flight Card --
        mgrAirlineBox = new ComboBox<>();
        mgrAirlineBox.setMaxWidth(Double.MAX_VALUE);
        flightIdField = styledField("e.g. 101");
        originField = styledField("e.g. Cairo");
        destField = styledField("e.g. London");
        priceField = styledField("e.g. 850");
        flightDateField = styledField("e.g. 2026-12-20");
        depField = styledField("e.g. 10:00");
        arrField = styledField("e.g. 15:30");
        econSeatsField = styledField("e.g. 20");
        busSeatsField = styledField("e.g. 6");

        Button addFlightBtn = primaryButton("Create Flight & Generate Seats");
        addFlightBtn.setOnAction(e -> addFlight());

        GridPane sec2Grid = twoColumnGrid();
        sec2Grid.add(fieldLabel("Select Airline"), 0, 0);
        sec2Grid.add(mgrAirlineBox, 1, 0);
        sec2Grid.add(fieldLabel("Flight ID"), 0, 1);
        sec2Grid.add(flightIdField, 1, 1);
        sec2Grid.add(fieldLabel("Origin"), 0, 2);
        sec2Grid.add(originField, 1, 2);
        sec2Grid.add(fieldLabel("Destination"), 0, 3);
        sec2Grid.add(destField, 1, 3);
        sec2Grid.add(fieldLabel("Ticket Price ($)"), 0, 4);
        sec2Grid.add(priceField, 1, 4);
        sec2Grid.add(fieldLabel("Flight Date"), 0, 5);
        sec2Grid.add(flightDateField, 1, 5);
        sec2Grid.add(fieldLabel("Departure Time"), 0, 6);
        sec2Grid.add(depField, 1, 6);
        sec2Grid.add(fieldLabel("Arrival Time"), 0, 7);
        sec2Grid.add(arrField, 1, 7);
        sec2Grid.add(fieldLabel("Economy Seats"), 0, 8);
        sec2Grid.add(econSeatsField, 1, 8);
        sec2Grid.add(fieldLabel("Business Seats"), 0, 9);
        sec2Grid.add(busSeatsField, 1, 9);
        sec2Grid.add(addFlightBtn, 1, 10);

        // -- Partition 5C: Modify or Cancel Card --
        mgrFlightBox = new ComboBox<>();
        mgrFlightBox.setMaxWidth(Double.MAX_VALUE);
        modDestField = styledField("New Destination");
        modPriceField = styledField("New Price ($)");

        Button modFlightBtn = secondaryButton("Update Flight");
        modFlightBtn.setOnAction(e -> modifyFlight());
        Button dropFlightBtn = dangerButton("Drop Flight");
        dropFlightBtn.setOnAction(e -> dropFlight());

        mgrBookingBox = new ComboBox<>();
        mgrBookingBox.setMaxWidth(Double.MAX_VALUE);
        mgrSeatBox = new ComboBox<>();
        mgrSeatBox.setMaxWidth(Double.MAX_VALUE);
        modDateField = styledField("New Date (YYYY-MM-DD)");

        Button modBookingBtn = secondaryButton("Update Booking");
        modBookingBtn.setOnAction(e -> modifyBooking());
        Button cancelBookingBtn = dangerButton("Cancel Booking");
        cancelBookingBtn.setOnAction(e -> cancelBooking());

        GridPane sec3Grid = twoColumnGrid();
        sec3Grid.add(fieldLabel("Select Flight"), 0, 0);
        sec3Grid.add(mgrFlightBox, 1, 0);
        sec3Grid.add(fieldLabel("New Destination"), 0, 1);
        sec3Grid.add(modDestField, 1, 1);
        sec3Grid.add(fieldLabel("New Price"), 0, 2);
        sec3Grid.add(modPriceField, 1, 2);
        sec3Grid.add(new HBox(8, modFlightBtn, dropFlightBtn), 1, 3);
        sec3Grid.add(fieldLabel("Select Booking"), 0, 4);
        sec3Grid.add(mgrBookingBox, 1, 4);
        sec3Grid.add(fieldLabel("Reassign Seat"), 0, 5);
        sec3Grid.add(mgrSeatBox, 1, 5);
        sec3Grid.add(fieldLabel("New Date"), 0, 6);
        sec3Grid.add(modDateField, 1, 6);
        sec3Grid.add(new HBox(8, modBookingBtn, cancelBookingBtn), 1, 7);

        VBox sectionsColumn = new VBox(14,
                createCard("1. Airlines Setup", sec1Grid),
                createCard("2. Create Flight", sec2Grid),
                createCard("3. Modify or Cancel", sec3Grid)
        );
        sectionsColumn.setPadding(new Insets(4, 12, 4, 2));

        ScrollPane leftScroll = new ScrollPane(sectionsColumn);
        leftScroll.setFitToWidth(true);
        leftScroll.setPrefWidth(490);
        leftScroll.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        layout.setLeft(leftScroll);

        // -- Partition 5D: Manager Overview Lists & Inspection Buttons --
        mgrStatsLabel = new Label();
        mgrStatsLabel.setStyle("-fx-font-size: 12.5px; -fx-font-weight: bold; -fx-text-fill: #334155;");

        mgrAirlinesList = new ListView<>();
        mgrAirlinesList.setPrefHeight(115);
        mgrFlightsList = new ListView<>();
        mgrFlightsList.setPrefHeight(155);
        mgrBookingsList = new ListView<>();
        mgrBookingsList.setPrefHeight(140);

        Button inspectAirlineBtn = secondaryButton("Inspect Airline");
        inspectAirlineBtn.setOnAction(e -> inspectSelectedAirline());
        Button inspectFlightBtn = secondaryButton("Inspect Flight");
        inspectFlightBtn.setOnAction(e -> inspectSelectedFlight());
        Button refreshMgrBtn = primaryButton("Sync Now");
        refreshMgrBtn.setOnAction(e -> refreshAll());

        VBox rightContent = new VBox(8,
                mgrStatsLabel,
                fieldLabel("Airlines (ID + Name + Number of Flights)"), mgrAirlinesList,
                fieldLabel("Flights"), mgrFlightsList,
                fieldLabel("Bookings"), mgrBookingsList,
                new HBox(8, inspectAirlineBtn, inspectFlightBtn, refreshMgrBtn)
        );
        VBox.setVgrow(rightContent, Priority.ALWAYS);

        VBox rightCard = createCard("Airport Overview", rightContent);
        BorderPane.setMargin(rightCard, new Insets(4, 0, 4, 8));
        layout.setCenter(rightCard);

        return layout;
    }

    // ==================== 6. PASSENGER PORTAL LAYOUT ====================
    private BorderPane buildPassengerPortal() {
        BorderPane layout = new BorderPane();
        layout.setPadding(new Insets(16));
        layout.setStyle("-fx-background-color: #f4f6f9;");

        layout.setTop(headerBlock(
                "Passenger Booking Portal",
                "Step 1: Create your profile (ID is auto-generated). Step 2: Pick a flight & open seat using buttons."
        ));

        // -- Partition 6A: Passenger Registration Card --
        pNameField = styledField("e.g. David Ossama");
        pEmailField = styledField("e.g. david@gmail.com");
        pPassportField = styledField("e.g. A12345678");
        pPhoneField = styledField("e.g. 01012345678");

        Button savePassengerBtn = primaryButton("Create Passenger Profile (Auto ID)");
        savePassengerBtn.setOnAction(e -> createPassenger());

        GridPane step1Grid = twoColumnGrid();
        step1Grid.add(fieldLabel("Full Name"), 0, 0);
        step1Grid.add(pNameField, 1, 0);
        step1Grid.add(fieldLabel("Email Address"), 0, 1);
        step1Grid.add(pEmailField, 1, 1);
        step1Grid.add(fieldLabel("Passport Number"), 0, 2);
        step1Grid.add(pPassportField, 1, 2);
        step1Grid.add(fieldLabel("Phone Number"), 0, 3);
        step1Grid.add(pPhoneField, 1, 3);
        step1Grid.add(savePassengerBtn, 1, 4);

        // -- Partition 6B: Seat Reservation Card (Locked Flight Date) --
        userPassengerBox = new ComboBox<>();
        userPassengerBox.setMaxWidth(Double.MAX_VALUE);
        userPassengerBox.setOnAction(e -> refreshUserScreen());

        userFlightBox = new ComboBox<>();
        userFlightBox.setMaxWidth(Double.MAX_VALUE);
        userFlightBox.setOnAction(e -> {
            syncBookingDateWithSelectedFlight();
            refreshUserSeatBox();
            refreshUserScreen();
        });

        userSeatBox = new ComboBox<>();
        userSeatBox.setMaxWidth(Double.MAX_VALUE);

        bookDateField = lockedField("Auto-filled from selected flight");

        Button bookBtn = primaryButton("Reserve Seat & Confirm Booking");
        bookBtn.setOnAction(e -> reserveAndBook());
        Button viewFlightDetailsBtn = secondaryButton("Flight Details");
        viewFlightDetailsBtn.setOnAction(e -> viewSelectedFlightDetails());

        GridPane step2Grid = twoColumnGrid();
        step2Grid.add(fieldLabel("Select Passenger"), 0, 0);
        step2Grid.add(userPassengerBox, 1, 0);
        step2Grid.add(fieldLabel("Select Flight"), 0, 1);
        step2Grid.add(userFlightBox, 1, 1);
        step2Grid.add(fieldLabel("Choose Open Seat"), 0, 2);
        step2Grid.add(userSeatBox, 1, 2);
        step2Grid.add(fieldLabel("Flight Date (Locked)"), 0, 3);
        step2Grid.add(bookDateField, 1, 3);
        step2Grid.add(new HBox(8, bookBtn, viewFlightDetailsBtn), 1, 4);

        VBox leftColumn = new VBox(14,
                createCard("Step 1: Passenger Registration", step1Grid),
                createCard("Step 2: Reserve Your Seat", step2Grid)
        );
        leftColumn.setPadding(new Insets(4, 12, 4, 2));

        ScrollPane leftScroll = new ScrollPane(leftColumn);
        leftScroll.setFitToWidth(true);
        leftScroll.setPrefWidth(490);
        leftScroll.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        layout.setLeft(leftScroll);

        // -- Partition 6C: Passenger Dashboard Lists --
        userProfileCardLabel = new Label("No passenger selected yet.");
        userProfileCardLabel.setStyle("-fx-font-size: 12.5px; -fx-text-fill: #1e293b; -fx-font-weight: bold;");

        userFlightsList = new ListView<>();
        userFlightsList.setPrefHeight(130);
        userSeatsList = new ListView<>();
        userSeatsList.setPrefHeight(120);
        userBookingsList = new ListView<>();
        userBookingsList.setPrefHeight(130);

        VBox rightContent = new VBox(8,
                userProfileCardLabel,
                fieldLabel("Available Flights"), userFlightsList,
                fieldLabel("Open Seats on Selected Flight"), userSeatsList,
                fieldLabel("Your Reservations"), userBookingsList
        );
        VBox.setVgrow(rightContent, Priority.ALWAYS);

        VBox rightCard = createCard("Passenger Dashboard", rightContent);
        BorderPane.setMargin(rightCard, new Insets(4, 0, 4, 8));
        layout.setCenter(rightCard);

        return layout;
    }

    // ==================== 7. MANAGER & PASSENGER ACTIONS ====================
    private void addAirline() {
        try {
            String name = airlineNameField.getText().trim();
            Airline a = new Airline(airlines.size() + 1, name);
            airlines.add(a);
            admin.addAirline(a);
            airlineNameField.clear();
            refreshAll();
            mgrAirlineBox.getSelectionModel().selectLast();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void addFlight() {
        try {
            int aIdx = mgrAirlineBox.getSelectionModel().getSelectedIndex();
            if (airlines.isEmpty() || aIdx < 0 || aIdx >= airlines.size()) {
                throw new IllegalStateException("Please add and select an airline first.");
            }
            Airline chosenAirline = airlines.get(aIdx);

            int id = Integer.parseInt(flightIdField.getText().trim());
            String origin = originField.getText().trim();
            String dest = destField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            String fDate = flightDateField.getText().trim();
            String dep = depField.getText().trim();
            String arr = arrField.getText().trim();
            int econCount = Integer.parseInt(econSeatsField.getText().trim());
            int busCount = Integer.parseInt(busSeatsField.getText().trim());

            if (fDate.isEmpty()) {
                throw new IllegalArgumentException("Please enter a flight date.");
            }
            if (dep.isEmpty() || arr.isEmpty()) {
                throw new IllegalArgumentException("Please enter departure and arrival times.");
            }
            if (econCount < 0 || busCount < 0 || (econCount + busCount) <= 0) {
                throw new IllegalArgumentException("Enter at least 1 Economy or Business seat.");
            }

            Flights f = new Flights(id, origin, price, dest, dep, arr);
            flights.add(f);
            flightDatesMap.put(id, fDate);
            flightAirlineMap.put(id, chosenAirline);
            admin.addFlight(f);

            List<Seat> generated = generateFlightSeats(id, econCount, busCount);
            flightSeatsMap.put(id, generated);
            seats.addAll(generated);

            flightIdField.clear();
            originField.clear();
            destField.clear();
            priceField.clear();
            flightDateField.clear();
            depField.clear();
            arrField.clear();
            econSeatsField.clear();
            busSeatsField.clear();
            refreshAll();
        } catch (NumberFormatException ex) {
            showError("Flight ID and seat counts must be whole numbers; Price must be a valid number.");
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private List<Seat> generateFlightSeats(int flightId, int economyCount, int businessCount) {
        List<Seat> created = new ArrayList<>();
        for (int i = 1; i <= businessCount; i++) {
            created.add(new Business("F" + flightId + "-B" + i, true));
        }
        for (int i = 1; i <= economyCount; i++) {
            created.add(new Economy("F" + flightId + "-E" + i, true));
        }
        return created;
    }

    private void modifyFlight() {
        try {
            int idx = mgrFlightBox.getSelectionModel().getSelectedIndex();
            if (idx < 0 || idx >= flights.size()) {
                throw new IllegalStateException("Please select a flight to update.");
            }
            String dest = modDestField.getText().trim();
            double price = Double.parseDouble(modPriceField.getText().trim());
            admin.modifyFlight(flights.get(idx), dest, price, true);
            modDestField.clear();
            modPriceField.clear();
            refreshAll();
        } catch (NumberFormatException ex) {
            showError("Enter a valid numeric price in 'New Price'.");
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void dropFlight() {
        try {
            int idx = mgrFlightBox.getSelectionModel().getSelectedIndex();
            if (idx < 0 || idx >= flights.size()) {
                throw new IllegalStateException("Please select a flight to drop.");
            }
            Flights f = flights.remove(idx);
            flightDatesMap.remove(f.getflightID());
            flightAirlineMap.remove(f.getflightID());
            List<Seat> removedSeats = flightSeatsMap.remove(f.getflightID());
            if (removedSeats != null) {
                seats.removeAll(removedSeats);
            }
            admin.dropFlight(f);
            refreshAll();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void modifyBooking() {
        try {
            int bIdx = mgrBookingBox.getSelectionModel().getSelectedIndex();
            int sIdx = mgrSeatBox.getSelectionModel().getSelectedIndex();
            if (bIdx < 0 || bIdx >= bookings.size() || sIdx < 0 || sIdx >= seats.size()) {
                throw new IllegalStateException("Please select a booking and a seat first.");
            }
            String date = modDateField.getText().trim();
            if (date.isEmpty()) {

                date = bookings.get(bIdx).getBookingDate();

            }
            admin.modifyBooking(bookings.get(bIdx), date, seats.get(sIdx));
            modDateField.clear();
            refreshAll();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void cancelBooking() {
        try {
            int bIdx = mgrBookingBox.getSelectionModel().getSelectedIndex();
            if (bIdx < 0 || bIdx >= bookings.size()) {
                throw new IllegalStateException("Please select a booking first.");
            }
            Booking b = bookings.get(bIdx);

            if (b.getSeat() != null) {
                b.getSeat().isAvailable = true;

            }
            admin.cancelBooking(b);
            refreshAll();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void createPassenger() {
        try {
            Passengers p = new Passengers(
                    nextPassengerId++,
                    pNameField.getText().trim(),
                    pEmailField.getText().trim(),
                    pPassportField.getText().trim(),
                    pPhoneField.getText().trim()
            );
            passengers.add(p);
            pNameField.clear();
            pEmailField.clear();
            pPassportField.clear();
            pPhoneField.clear();
            refreshAll();
            userPassengerBox.getSelectionModel().selectLast();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void reserveAndBook() {
        try {
            int pIdx = userPassengerBox.getSelectionModel().getSelectedIndex();
            int fIdx = userFlightBox.getSelectionModel().getSelectedIndex();
            if (pIdx < 0 || pIdx >= passengers.size()) {
                throw new IllegalStateException("Create or select your passenger profile in Step 1 first.");
            }
            if (fIdx < 0 || fIdx >= flights.size()) {
                throw new IllegalStateException("No flight selected. Ask the Manager to create a flight first.");
            }

            Flights selectedFlight = flights.get(fIdx);
            List<Seat> availableSeats = getAvailableSeatsForFlight(selectedFlight.getflightID());
            int sIdx = userSeatBox.getSelectionModel().getSelectedIndex();
            if (availableSeats.isEmpty() || sIdx < 0 || sIdx >= availableSeats.size()) {
                throw new IllegalStateException("No available seats left on this flight.");
            }

            String date = flightDatesMap.getOrDefault(selectedFlight.getflightID(), "");
            Passengers p = passengers.get(pIdx);
            Seat chosenSeat = availableSeats.get(sIdx);

            // Booking constructor checks availability and sets chosenSeat.isAvailable = false
            Booking b = new Booking(date, chosenSeat);
            p.CreateBooking(b);
            admin.addBooking(b, p);
            bookings.add(b);
            refreshAll();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    // ==================== 8. INSPECTION & DATA HELPERS ====================
    private void inspectSelectedAirline() {
        int idx = mgrAirlinesList.getSelectionModel().getSelectedIndex();
        if (idx < 0 || idx >= airlines.size()) {
            showInfo("Airline Info", "Select an airline from the list to inspect.");
            return;
        }
        Airline target = airlines.get(idx);
        showInfo("Airline Details", formatAirline(target, idx + 1) + "\nNumber of Flights: " + countFlightsForAirline(target));
    }

    private void inspectSelectedFlight() {
        int idx = mgrFlightsList.getSelectionModel().getSelectedIndex();
        if (idx < 0 || idx >= flights.size()) {
            showInfo("Flight Info", "Select a flight from the list to inspect.");
            return;
        }
        Flights f = flights.get(idx);
        int id = f.getflightID();
        showInfo("Flight Details", "Flight #" + id
                + "\nAirline: " + getAirlineLabel(id)
                + "\nDestination: " + f.getDestination()
                + "\nDate: " + flightDatesMap.getOrDefault(id, "-"));
    }

    private void viewSelectedFlightDetails() {
        int idx = userFlightBox.getSelectionModel().getSelectedIndex();
        if (idx < 0 || idx >= flights.size()) {
            showInfo("Flight Details", "Select a flight first.");
            return;
        }
        Flights f = flights.get(idx);
        int id = f.getflightID();
        showInfo("Selected Flight", "Flight #" + id + " (" + getAirlineLabel(id) + ")"
                + "\nDestination: " + f.getDestination()
                + "\nDate: " + flightDatesMap.getOrDefault(id, "-"));
    }

    private void syncBookingDateWithSelectedFlight() {
        int fIdx = userFlightBox.getSelectionModel().getSelectedIndex();
        if (fIdx >= 0 && fIdx < flights.size()) {
            bookDateField.setText(flightDatesMap.getOrDefault(flights.get(fIdx).getflightID(), ""));
        } else {
            bookDateField.clear();
        }
    }

    private List<Seat> getAvailableSeatsForFlight(int flightId) {
        List<Seat> free = new ArrayList<>();
        for (Seat s : flightSeatsMap.getOrDefault(flightId, List.of())) {
            if (s.getisAvailable()) {
                free.add(s);
            }
        }
        return free;
    }

    private int countSeatsByType(int flightId, Class<? extends Seat> seatClass) {
        int count = 0;
        for (Seat s : flightSeatsMap.getOrDefault(flightId, List.of())) {
            if (seatClass.isInstance(s)) {
                count++;
            }
        }
        return count;
    }

    private int countFlightsForAirline(Airline target) {
        int count = 0;
        for (Airline assigned : flightAirlineMap.values()) {
            if (assigned == target) {
                count++;
            }
        }
        return count;
    }

    private String formatAirline(Airline a, int id) {
        if (a == null) {
            return "Unassigned";
        }
        String raw = a.toString();
        if (raw == null || raw.isBlank() || raw.contains("@")) {
            return "ID: " + id + " | Airline #" + id;
        }
        return raw.startsWith("ID:") ? raw : "ID: " + id + " | " + raw;
    }

    private String getAirlineLabel(int flightId) {
        Airline a = flightAirlineMap.get(flightId);
        int id = airlines.indexOf(a) + 1;
        return formatAirline(a, id > 0 ? id : 0);
    }

    // ==================== 9. VIEW REFRESH & SELECTION SYNC ====================
    private void refreshAll() {
        int selAirline = mgrAirlineBox.getSelectionModel().getSelectedIndex();
        int selFlight = mgrFlightBox.getSelectionModel().getSelectedIndex();
        int selBooking = mgrBookingBox.getSelectionModel().getSelectedIndex();
        int selMgrSeat = mgrSeatBox.getSelectionModel().getSelectedIndex();
        int selUserPass = userPassengerBox.getSelectionModel().getSelectedIndex();
        int selUserFlight = userFlightBox.getSelectionModel().getSelectedIndex();

        mgrAirlineBox.getItems().clear();
        for (int i = 0; i < airlines.size(); i++) {
            Airline a = airlines.get(i);
            mgrAirlineBox.getItems().add(formatAirline(a, i + 1) + " (" + countFlightsForAirline(a) + " flights)");
        }
        restoreSelection(mgrAirlineBox, selAirline);

        mgrFlightBox.getItems().clear();
        userFlightBox.getItems().clear();
        for (Flights f : flights) {
            int id = f.getflightID();
            int econTotal = countSeatsByType(id, Economy.class);
            int busTotal = countSeatsByType(id, Business.class);
            String fDate = flightDatesMap.getOrDefault(id, "-");
            String item = "#" + id + " (" + getAirlineLabel(id) + ") -> " + f.getDestination()
                    + " | Date: " + fDate + " | Econ: " + econTotal + ", Bus: " + busTotal;
            mgrFlightBox.getItems().add(item);
            userFlightBox.getItems().add(item);
        }
        restoreSelection(mgrFlightBox, selFlight);
        restoreSelection(userFlightBox, selUserFlight);

        mgrBookingBox.getItems().clear();
        for (int i = 0; i < bookings.size(); i++) {
            Booking b = bookings.get(i);

            mgrBookingBox.getItems().add("Booking #" + (i + 1) + " | Date: " + b.getBookingDate() + " | Active: " + b.isStatus());

        }
        restoreSelection(mgrBookingBox, selBooking);

        mgrSeatBox.getItems().clear();
        for (Seat s : seats) {
            mgrSeatBox.getItems().add(s.seatNumber + " (" + (s.getisAvailable() ? "Free" : "Reserved") + ")");
        }
        restoreSelection(mgrSeatBox, selMgrSeat);

        userPassengerBox.getItems().clear();
        for (Passengers p : passengers) {
            userPassengerBox.getItems().add(p.getName() + " [ID: " + p.getUserID() + "]");
        }
        restoreSelection(userPassengerBox, selUserPass);

        syncBookingDateWithSelectedFlight();
        refreshUserSeatBox();
        refreshManagerOverview();
        refreshUserScreen();
    }

    private void refreshUserSeatBox() {
        int selUserSeat = userSeatBox.getSelectionModel().getSelectedIndex();
        userSeatBox.getItems().clear();
        int fIdx = userFlightBox.getSelectionModel().getSelectedIndex();
        if (fIdx >= 0 && fIdx < flights.size()) {
            for (Seat s : getAvailableSeatsForFlight(flights.get(fIdx).getflightID())) {
                userSeatBox.getItems().add(s.seatNumber + " — " + s.getClass().getSimpleName());
            }
        }
        restoreSelection(userSeatBox, selUserSeat);
    }

    private void refreshManagerOverview() {
        mgrStatsLabel.setText("Airlines: " + airlines.size()
                + "   |   Flights: " + flights.size()
                + "   |   Passengers: " + passengers.size()
                + "   |   Bookings: " + bookings.size());

        mgrAirlinesList.getItems().clear();
        for (int i = 0; i < airlines.size(); i++) {
            Airline a = airlines.get(i);
            mgrAirlinesList.getItems().add(formatAirline(a, i + 1) + "  •  Flights: " + countFlightsForAirline(a));
        }

        mgrFlightsList.getItems().clear();
        for (Flights f : flights) {
            int id = f.getflightID();
            mgrFlightsList.getItems().add("Flight #" + id
                    + "  •  " + getAirlineLabel(id)
                    + "  •  To: " + f.getDestination()
                    + "  •  Date: " + flightDatesMap.getOrDefault(id, "-")
                    + "  •  Econ: " + countSeatsByType(id, Economy.class)
                    + " / Bus: " + countSeatsByType(id, Business.class)
                    + "  •  Open: " + getAvailableSeatsForFlight(id).size());
        }

        mgrBookingsList.getItems().clear();
        for (int i = 0; i < bookings.size(); i++) {
            Booking b = bookings.get(i);
            mgrBookingsList.getItems().add("Booking #" + (i + 1)

                    + "  •  Date: " + b.getBookingDate()
                    + "  •  Seat: " + (b.getSeat() != null ? b.getSeat().seatNumber : "-")
                    + "  •  " + (b.isStatus() ? "ACTIVE" : "CANCELLED"));

        }
    }

    private void refreshUserScreen() {
        int pIdx = userPassengerBox.getSelectionModel().getSelectedIndex();
        if (pIdx >= 0 && pIdx < passengers.size()) {
            Passengers p = passengers.get(pIdx);
            userProfileCardLabel.setText("Active Passenger: " + p.getName()
                    + "  |  ID: " + p.getUserID()
                    + "  |  Passport: " + p.getPassportID());
        } else {
            userProfileCardLabel.setText("No passenger selected — create a profile in Step 1.");
        }

        userFlightsList.getItems().clear();
        for (Flights f : flights) {
            int id = f.getflightID();
            userFlightsList.getItems().add("Flight #" + id
                    + "  •  " + getAirlineLabel(id)
                    + "  •  To: " + f.getDestination()
                    + "  •  Date: " + flightDatesMap.getOrDefault(id, "-")
                    + "  •  Econ: " + countSeatsByType(id, Economy.class)
                    + " / Bus: " + countSeatsByType(id, Business.class));
        }

        userSeatsList.getItems().clear();
        int fIdx = userFlightBox.getSelectionModel().getSelectedIndex();
        if (fIdx >= 0 && fIdx < flights.size()) {
            for (Seat s : getAvailableSeatsForFlight(flights.get(fIdx).getflightID())) {
                userSeatsList.getItems().add("Seat " + s.seatNumber + "  •  " + s.getClass().getSimpleName() + " (OPEN)");
            }
        }

        userBookingsList.getItems().clear();
        for (int i = 0; i < bookings.size(); i++) {
            Booking b = bookings.get(i);
            userBookingsList.getItems().add("Booking #" + (i + 1)

                    + "  •  Date: " + b.getBookingDate()
                    + "  •  Seat: " + (b.getSeat() != null ? b.getSeat().seatNumber : "-")
                    + "  •  " + (b.isStatus() ? "ACTIVE" : "CANCELLED"));

        }
    }

    private void restoreSelection(ComboBox<String> box, int prevIndex) {
        if (box.getItems().isEmpty()) {
            return;
        }
        if (prevIndex >= 0 && prevIndex < box.getItems().size()) {
            box.getSelectionModel().select(prevIndex);
        } else {
            box.getSelectionModel().selectFirst();
        }
    }

    // ==================== 10. UI STYLING & ALERTS ====================
    private VBox headerBlock(String titleText, String subText) {
        Label header = new Label(titleText);
        header.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #1e293b;");
        Label subHeader = new Label(subText);
        subHeader.setStyle("-fx-font-size: 12px; -fx-text-fill: #64748b;");
        VBox topBar = new VBox(3, header, subHeader);
        topBar.setPadding(new Insets(0, 0, 12, 0));
        return topBar;
    }

    private VBox createCard(String title, Node content) {
        Label cardTitle = new Label(title);
        cardTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #0f172a;");

        VBox card = new VBox(10, cardTitle, content);
        card.setPadding(new Insets(14));
        card.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 8;"
                + "-fx-border-color: #dbe2ea;"
                + "-fx-border-radius: 8;"
        );
        return card;
    }

    private GridPane twoColumnGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER_LEFT);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setMinWidth(145);
        col1.setPrefWidth(145);

        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHgrow(Priority.ALWAYS);
        col2.setFillWidth(true);

        grid.getColumnConstraints().addAll(col1, col2);
        return grid;
    }

    private Label fieldLabel(String text) {
        Label lbl = new Label(text);
        lbl.setStyle("-fx-font-size: 12.5px; -fx-text-fill: #334155;");
        return lbl;
    }

    private TextField styledField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setMaxWidth(Double.MAX_VALUE);
        return tf;
    }

    private TextField lockedField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setEditable(false);
        tf.setFocusTraversable(false);
        tf.setMaxWidth(Double.MAX_VALUE);
        tf.setStyle("-fx-background-color: #e2e8f0; -fx-text-fill: #334155; -fx-font-weight: bold;");
        return tf;
    }

    private Button primaryButton(String text) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 7 14 7 14; -fx-background-radius: 6; -fx-cursor: hand;");
        return btn;
    }

    private Button secondaryButton(String text) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: #0f766e; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 7 12 7 12; -fx-background-radius: 6; -fx-cursor: hand;");
        return btn;
    }

    private Button dangerButton(String text) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: #dc2626; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 7 12 7 12; -fx-background-radius: 6; -fx-cursor: hand;");
        return btn;
    }

    private void showInfo(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Notice");
        alert.setHeaderText(null);
        alert.setContentText(msg != null && !msg.isEmpty() ? msg : "Please check your inputs and try again.");
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}