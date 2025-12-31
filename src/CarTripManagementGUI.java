import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class CarTripManagementGUI extends JFrame {
    
    private static final Color BLUE = new Color(41, 128, 185); 
    private static final Color DARK_BLUE = new Color(52, 73, 94);      
    private static final Color GREEN = new Color(39, 174, 96);        
    private static final Color ORANGE = new Color(230, 126, 34);       
    private static final Color RED = new Color(231, 76, 60);         
    private static final Color GRAY = new Color(236, 240, 241);   
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_COLOR = new Color(44, 62, 80);
    private static final Color BORDER_COLOR = new Color(189, 195, 199);
    
    //Car fields for creation and other cruds
    private JTextField carNameField;
    private JTextField regNumberField;
    private JTextField makeField;
    private JTextField modelField;
    private JTextField yearField;
    private JTextField speedField;
    
    //Trip fields in the gui
    private JTextField tripNameField;
    private JTextField destinationField;
    private JTextField startDateField;
    private JTextField distanceField;
    
    private JTextArea displayArea;
    private JLabel messageLabel;
    private JLabel titleLabel;
    private JLabel recordCountLabel;
    
    //Buttons to show CRUD ops
    private JButton saveCarButton;
    private JButton saveTripButton;
    private JButton searchCarButton;
    private JButton deleteCarButton;
    private JButton viewAllButton;
    private JButton clearButton;
    
    private CarDatabaseManager dbManager;
    
    public CarTripManagementGUI() {
        dbManager = new CarDatabaseManager();
        initializeGUI();
        updateRecordCount();
    }
    
    private void initializeGUI() {
        setTitle("Car & Trip Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBackground(GRAY);
        
        JPanel mainContainer = new JPanel(new BorderLayout(20, 20));
        mainContainer.setBackground(GRAY);
        mainContainer.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        mainContainer.add(createHeaderPanel(), BorderLayout.NORTH);
        mainContainer.add(createCenterPanel(), BorderLayout.CENTER);
        mainContainer.add(createFooterPanel(), BorderLayout.SOUTH);
        
        add(mainContainer);
        
        setupEventListeners();
        
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1100, 700));
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            SwingUtilities.updateComponentTreeUI(this);
        } catch (Exception e) {
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(GRAY);
        headerPanel.setBorder(new EmptyBorder(0, 0, 20, 0));
        
        titleLabel = new JLabel("Car & Trip Management System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(BLUE);
        
        recordCountLabel = new JLabel("Cars: 0 | Trips: 0", SwingConstants.RIGHT);
        recordCountLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        recordCountLabel.setForeground(DARK_BLUE);
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(recordCountLabel, BorderLayout.EAST);
        
        return headerPanel;
    }
    
    private JPanel createCenterPanel() {
        JPanel centerPanel = new JPanel(new BorderLayout(20, 20));
        centerPanel.setBackground(GRAY);
        
        JPanel leftPanel = new JPanel(new BorderLayout(0, 20));
        leftPanel.setBackground(GRAY);
        leftPanel.add(createCarInputPanel(), BorderLayout.NORTH);
        leftPanel.add(createTripInputPanel(), BorderLayout.CENTER);
        leftPanel.add(createButtonPanel(), BorderLayout.SOUTH);
        
        JPanel rightPanel = createDisplayPanel();
        
        centerPanel.add(leftPanel, BorderLayout.WEST);
        centerPanel.add(rightPanel, BorderLayout.CENTER);
        
        return centerPanel;
    }
    
    private JPanel createCarInputPanel() {
        JPanel cardPanel = createCard();
        cardPanel.setLayout(new BorderLayout());
        
        JLabel sectionTitle = new JLabel("Car Details");
        sectionTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        sectionTitle.setForeground(DARK_BLUE);
        sectionTitle.setBorder(new EmptyBorder(0, 0, 15, 0));
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        GridBagConstraints gbc = new GridBagConstraints();
        
        carNameField = createStyledTextField();
        regNumberField = createStyledTextField();
        makeField = createStyledTextField();
        modelField = createStyledTextField();
        yearField = createStyledTextField();
        speedField = createStyledTextField();
        
        gbc.insets = new Insets(5, 0, 5, 15);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        addFormRow(formPanel, gbc, "Car Name:", carNameField, 0);
        addFormRow(formPanel, gbc, "Registration Number:", regNumberField, 1);
        addFormRow(formPanel, gbc, "Make:", makeField, 2);
        addFormRow(formPanel, gbc, "Model:", modelField, 3);
        addFormRow(formPanel, gbc, "Year:", yearField, 4);
        addFormRow(formPanel, gbc, "Top Speed (km/h):", speedField, 5);
        
        cardPanel.add(sectionTitle, BorderLayout.NORTH);
        cardPanel.add(formPanel, BorderLayout.CENTER);
        
        return cardPanel;
    }
    
    private JPanel createTripInputPanel() {
        JPanel cardPanel = createCard();
        cardPanel.setLayout(new BorderLayout());
        
        JLabel sectionTitle = new JLabel("Trip Details");
        sectionTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        sectionTitle.setForeground(DARK_BLUE);
        sectionTitle.setBorder(new EmptyBorder(0, 0, 10, 0));
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        GridBagConstraints gbc = new GridBagConstraints();
        
        tripNameField = createStyledTextField();
        destinationField = createStyledTextField();
        startDateField = createStyledTextField();
        distanceField = createStyledTextField();
        
        gbc.insets = new Insets(5, 0, 5, 15);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        addFormRow(formPanel, gbc, "Trip Name:", tripNameField, 0);
        addFormRow(formPanel, gbc, "Destination:", destinationField, 1);
        addFormRow(formPanel, gbc, "Start Date:", startDateField, 2);
        addFormRow(formPanel, gbc, "Distance (km):", distanceField, 3);
        
        cardPanel.add(sectionTitle, BorderLayout.NORTH);
        cardPanel.add(formPanel, BorderLayout.CENTER);
        
        return cardPanel;
    }
    
    private void addFormRow(JPanel parent, GridBagConstraints gbc, String labelText, JTextField field, int row) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        label.setForeground(TEXT_COLOR);
        label.setPreferredSize(new Dimension(130, 25));
        
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        parent.add(label, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        parent.add(field, gbc);
    }
    
    private JTextField createStyledTextField() {
        JTextField field = new JTextField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(BORDER_COLOR, 1),
            new EmptyBorder(6, 10, 6, 10)
        ));
        field.setBackground(Color.WHITE);
        field.setForeground(TEXT_COLOR);
        
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(BLUE, 2),
                    new EmptyBorder(5, 9, 5, 9)
                ));
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(BORDER_COLOR, 1),
                    new EmptyBorder(6, 10, 6, 10)
                ));
            }
        });
        
        return field;
    }
    
    private JPanel createButtonPanel() {
        JPanel cardPanel = createCard();
        cardPanel.setLayout(new BorderLayout());
        
        JLabel sectionTitle = new JLabel("Operations");
        sectionTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        sectionTitle.setForeground(DARK_BLUE);
        sectionTitle.setBorder(new EmptyBorder(0, 0, 10, 0));
        
        JPanel buttonGrid = new JPanel(new GridLayout(3, 2, 10, 10));
        buttonGrid.setBackground(CARD_COLOR);
        
        saveCarButton = createStyledButton("Save Car", GREEN);
        saveTripButton = createStyledButton("Save Trip", BLUE);
        searchCarButton = createStyledButton("Search Car", ORANGE);
        deleteCarButton = createStyledButton("Delete Car", RED);
        viewAllButton = createStyledButton("View All Cars", new Color(142, 68, 173));
        clearButton = createStyledButton("Clear Fields", new Color(149, 165, 166));
        
        buttonGrid.add(saveCarButton);
        buttonGrid.add(saveTripButton);
        buttonGrid.add(searchCarButton);
        buttonGrid.add(deleteCarButton);
        buttonGrid.add(viewAllButton);
        buttonGrid.add(clearButton);
        
        cardPanel.add(sectionTitle, BorderLayout.NORTH);
        cardPanel.add(buttonGrid, BorderLayout.CENTER);
        
        return cardPanel;
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(140, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            Color originalColor = button.getBackground();
            
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(originalColor.darker());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(originalColor);
            }
        });
        
        return button;
    }
    
    private JPanel createDisplayPanel() {
        JPanel cardPanel = createCard();
        cardPanel.setLayout(new BorderLayout());
        cardPanel.setPreferredSize(new Dimension(500, 0));
        
        JLabel sectionTitle = new JLabel("Results");
        sectionTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        sectionTitle.setForeground(DARK_BLUE);
        sectionTitle.setBorder(new EmptyBorder(0, 0, 15, 0));
        
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        displayArea.setBackground(new Color(248, 249, 250));
        displayArea.setForeground(TEXT_COLOR);
        displayArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        displayArea.setLineWrap(true);
        displayArea.setWrapStyleWord(true);
        
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(new LineBorder(BORDER_COLOR, 1));
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        
        cardPanel.add(sectionTitle, BorderLayout.NORTH);
        cardPanel.add(scrollPane, BorderLayout.CENTER);
        
        return cardPanel;
    }
    
    private JPanel createFooterPanel() {
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(GRAY);
        footerPanel.setBorder(new EmptyBorder(15, 0, 0, 0));
        
        messageLabel = new JLabel("Ready", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        messageLabel.setForeground(DARK_BLUE);
        messageLabel.setOpaque(true);
        messageLabel.setBackground(CARD_COLOR);
        messageLabel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(BORDER_COLOR, 1),
            new EmptyBorder(10, 15, 10, 15)
        ));
        
        footerPanel.add(messageLabel, BorderLayout.CENTER);
        
        return footerPanel;
    }
    
    private JPanel createCard() {
        JPanel card = new JPanel();
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(BORDER_COLOR, 1),
            new EmptyBorder(20, 20, 20, 20)
        ));
        return card;
    }
    
    private void setupEventListeners() {
        saveCarButton.addActionListener(e -> saveCar());
        saveTripButton.addActionListener(e -> saveTrip());
        searchCarButton.addActionListener(e -> searchCar());
        deleteCarButton.addActionListener(e -> deleteCar());
        viewAllButton.addActionListener(e -> viewAllCarsAndTrips());
        clearButton.addActionListener(e -> clearFields());
    }
    
    private void saveCar() {
        try {
            if (!validateCarInput()) {
                return;
            }
            
            String carName = carNameField.getText().trim();
            String regNumber = regNumberField.getText().trim();
            String make = makeField.getText().trim();
            String model = modelField.getText().trim();
            int year = Integer.parseInt(yearField.getText().trim());
            double speed = Double.parseDouble(speedField.getText().trim());
            
            Car car = new Car(regNumber, carName, make, model, year, speed);
            boolean success = dbManager.saveCar(car);
            
            if (success) {
                showMessage("Car saved successfully!", GREEN);
                displayArea.setText("Car saved successfully:\n\n" + car.toString());
                updateRecordCount();
                clearCarFields();
            } else {
                showMessage("Failed to save car. Registration number exists in the database. Try Again", RED);
            }
            
        } catch (NumberFormatException ex) {
            showMessage("Please enter valid input for car's year and speed.", ORANGE);
        } catch (Exception e) {
            showMessage("Error: " + e.getMessage(), RED);
        }
    }
    
    private void saveTrip() {
        try {
            if (!validateTripInput()) {
                return;
            }
            
            String carName = carNameField.getText().trim();
            if (carName.isEmpty()) {
                showMessage("Please enter car name to get trips.", ORANGE);
                carNameField.requestFocus();
                return;
            }
            
            String tripName = tripNameField.getText().trim();
            String destination = destinationField.getText().trim();
            String startDate = startDateField.getText().trim();
            double distance = Double.parseDouble(distanceField.getText().trim());
            
            Trip trip = new Trip(tripName, destination, startDate, distance);
            boolean success = dbManager.saveTripByCarName(trip, carName);
            
            if (success) {
                showMessage("Trip saved successfully!", GREEN);
                displayArea.setText("Trip saved successfully for car: " + carName + "\n\n" + trip.toString());
                updateRecordCount();
                clearTripFields();
            } else {
                showMessage("Failed to save trip. Car '" + carName + "' not found.", RED);
            }
            
        } catch (NumberFormatException ex) {
            showMessage("Please enter a valid distance.", ORANGE);
        } catch (Exception e) {
            showMessage("Error: " + e.getMessage(), RED);
        }
    }
    
    private void searchCar() {
        try {
            String carName = carNameField.getText().trim();
            if (carName.isEmpty()) {
                showMessage("Please enter car name to search.", ORANGE);
                carNameField.requestFocus();
                return;
            }
            
            Car car = dbManager.findCarWithTrips(carName);
            if (car != null) {
                regNumberField.setText(car.getRegistrationNumber());
                makeField.setText(car.getMake());
                modelField.setText(car.getModel());
                yearField.setText(String.valueOf(car.getYear()));
                speedField.setText(String.valueOf(car.getTopSpeed()));
                
                StringBuilder sb = new StringBuilder();
                sb.append("Car Found:\n");
                sb.append("=".repeat(30)).append("\n\n");
                sb.append(car.toString()).append("\n");
                
                List<Trip> trips = car.getTrips();
                if (trips != null && !trips.isEmpty()) {
                    sb.append("Associated Trips:\n");
                    sb.append("-".repeat(25)).append("\n");
                    for (int i = 0; i < trips.size(); i++) {
                        sb.append(String.format("Trip #%d:\n", i + 1));
                        sb.append(trips.get(i).toString()).append("\n");
                    }
                } else {
                    sb.append("No trips found for this car.\n");
                }
                
                displayArea.setText(sb.toString());
                showMessage("Car and trips found successfully!", GREEN);
            } else {
                displayArea.setText("No car found with name: " + carName);
                showMessage("Car not found.", ORANGE);
            }
            
        } catch (Exception e) {
            showMessage("Error searching for car: " + e.getMessage(), RED);
        }
    }
    
    private void deleteCar() {
        try {
            String carName = carNameField.getText().trim();
            if (carName.isEmpty()) {
                showMessage("Please enter car name to delete.", ORANGE);
                carNameField.requestFocus();
                return;
            }
            
            // First check if car exists
            Car car = dbManager.findCarByName(carName);
            if (car == null) {
                showMessage("Car '" + carName + "' not found in the database.", RED);
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete car '" + carName + "' and its  trips?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );
            
            if (confirm == JOptionPane.YES_OPTION) {
                boolean success = dbManager.deleteCarByName(carName);
                if (success) {
                    showMessage("Car and its trips deleted successfully!", GREEN);
                    clearFields();
                    displayArea.setText("Car '" + carName + "' and all its trips have been deleted.");
                    updateRecordCount();
                } else {
                    showMessage("Failed to delete car.", RED);
                }
            }
            
        } catch (Exception e) {
            showMessage("Error deleting car: " + e.getMessage(), RED);
        }
    }
    
    private void viewAllCarsAndTrips() {
        try {
            List<Car> cars = dbManager.getAllCarsWithTrips();
            if (cars != null && !cars.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                sb.append("ALL CARS AND THEIR TRIPS\n");
                sb.append("=".repeat(50)).append("\n\n");
                
                int totalTrips = 0;
                for (int i = 0; i < cars.size(); i++) {
                    Car car = cars.get(i);
                    sb.append(String.format("CAR #%d: %s\n", i + 1, car.getCarName()));
                    sb.append("-".repeat(35)).append("\n");
                    sb.append(String.format("Registration: %s\n", car.getRegistrationNumber()));
                    sb.append(String.format("Make/Model: %s %s\n", car.getMake(), car.getModel()));
                    sb.append(String.format("Year: %d \nTop Speed: %.0f km/h\n\n", car.getYear(), car.getTopSpeed()));
                    
                    List<Trip> trips = car.getTrips();
                    if (trips != null && !trips.isEmpty()) {
                        sb.append(String.format("CAR TRIPS (%d):\n", trips.size()));
                        for (int j = 0; j < trips.size(); j++) {
                            Trip trip = trips.get(j);
                            sb.append(String.format("   Trip %d: %s\n", j + 1, trip.getTripName()));
                            sb.append(String.format("     -Destination: %s\n", trip.getDestination()));
                            sb.append(String.format("     -Date: %s \n", trip.getStartDate()));
                            sb.append(String.format("     -Distance: %.0f km\n", trip.getDistance()));

                            if (j < trips.size() - 1) {
                                sb.append("\n");
                            }
                        }
                        totalTrips += trips.size();
                    } else {
                        sb.append("CAR TRIPS: None\n");
                    }
                    
                    if (i < cars.size() - 1) {
                        sb.append("\n").append("═".repeat(50)).append("\n\n");
                    }
                }
                
                sb.append("\n").append("═".repeat(50)).append("\n");
                sb.append(String.format("SUMMARY OF DATABASE: %d Cars | %d Total Trips", cars.size(), totalTrips));
                
                displayArea.setText(sb.toString());
                showMessage("Showing all " + cars.size() + " cars with their trips.", GREEN);
            } else {
                displayArea.setText("DATABASE SUMMARY\n" +
                        "=".repeat(30) + "\n\n" +
                        "No cars found in the database.\n\n" +
                        " Use 'Save Car' to add some cars first,\n" +
                        "   then use 'Save Trip' to add trips for them.");
                showMessage("Database is empty.", ORANGE);
            }
            
        } catch (Exception e) {
            showMessage("Error retrieving cars and trips: " + e.getMessage(), RED);
        }
    }
    
    private void clearFields() {
        clearCarFields();
        clearTripFields();
        displayArea.setText("");
        showMessage("Fields cleared.", new Color(52, 152, 219));
    }
    
    private void clearCarFields() {
        carNameField.setText("");
        regNumberField.setText("");
        makeField.setText("");
        modelField.setText("");
        yearField.setText("");
        speedField.setText("");
    }
    
    private void clearTripFields() {
        tripNameField.setText("");
        destinationField.setText("");
        startDateField.setText("");
        distanceField.setText("");
    }
    
    private boolean validateCarInput() {
        if (carNameField.getText().trim().isEmpty()) {
            showMessage("Car name is required.", ORANGE);
            carNameField.requestFocus();
            return false;
        }
        if (regNumberField.getText().trim().isEmpty()) {
            showMessage("Registration number is required.", ORANGE);
            regNumberField.requestFocus();
            return false;
        }
        if (makeField.getText().trim().isEmpty()) {
            showMessage("Car make is required.", ORANGE);
            makeField.requestFocus();
            return false;
        }
        if (modelField.getText().trim().isEmpty()) {
            showMessage("Car model is required.", ORANGE);
            modelField.requestFocus();
            return false;
        }
        
        try {
            Integer.parseInt(yearField.getText().trim());
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid year.", ORANGE);
            yearField.requestFocus();
            return false;
        }
        
        try {
            Double.parseDouble(speedField.getText().trim());
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid speed.", ORANGE);
            speedField.requestFocus();
            return false;
        }
        
        return true;
    }
    
    private boolean validateTripInput() {
        if (tripNameField.getText().trim().isEmpty()) {
            showMessage("Trip name is required.", ORANGE);
            tripNameField.requestFocus();
            return false;
        }
        if (destinationField.getText().trim().isEmpty()) {
            showMessage("Destination is required.", ORANGE);
            destinationField.requestFocus();
            return false;
        }
        if (startDateField.getText().trim().isEmpty()) {
            showMessage("Start date is required.", ORANGE);
            startDateField.requestFocus();
            return false;
        }
        
        try {
            Double.parseDouble(distanceField.getText().trim());
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid distance.", ORANGE);
            distanceField.requestFocus();
            return false;
        }
        
        return true;
    }
    
    private void showMessage(String message, Color color) {
        messageLabel.setText(message);
        messageLabel.setForeground(color);
    }
    
    private void updateRecordCount() {
        try {
            long carCount = dbManager.getCarCount();
            long tripCount = dbManager.getTripCount();
            recordCountLabel.setText("Cars: " + carCount + " | Trips: " + tripCount);
        } catch (Exception e) {
            recordCountLabel.setText("Cars: 0 | Trips: 0");
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            new CarTripManagementGUI().setVisible(true);
        });
    }
}