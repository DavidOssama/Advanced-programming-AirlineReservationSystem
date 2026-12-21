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
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ProgramUI extends Application {

    // ==================== 1. DATA STORAGE ====================
    private final Manager admin = new Manager(1, "Omar Hassan", "omar.admin@gmail.com");
    private final List<Airline> airlines = new ArrayList<>();
    private final List<Flights> flights = new ArrayList<>();
    private final List<Passengers> passengers = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();
    private final List<Seat> seats = new ArrayList<>();

    // Extra maps to keep airline names, flight dates, flight airlines, and seats
    private final Map<Airline, String> airlineNames = new HashMap<>();
    private final Map<Integer, String> flightDates = new HashMap<>();
    private final Map<Integer, Airline> flightAirlines = new HashMap<>();
    private final Map<Integer, List<Seat>> flightSeats = new HashMap<>();
    private int nextPassengerId = 1;

    // ==================== 2. MANAGER CONTROLS ====================
    private TextField airlineNameField;
    private ComboBox<String> mgrAirlineBox;
    private TextField flightIdField, originField, destField, priceField, flightDateField, depField, arrField;
    private TextField econSeatsField, busSeatsField;
    private ComboBox<String> mgrFlightBox, mgrBookingBox, mgrSeatBox;
    private TextField modDestField, modPriceField, modDateField;
    private ListView<String> mgrAirlinesList, mgrFlightsList, mgrBookingsList;
    private Label mgrStatsLabel;

    // ==================== 3. PASSENGER CONTROLS ====================
    private TextField pNameField, pEmailField, pPassportField, pPhoneField;
    private ComboBox<String> userPassengerBox, userFlightBox, userSeatBox;
    private TextField bookDateField;
    private Label userProfileLabel;
    private ListView<String> userFlightsList, userSeatsList, userBookingsList;

    // ==================== 4. MAIN WINDOW & TABS ====================
    @Override
    public void start(Stage stage) {
        Tab managerTab = new Tab("Manager Portal", buildManagerTab());
        Tab passengerTab = new Tab("Passenger Portal", buildPassengerTab());
        managerTab.setClosable(false);
        passengerTab.setClosable(false);

        TabPane tabs = new TabPane(managerTab, passengerTab);
        // Refresh lists whenever the user switches tabs
        tabs.getSelectionModel().selectedItemProperty().addListener((obs, oldTab, newTab) -> refreshAll());

        refreshAll();
        stage.setTitle("Airport Management System");
        stage.setScene(new Scene(tabs, 1120, 760));
        stage.show();
    }

    // ==================== 5. MANAGER PORTAL UI ====================
    private BorderPane buildManagerTab() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(12));

        // -- 5A. Add Airline --
        airlineNameField = new TextField();
        airlineNameField.setPromptText("e.g. EgyptAir");
        Button addAirlineBtn = new Button("Add Airline");
        addAirlineBtn.setOnAction(e -> addAirline());

        GridPane airlineGrid = makeGrid();
        airlineGrid.add(new Label("Airline Name"), 0, 0);
        airlineGrid.add(airlineNameField, 1, 0);
        airlineGrid.add(addAirlineBtn, 1, 1);

        // -- 5B. Create Flight --
        mgrAirlineBox = new ComboBox<>();
        flightIdField = new TextField();
        originField = new TextField();
        destField = new TextField();
        priceField = new TextField();
        flightDateField = new TextField();
        depField = new TextField();
        arrField = new TextField();
        econSeatsField = new TextField();
        busSeatsField = new TextField();
        Button addFlightBtn = new Button("Create Flight & Generate Seats");
        addFlightBtn.setOnAction(e -> addFlight());

        GridPane flightGrid = makeGrid();
        flightGrid.add(new Label("Select Airline"), 0, 0);
        flightGrid.add(mgrAirlineBox, 1, 0);
        flightGrid.add(new Label("Flight ID"), 0, 1);
        flightGrid.add(flightIdField, 1, 1);
        flightGrid.add(new Label("Origin"), 0, 2);
        flightGrid.add(originField, 1, 2);
        flightGrid.add(new Label("Destination"), 0, 3);
        flightGrid.add(destField, 1, 3);
        flightGrid.add(new Label("Ticket Price ($)"), 0, 4);
        flightGrid.add(priceField, 1, 4);
        flightGrid.add(new Label("Flight Date"), 0, 5);
        flightGrid.add(flightDateField, 1, 5);
        flightGrid.add(new Label("Departure Time"), 0, 6);
        flightGrid.add(depField, 1, 6);
        flightGrid.add(new Label("Arrival Time"), 0, 7);
        flightGrid.add(arrField, 1, 7);
        flightGrid.add(new Label("Economy Seats"), 0, 8);
        flightGrid.add(econSeatsField, 1, 8);
        flightGrid.add(new Label("Business Seats"), 0, 9);
        flightGrid.add(busSeatsField, 1, 9);
        flightGrid.add(addFlightBtn, 1, 10);

        // -- 5C. Modify or Cancel Flights & Bookings --
        mgrFlightBox = new ComboBox<>();
        modDestField = new TextField();
        modPriceField = new TextField();
        Button modFlightBtn = new Button("Update Flight");
        modFlightBtn.setOnAction(e -> modifyFlight());
        Button dropFlightBtn = new Button("Drop Flight");
        dropFlightBtn.setOnAction(e -> dropFlight());

        mgrBookingBox = new ComboBox<>();
        mgrSeatBox = new ComboBox<>();
        modDateField = new TextField();
        Button modBookingBtn = new Button("Update Booking");
        modBookingBtn.setOnAction(e -> modifyBooking());
        Button cancelBookingBtn = new Button("Cancel Booking");
        cancelBookingBtn.setOnAction(e -> cancelBooking());

        GridPane manageGrid = makeGrid();
        manageGrid.add(new Label("Select Flight"), 0, 0);
        manageGrid.add(mgrFlightBox, 1, 0);
        manageGrid.add(new Label("New Destination"), 0, 1);
        manageGrid.add(modDestField, 1, 1);
        manageGrid.add(new Label("New Price"), 0, 2);
        manageGrid.add(modPriceField, 1, 2);
        manageGrid.add(new HBox(8, modFlightBtn, dropFlightBtn), 1, 3);
        manageGrid.add(new Label("Select Booking"), 0, 4);
        manageGrid.add(mgrBookingBox, 1, 4);
        manageGrid.add(new Label("Reassign Seat"), 0, 5);
        manageGrid.add(mgrSeatBox, 1, 5);
        manageGrid.add(new Label("New Date"), 0, 6);
        manageGrid.add(modDateField, 1, 6);
        manageGrid.add(new HBox(8, modBookingBtn, cancelBookingBtn), 1, 7);

        VBox leftBox = new VBox(12,
                makeBox("1. Airlines Setup", airlineGrid),
                makeBox("2. Create Flight", flightGrid),
                makeBox("3. Modify or Cancel", manageGrid)
        );
        ScrollPane leftScroll = new ScrollPane(leftBox);
        leftScroll.setFitToWidth(true);
        leftScroll.setPrefWidth(470);
        root.setLeft(leftScroll);

        // -- 5D. Manager Overview Lists --
        mgrStatsLabel = new Label();
        mgrAirlinesList = new ListView<>();
        mgrFlightsList = new ListView<>();
        mgrBookingsList = new ListView<>();
        Button sortBtn = new Button("Sort Flights by Price");
        sortBtn.setOnAction(e -> sortFlightsByPrice());

        VBox rightBox = new VBox(8,
                mgrStatsLabel,
                new Label("Airlines (ID + Name + Number of Flights)"), mgrAirlinesList,
                new Label("Flights"), mgrFlightsList,
                new Label("Bookings"), mgrBookingsList,
                sortBtn
        );
        rightBox.setPadding(new Insets(0, 0, 0, 12));
        root.setCenter(makeBox("Airport Overview", rightBox));

        return root;
    }

    // ==================== 6. PASSENGER PORTAL UI ====================
    private BorderPane buildPassengerTab() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(12));

        // -- 6A. Passenger Registration --
        pNameField = new TextField();
        pEmailField = new TextField();
        pPassportField = new TextField();
        pPhoneField = new TextField();
        Button createPassBtn = new Button("Create Passenger Profile (Auto ID)");
        createPassBtn.setOnAction(e -> createPassenger());

        GridPane passGrid = makeGrid();
        passGrid.add(new Label("Full Name"), 0, 0);
        passGrid.add(pNameField, 1, 0);
        passGrid.add(new Label("Email Address"), 0, 1);
        passGrid.add(pEmailField, 1, 1);
        passGrid.add(new Label("Passport Number"), 0, 2);
        passGrid.add(pPassportField, 1, 2);
        passGrid.add(new Label("Phone Number"), 0, 3);
        passGrid.add(pPhoneField, 1, 3);
        passGrid.add(createPassBtn, 1, 4);

        // -- 6B. Seat Booking (Flight date is locked) --
        userPassengerBox = new ComboBox<>();
        userPassengerBox.setOnAction(e -> refreshPassengerLists());

        userFlightBox = new ComboBox<>();
        userFlightBox.setOnAction(e -> {
            syncFlightDate();
            refreshSeatBox();
            refreshPassengerLists();
        });

        userSeatBox = new ComboBox<>();
        bookDateField = new TextField();
        bookDateField.setEditable(false); // Locked to selected flight date

        Button bookBtn = new Button("Reserve Seat & Confirm Booking");
        bookBtn.setOnAction(e -> reserveAndBook());
        Button detailsBtn = new Button("Flight Details");
        detailsBtn.setOnAction(e -> showFlightDetails());
        Button sortBtn = new Button("Sort by Price");
        sortBtn.setOnAction(e -> sortFlightsByPrice());

        GridPane bookGrid = makeGrid();
        bookGrid.add(new Label("Select Passenger"), 0, 0);
        bookGrid.add(userPassengerBox, 1, 0);
        bookGrid.add(new Label("Select Flight"), 0, 1);
        bookGrid.add(userFlightBox, 1, 1);
        bookGrid.add(new Label("Choose Open Seat"), 0, 2);
        bookGrid.add(userSeatBox, 1, 2);
        bookGrid.add(new Label("Flight Date (Locked)"), 0, 3);
        bookGrid.add(bookDateField, 1, 3);
        bookGrid.add(new HBox(8, bookBtn, detailsBtn, sortBtn), 1, 4);

        VBox leftBox = new VBox(12,
                makeBox("Step 1: Passenger Registration", passGrid),
                makeBox("Step 2: Reserve Your Seat", bookGrid)
        );
        leftBox.setPrefWidth(470);
        root.setLeft(leftBox);

        // -- 6C. Passenger Lists --
        userProfileLabel = new Label("No passenger selected.");
        userFlightsList = new ListView<>();
        userSeatsList = new ListView<>();
        userBookingsList = new ListView<>();

        VBox rightBox = new VBox(8,
                userProfileLabel,
                new Label("Available Flights"), userFlightsList,
                new Label("Open Seats on Selected Flight"), userSeatsList,
                new Label("Your Reservations"), userBookingsList
        );
        rightBox.setPadding(new Insets(0, 0, 0, 12));
        root.setCenter(makeBox("Passenger Dashboard", rightBox));

        return root;
    }

    // ==================== 7. ACTIONS ====================
    private void addAirline() {
        try {
            String name = airlineNameField.getText().trim();
            Airline a = new Airline(airlines.size() + 1, name);
            airlines.add(a);
            airlineNames.put(a, name);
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
            if (aIdx < 0) {
                throw new IllegalStateException("Select an airline first.");
            }
            Airline airline = airlines.get(aIdx);

            int id = Integer.parseInt(flightIdField.getText().trim());
            String origin = originField.getText().trim();
            String dest = destField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            String date = flightDateField.getText().trim();
            String dep = depField.getText().trim();
            String arr = arrField.getText().trim();
            int econ = Integer.parseInt(econSeatsField.getText().trim());
            int bus = Integer.parseInt(busSeatsField.getText().trim());

            if (date.isEmpty() || dep.isEmpty() || arr.isEmpty()) {
                throw new IllegalArgumentException("Date, departure, and arrival are required.");
            }
            if (econ < 0 || bus < 0 || (econ + bus) == 0) {
                throw new IllegalArgumentException("Enter at least 1 seat.");
            }

            Flights f = new Flights(id, origin, price, dest, dep, arr);
            flights.add(f);
            flightDates.put(id, date);
            flightAirlines.put(id, airline);
            admin.addFlight(f);

            // Generate Business and Economy seats for this flight
            List<Seat> created = new ArrayList<>();
            for (int i = 1; i <= bus; i++) {
                created.add(new Business("F" + id + "-B" + i, true));
            }
            for (int i = 1; i <= econ; i++) {
                created.add(new Economy("F" + id + "-E" + i, true));
            }
            flightSeats.put(id, created);
            seats.addAll(created);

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
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void modifyFlight() {
        try {
            int idx = mgrFlightBox.getSelectionModel().getSelectedIndex();
            if (idx < 0) {
                throw new IllegalStateException("Select a flight first.");
            }
            String dest = modDestField.getText().trim();
            double price = Double.parseDouble(modPriceField.getText().trim());
            admin.modifyFlight(flights.get(idx), dest, price, true);
            modDestField.clear();
            modPriceField.clear();
            refreshAll();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void dropFlight() {
        try {
            int idx = mgrFlightBox.getSelectionModel().getSelectedIndex();
            if (idx < 0) {
                throw new IllegalStateException("Select a flight first.");
            }
            Flights f = flights.remove(idx);
            int id = f.getflightID();
            flightDates.remove(id);
            flightAirlines.remove(id);
            List<Seat> removed = flightSeats.remove(id);
            if (removed != null) {
                seats.removeAll(removed);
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
            if (bIdx < 0 || sIdx < 0) {
                throw new IllegalStateException("Select a booking and a seat.");
            }
            Booking b = bookings.get(bIdx);
            String date = modDateField.getText().trim();
            if (date.isEmpty()) {
                date = b.getBookingDate();
            }
            admin.modifyBooking(b, date, seats.get(sIdx));
            modDateField.clear();
            refreshAll();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void cancelBooking() {
        try {
            int bIdx = mgrBookingBox.getSelectionModel().getSelectedIndex();
            if (bIdx < 0) {
                throw new IllegalStateException("Select a booking first.");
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
            if (pIdx < 0 || fIdx < 0) {
                throw new IllegalStateException("Select a passenger and a flight first.");
            }

            Flights f = flights.get(fIdx);
            List<Seat> open = getOpenSeats(f.getflightID());
            int sIdx = userSeatBox.getSelectionModel().getSelectedIndex();
            if (open.isEmpty() || sIdx < 0) {
                throw new IllegalStateException("No open seat selected.");
            }

            // Booking checks availability and marks the seat as unavailable
            Booking b = new Booking(flightDates.getOrDefault(f.getflightID(), ""), open.get(sIdx));
            passengers.get(pIdx).CreateBooking(b);
            admin.addBooking(b, passengers.get(pIdx));
            bookings.add(b);
            refreshAll();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void sortFlightsByPrice() {
        try {
            admin.sortFlights();
            flights.clear();
            flights.addAll(admin.getFlights());
            refreshAll();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    // ==================== 8. HELPERS ====================
    private void showFlightDetails() {
        int idx = userFlightBox.getSelectionModel().getSelectedIndex();
        if (idx < 0) {
            return;
        }
        Flights f = flights.get(idx);
        int id = f.getflightID();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Flight Details");
        alert.setHeaderText(null);
        alert.setContentText("Flight #" + id + " (" + getAirlineLabel(id) + ")"
                + "\nDestination: " + f.getDestination()
                + "\nDate: " + flightDates.getOrDefault(id, "-"));
        alert.showAndWait();
    }

    private void syncFlightDate() {
        int idx = userFlightBox.getSelectionModel().getSelectedIndex();
        if (idx >= 0) {
            bookDateField.setText(flightDates.getOrDefault(flights.get(idx).getflightID(), ""));
        } else {
            bookDateField.clear();
        }
    }

    private List<Seat> getOpenSeats(int flightId) {
        List<Seat> open = new ArrayList<>();
        for (Seat s : flightSeats.getOrDefault(flightId, List.of())) {
            if (s.getisAvailable()) {
                open.add(s);
            }
        }
        return open;
    }

    private int countSeats(int flightId, Class<? extends Seat> type) {
        int count = 0;
        for (Seat s : flightSeats.getOrDefault(flightId, List.of())) {
            if (type.isInstance(s)) {
                count++;
            }
        }
        return count;
    }

    private int countFlights(Airline target) {
        int count = 0;
        for (Airline a : flightAirlines.values()) {
            if (a == target) {
                count++;
            }
        }
        return count;
    }

    private String getAirlineLabel(int flightId) {
        Airline a = flightAirlines.get(flightId);
        if (a == null) {
            return "Unassigned";
        }
        int id = airlines.indexOf(a) + 1;
        String name = airlineNames.getOrDefault(a, "Airline #" + id);
        return "ID: " + id + " | " + name;
    }

    // ==================== 9. REFRESH LISTS & DROPDOWNS ====================
    private void refreshAll() {
        int selAir = mgrAirlineBox.getSelectionModel().getSelectedIndex();
        int selFlt = mgrFlightBox.getSelectionModel().getSelectedIndex();
        int selBkg = mgrBookingBox.getSelectionModel().getSelectedIndex();
        int selSeat = mgrSeatBox.getSelectionModel().getSelectedIndex();
        int selPass = userPassengerBox.getSelectionModel().getSelectedIndex();
        int selUFlt = userFlightBox.getSelectionModel().getSelectedIndex();

        mgrAirlineBox.getItems().clear();
        for (int i = 0; i < airlines.size(); i++) {
            Airline a = airlines.get(i);
            String name = airlineNames.getOrDefault(a, "Airline #" + (i + 1));
            mgrAirlineBox.getItems().add("ID: " + (i + 1) + " | " + name + " (" + countFlights(a) + " flights)");
        }
        keepIndex(mgrAirlineBox, selAir);

        mgrFlightBox.getItems().clear();
        userFlightBox.getItems().clear();
        for (Flights f : flights) {
            int id = f.getflightID();
            String line = "#" + id + " (" + getAirlineLabel(id) + ") -> " + f.getDestination()
                    + " | Date: " + flightDates.getOrDefault(id, "-")
                    + " | Econ: " + countSeats(id, Economy.class)
                    + ", Bus: " + countSeats(id, Business.class);
            mgrFlightBox.getItems().add(line);
            userFlightBox.getItems().add(line);
        }
        keepIndex(mgrFlightBox, selFlt);
        keepIndex(userFlightBox, selUFlt);

        mgrBookingBox.getItems().clear();
        for (int i = 0; i < bookings.size(); i++) {
            Booking b = bookings.get(i);
            mgrBookingBox.getItems().add("Booking #" + (i + 1) + " | Date: " + b.getBookingDate() + " | Active: " + b.isStatus());
        }
        keepIndex(mgrBookingBox, selBkg);

        mgrSeatBox.getItems().clear();
        for (Seat s : seats) {
            mgrSeatBox.getItems().add(s.seatNumber + " (" + (s.getisAvailable() ? "Free" : "Reserved") + ")");
        }
        keepIndex(mgrSeatBox, selSeat);

        userPassengerBox.getItems().clear();
        for (Passengers p : passengers) {
            userPassengerBox.getItems().add(p.getName() + " [ID: " + p.getUserID() + "]");
        }
        keepIndex(userPassengerBox, selPass);

        syncFlightDate();
        refreshSeatBox();
        refreshManagerLists();
        refreshPassengerLists();
    }

    private void refreshSeatBox() {
        int sel = userSeatBox.getSelectionModel().getSelectedIndex();
        userSeatBox.getItems().clear();
        int idx = userFlightBox.getSelectionModel().getSelectedIndex();
        if (idx >= 0) {
            for (Seat s : getOpenSeats(flights.get(idx).getflightID())) {
                userSeatBox.getItems().add(s.seatNumber + " - " + s.getClass().getSimpleName());
            }
        }
        keepIndex(userSeatBox, sel);
    }

    private void refreshManagerLists() {
        mgrStatsLabel.setText("Airlines: " + airlines.size()
                + " | Flights: " + flights.size()
                + " | Passengers: " + passengers.size()
                + " | Bookings: " + bookings.size());

        mgrAirlinesList.getItems().clear();
        for (int i = 0; i < airlines.size(); i++) {
            Airline a = airlines.get(i);
            String name = airlineNames.getOrDefault(a, "Airline #" + (i + 1));
            mgrAirlinesList.getItems().add("ID: " + (i + 1) + " | " + name + " | Flights: " + countFlights(a));
        }

        mgrFlightsList.getItems().clear();
        for (Flights f : flights) {
            int id = f.getflightID();
            mgrFlightsList.getItems().add("Flight #" + id
                    + " | $" + f.getPrice()
                    + " | " + getAirlineLabel(id)
                    + " | To: " + f.getDestination()
                    + " | Date: " + flightDates.getOrDefault(id, "-")
                    + " | Econ: " + countSeats(id, Economy.class)
                    + " / Bus: " + countSeats(id, Business.class)
                    + " | Open: " + getOpenSeats(id).size());
        }

        mgrBookingsList.getItems().clear();
        for (int i = 0; i < bookings.size(); i++) {
            Booking b = bookings.get(i);
            mgrBookingsList.getItems().add(formatBooking(i, b));
        }
    }

    private void refreshPassengerLists() {
        int pIdx = userPassengerBox.getSelectionModel().getSelectedIndex();
        if (pIdx >= 0) {
            Passengers p = passengers.get(pIdx);
            userProfileLabel.setText("Active Passenger: " + p.getName() + " | ID: " + p.getUserID() + " | Passport: " + p.getPassportID());
        } else {
            userProfileLabel.setText("No passenger selected.");
        }

        userFlightsList.getItems().clear();
        for (Flights f : flights) {
            int id = f.getflightID();
            userFlightsList.getItems().add("Flight #" + id
                    + " | $" + f.getPrice()
                    + " | " + getAirlineLabel(id)
                    + " | To: " + f.getDestination()
                    + " | Date: " + flightDates.getOrDefault(id, "-")
                    + " | Econ: " + countSeats(id, Economy.class)
                    + " / Bus: " + countSeats(id, Business.class));
        }

        userSeatsList.getItems().clear();
        int fIdx = userFlightBox.getSelectionModel().getSelectedIndex();
        if (fIdx >= 0) {
            for (Seat s : getOpenSeats(flights.get(fIdx).getflightID())) {
                userSeatsList.getItems().add("Seat " + s.seatNumber + " | " + s.getClass().getSimpleName() + " (OPEN)");
            }
        }

        userBookingsList.getItems().clear();
        for (int i = 0; i < bookings.size(); i++) {
            userBookingsList.getItems().add(formatBooking(i, bookings.get(i)));
        }
    }

    private String formatBooking(int i, Booking b) {
        String seatNum = (b.getSeat() != null) ? b.getSeat().seatNumber : "-";
        return "Booking #" + (i + 1) + " | Date: " + b.getBookingDate() + " | Seat: " + seatNum + " | " + (b.isStatus() ? "ACTIVE" : "CANCELLED");
    }

    private void keepIndex(ComboBox<String> box, int index) {
        if (box.getItems().isEmpty()) {
            return;
        }
        if (index >= 0 && index < box.getItems().size()) {
            box.getSelectionModel().select(index);
        } else {
            box.getSelectionModel().selectFirst();
        }
    }

    // ==================== 10. SIMPLE LAYOUT & ERROR HELPERS ====================
    private VBox makeBox(String title, javafx.scene.Node content) {
        VBox box = new VBox(8, new Label(title), content);
        box.setPadding(new Insets(10));
        return box;
    }

    private GridPane makeGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        return grid;
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText((msg == null || msg.isBlank()) ? "Invalid input." : msg);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}