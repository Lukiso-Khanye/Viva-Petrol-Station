package application;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

public class FuelRequestController {

    @FXML private ComboBox<String> cboCars;
    @FXML private TextArea lblPriceInfo;
    @FXML private TextField txtLiters;
    @FXML private ComboBox<String> cboFuelType;
    @FXML private RadioButton rbPayNow;
    @FXML private RadioButton rbPayLater;
    @FXML private Label lblCalculation;
    @FXML private Label lblRemainingCapacity;
    @FXML private ImageView imgCarPhoto;
    @FXML private Button btnUploadPhoto;
    @FXML private Label lblCarImage;
    @FXML private AnchorPane root;

    private ToggleGroup paymentGroup;
    private String selectedCarModel;
    private int selectedCarCapacity;

    // Brand → Model → Fuel Tank Capacity
    private final Map<String, Map<String, Integer>> carData = new LinkedHashMap<>();

    private final Map<String, Double> fuelPrices = Map.of(
            "Petrol 95", 22.79,
            "Petrol 93", 21.99,
            "Diesel 0.05%", 20.49,
            "LPG", 12.34
    );

    @FXML
    public void initialize() {
        loadCarData();
        populateCarComboBox();
        setupFuelTypes();
        setupPaymentOptions();
        updatePriceLabel();
        setupEventHandlers();
        setupImageView();
    }

    private void loadCarData() {
        // Toyota
        carData.put("Toyota", new LinkedHashMap<>(Map.of(
                "Hilux 2.8 GD-6 Raider", 80,
                "Corolla Quest 1.8", 55,
                "Fortuner 2.8 GD-6", 80,
                "Rav4 2.0 GX", 60,
                "Land Cruiser 300 VX", 110
        )));

        // Volkswagen
        carData.put("Volkswagen", new LinkedHashMap<>(Map.of(
                "Polo Vivo 1.4 Trendline", 45,
                "Golf GTI 2.0 TSI", 50,
                "Tiguan 2.0 TDI", 60,
                "Amarok 3.0 V6 TDI", 80
        )));

        // Ford
        carData.put("Ford", new LinkedHashMap<>(Map.of(
                "Ranger 2.0 Bi-Turbo", 80,
                "Everest 2.0 Bi-Turbo", 80,
                "Fiesta 1.0 EcoBoost", 42,
                "EcoSport 1.5 Titanium", 52
        )));

        // Nissan
        carData.put("Nissan", new LinkedHashMap<>(Map.ofEntries(
                Map.entry("Navara 2.5 LE", 80),
                Map.entry("NP200 1.6", 50),
                Map.entry("X-Trail 2.5 Acenta", 60),
                Map.entry("Qashqai 1.2T", 55),
                Map.entry("Almera 1.5 Acenta", 41),
                Map.entry("Patrol 5.6 V8", 140),
                Map.entry("Micra 0.9T", 41),
                Map.entry("Magnite 1.0T Acenta", 40)
        )));

        // Hyundai
        carData.put("Hyundai", new LinkedHashMap<>(Map.ofEntries(
                Map.entry("i20 1.2 Motion", 45),
                Map.entry("i30 N Line", 50),
                Map.entry("Tucson 2.0 Premium", 62),
                Map.entry("Creta 1.5 Executive", 50),
                Map.entry("Santa Fe 2.2D Elite", 71),
                Map.entry("Venue 1.0T Fluid", 45),
                Map.entry("Kona 1.6T", 50)
        )));

        // BMW
        carData.put("BMW", new LinkedHashMap<>(Map.ofEntries(
                Map.entry("320i Sport", 59),
                Map.entry("X5 xDrive30d", 80),
                Map.entry("M3 Competition", 59),
                Map.entry("X3 xDrive20d", 65),
                Map.entry("118i", 52),
                Map.entry("740i M Sport", 78),
                Map.entry("Z4 M40i", 52)
        )));

        // Mercedes-Benz
        carData.put("Mercedes-Benz", new LinkedHashMap<>(Map.ofEntries(
                Map.entry("C200 Avantgarde", 66),
                Map.entry("E300 AMG Line", 66),
                Map.entry("GLC220d", 66),
                Map.entry("GLE400d", 85),
                Map.entry("A200 Progressive", 51),
                Map.entry("S500 L", 80)
        )));

        // Honda
        carData.put("Honda", new LinkedHashMap<>(Map.ofEntries(
                Map.entry("Civic 1.5T Sport", 47),
                Map.entry("CR-V 2.0 Elegance", 57),
                Map.entry("Ballade 1.5 Elegance", 40),
                Map.entry("Jazz 1.2 Comfort", 40),
                Map.entry("BR-V 1.5 Comfort", 42),
                Map.entry("HR-V 1.8 Elegance", 50)
        )));

        // Mazda
        carData.put("Mazda", new LinkedHashMap<>(Map.ofEntries(
                Map.entry("Mazda2 1.5 Active", 44),
                Map.entry("Mazda3 1.5 Active", 51),
                Map.entry("CX-5 2.0 Dynamic", 56),
                Map.entry("BT-50 3.2 FreeStyle", 80),
                Map.entry("CX-3 2.0 Individual", 48),
                Map.entry("CX-30 2.0 Active", 48)
        )));

        // Jeep
        carData.put("Jeep", new LinkedHashMap<>(Map.ofEntries(
                Map.entry("Wrangler Rubicon 3.6", 81),
                Map.entry("Grand Cherokee L 3.6", 87),
                Map.entry("Renegade 1.4T", 48),
                Map.entry("Compass 2.4 Limited", 60)
        )));

        // Kia
        carData.put("Kia", new LinkedHashMap<>(Map.ofEntries(
                Map.entry("Picanto 1.0 Street", 35),
                Map.entry("Rio 1.4 TEC", 45),
                Map.entry("Seltos 1.6 EX", 50),
                Map.entry("Sportage 2.0 Ignite", 62),
                Map.entry("Sorento 2.2 CRDi", 71)
        )));

        // Isuzu
        carData.put("Isuzu", new LinkedHashMap<>(Map.ofEntries(
                Map.entry("D-MAX 3.0TD LX", 80),
                Map.entry("MU-X 3.0TD", 80)
        )));

        // Mitsubishi
        carData.put("Mitsubishi", new LinkedHashMap<>(Map.ofEntries(
                Map.entry("Pajero Sport 2.4D", 68),
                Map.entry("ASX 2.0", 63),
                Map.entry("Triton 2.4D", 75),
                Map.entry("Outlander 2.4 GLS", 60)
        )));

        // Peugeot
        carData.put("Peugeot", new LinkedHashMap<>(Map.ofEntries(
                Map.entry("208 1.2T Allure", 44),
                Map.entry("3008 1.6T GT Line", 53),
                Map.entry("5008 1.6T GT Line", 56)
        )));

        // Renault
        carData.put("Renault", new LinkedHashMap<>(Map.ofEntries(
                Map.entry("Kwid 1.0 Climber", 28),
                Map.entry("Duster 1.5dCi", 50),
                Map.entry("Triber 1.0 Zen", 40)
        )));

        // Suzuki
        carData.put("Suzuki", new LinkedHashMap<>(Map.ofEntries(
                Map.entry("Swift 1.2 GA", 37),
                Map.entry("Vitara Brezza 1.5 GL", 48),
                Map.entry("Jimny 1.5 GLX", 40)
        )));
    }

    private void populateCarComboBox() {
        cboCars.getItems().clear(); // Clear existing items first
        for (String brand : carData.keySet()) {
            cboCars.getItems().add(brand + " (Brand)");
            for (String model : carData.get(brand).keySet()) {
                cboCars.getItems().add("   " + model);
            }
        }
    }

    private void setupFuelTypes() {
        cboFuelType.getItems().addAll("Petrol 95", "Petrol 93", "Diesel 0.05%", "LPG");
        cboFuelType.setValue("Petrol 95"); // Default selection
    }

    private void setupPaymentOptions() {
        paymentGroup = new ToggleGroup();
        rbPayNow.setToggleGroup(paymentGroup);
        rbPayLater.setToggleGroup(paymentGroup);
        rbPayNow.setSelected(true); // Default selection
    }

    private void setupEventHandlers() {
        cboCars.setOnAction(e -> showCarDetails());
        txtLiters.textProperty().addListener((obs, oldText, newText) -> calculateFuelCost());
        cboFuelType.setOnAction(e -> calculateFuelCost());
        rbPayNow.setOnAction(e -> calculateFuelCost());
        rbPayLater.setOnAction(e -> calculateFuelCost());
    }

    private void setupImageView() {
        imgCarPhoto.setFitWidth(200);
        imgCarPhoto.setFitHeight(150);
        imgCarPhoto.setPreserveRatio(true);
        imgCarPhoto.setVisible(false);
        lblCarImage.setText("No image uploaded");
    }

    @FXML
    private void addNewCar() {
        // Create custom dialog
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Add New Car");
        dialog.setHeaderText("Enter Car Details");
        
        // Set the button types
        ButtonType okButtonType = new ButtonType("Add Car", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(okButtonType, ButtonType.CANCEL);
        
        // Create form fields
        VBox content = new VBox(10);
        content.setAlignment(Pos.CENTER_LEFT);
        
        TextField brandField = new TextField();
        brandField.setPromptText("Enter car brand (e.g., Toyota)");
        brandField.setPrefWidth(300);
        
        TextField modelField = new TextField();
        modelField.setPromptText("Enter car model (e.g., Corolla 1.6 GLX)");
        modelField.setPrefWidth(300);
        
        TextField capacityField = new TextField();
        capacityField.setPromptText("Enter fuel tank capacity (liters)");
        capacityField.setPrefWidth(300);
        
        // Add validation for capacity field - only numbers
        capacityField.textProperty().addListener((obs, oldText, newText) -> {
            if (!newText.matches("\\d*")) {
                capacityField.setText(newText.replaceAll("[^\\d]", ""));
            }
        });
        
        content.getChildren().addAll(
            new Label("Car Brand:"), brandField,
            new Label("Car Model:"), modelField,
            new Label("Fuel Tank Capacity (L):"), capacityField
        );
        
        dialog.getDialogPane().setContent(content);
        
        // Enable/disable the OK button based on form validation
        Button okButton = (Button) dialog.getDialogPane().lookupButton(okButtonType);
        okButton.setDisable(true);
        
        // Validation listener
        Runnable validateForm = () -> {
            boolean isValid = !brandField.getText().trim().isEmpty() &&
                            !modelField.getText().trim().isEmpty() &&
                            !capacityField.getText().trim().isEmpty() &&
                            capacityField.getText().matches("\\d+") &&
                            Integer.parseInt(capacityField.getText()) > 0;
            okButton.setDisable(!isValid);
        };
        
        brandField.textProperty().addListener((obs, oldText, newText) -> validateForm.run());
        modelField.textProperty().addListener((obs, oldText, newText) -> validateForm.run());
        capacityField.textProperty().addListener((obs, oldText, newText) -> validateForm.run());
        
        // Show dialog and handle result
        dialog.showAndWait().ifPresent(result -> {
            if (result == okButtonType) {
                String brand = brandField.getText().trim();
                String model = modelField.getText().trim();
                int capacity = Integer.parseInt(capacityField.getText().trim());
                
                // Check if brand already exists, if not create new brand entry
                if (!carData.containsKey(brand)) {
                    carData.put(brand, new LinkedHashMap<>());
                }
                
                // Check if model already exists for this brand
                if (carData.get(brand).containsKey(model)) {
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Duplicate Car");
                    alert.setHeaderText("Car Already Exists");
                    alert.setContentText(String.format("The model '%s' already exists for brand '%s'.\n\nWould you like to update its capacity from %d L to %d L?", 
                                        model, brand, carData.get(brand).get(model), capacity));
                    
                    ButtonType updateButton = new ButtonType("Update", ButtonBar.ButtonData.YES);
                    ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.NO);
                    alert.getButtonTypes().setAll(updateButton, cancelButton);
                    
                    alert.showAndWait().ifPresent(response -> {
                        if (response == updateButton) {
                            // Update existing car
                            carData.get(brand).put(model, capacity);
                            populateCarComboBox(); // Refresh the combo box
                            
                            showAlert(Alert.AlertType.INFORMATION, "Car Updated", 
                                    String.format("✅ Successfully updated:\n\nBrand: %s\nModel: %s\nNew Capacity: %d L", 
                                                brand, model, capacity));
                        }
                    });
                } else {
                    // Add new car
                    carData.get(brand).put(model, capacity);
                    populateCarComboBox(); // Refresh the combo box
                    
                    // Show success message with detailed information
                    String successMessage = String.format(
                        "🎉 NEW CAR ADDED SUCCESSFULLY!\n\n" +
                        "📋 CAR DETAILS:\n" +
                        "━━━━━━━━━━━━━━━━━━━━━━━━\n" +
                        "Brand: %s\n" +
                        "Model: %s\n" +
                        "Fuel Tank Capacity: %d Litres\n" +
                        "━━━━━━━━━━━━━━━━━━━━━━━━\n\n" +
                        "✅ The car is now available in the selection list!\n" +
                        "🔍 You can find it under the %s brand section.",
                        brand, model, capacity, brand
                    );
                    
                    showAlert(Alert.AlertType.INFORMATION, "Car Added Successfully", successMessage);
                    
                    // Auto-select the newly added car
                    cboCars.setValue("   " + model);
                    showCarDetails();
                }
            }
        });
    }

    private void showCarDetails() {
        String selected = cboCars.getValue();
        if (selected == null || selected.endsWith("(Brand)")) {
            lblPriceInfo.appendText("\n⚠️ Please select a model, not just the brand.\n");
            return;
        }

        for (var brandEntry : carData.entrySet()) {
            String brand = brandEntry.getKey();
            Map<String, Integer> models = brandEntry.getValue();

            if (models.containsKey(selected.trim())) {
                selectedCarModel = selected.trim();
                selectedCarCapacity = models.get(selected.trim());
                
                lblPriceInfo.setText(
                        "🚗 SELECTED VEHICLE DETAILS\n" +
                        "═══════════════════════════════\n" +
                        "Brand: " + brand + "\n" +
                        "Model: " + selectedCarModel + "\n" +
                        "Fuel Tank Capacity: " + selectedCarCapacity + " Litres\n\n"
                );
                updatePriceLabel();
                calculateFuelCost();
                break;
            }
        }
    }

    @FXML
    private void calculateFuelCost() {
        if (selectedCarModel == null || txtLiters.getText().isEmpty() || cboFuelType.getValue() == null) {
            lblCalculation.setText("💡 Enter fuel amount to see calculations");
            lblRemainingCapacity.setText("");
            return;
        }

        try {
            double liters = Double.parseDouble(txtLiters.getText());
            if (liters <= 0) {
                lblCalculation.setText("❌ Please enter a valid amount");
                lblRemainingCapacity.setText("");
                return;
            }

            if (liters > selectedCarCapacity) {
                lblCalculation.setText("⚠️ Amount exceeds tank capacity!");
                lblRemainingCapacity.setText("Tank capacity: " + selectedCarCapacity + "L");
                return;
            }

            String fuelType = cboFuelType.getValue();
            double pricePerLiter = fuelPrices.get(fuelType);
            double baseCost = liters * pricePerLiter;
            
            boolean payNow = rbPayNow.isSelected();
            double finalCost = payNow ? baseCost : baseCost * 1.25; // 25% extra for pay later
            
            double remainingCapacity = selectedCarCapacity - liters;
            
            // Beautiful formatted output
            lblCalculation.setText(String.format(
                "💰 COST CALCULATION\n" +
                "═══════════════════════\n" +
                "Fuel Type: %s\n" +
                "Amount: %.2f Litres\n" +
                "Price/Litre: R %.2f\n" +
                "Base Cost: R %.2f\n" +
                "%s: R %.2f\n" +
                "═══════════════════════",
                fuelType, liters, pricePerLiter, baseCost,
                payNow ? "Total (Pay Now)" : "Total (Pay Later +25%)", finalCost
            ));
            
            lblRemainingCapacity.setText(String.format(
                "⛽ TANK INFO\n" +
                "════════════════\n" +
                "Remaining Capacity: %.2f Litres\n" +
                "To Fill Completely: %.2f Litres\n" +
                "Cost to Fill: R %.2f",
                remainingCapacity, remainingCapacity,
                remainingCapacity * pricePerLiter * (payNow ? 1 : 1.25)
            ));
            
        } catch (NumberFormatException e) {
            lblCalculation.setText("❌ Please enter a valid number");
            lblRemainingCapacity.setText("");
        }
    }

    @FXML
    private void uploadCarPhoto() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Car Photo");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif", "*.bmp")
        );
        
        Stage stage = (Stage) root.getScene().getWindow();
        File selectedFile = fileChooser.showOpenDialog(stage);
        
        if (selectedFile != null) {
            try {
                Image image = new Image(selectedFile.toURI().toString());
                imgCarPhoto.setImage(image);
                imgCarPhoto.setVisible(true);
                lblCarImage.setText("✅ Photo uploaded: " + selectedFile.getName());
                
                // Show success message
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Photo Uploaded");
                alert.setHeaderText("Success!");
                alert.setContentText("Car photo has been uploaded successfully!");
                alert.show();
                
            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Upload Error");
                alert.setHeaderText("Failed to upload image");
                alert.setContentText("Please select a valid image file.");
                alert.show();
            }
        }
    }

    @FXML
    private void updatePriceLabel() {
        StringBuilder sb = new StringBuilder();
        sb.append("⛽ CURRENT FUEL PRICES (R/L)\n")
          .append("Last updated: ")
          .append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")))
          .append("\n")
          .append("═══════════════════════════════\n");
        
        for (var entry : fuelPrices.entrySet()) {
            sb.append(String.format("🔸 %s: R %.2f%n", entry.getKey(), entry.getValue()));
        }
        
        sb.append("\n💡 Tip: Pay now to avoid 25% surcharge!\n");
        lblPriceInfo.appendText(sb.toString());
    }

    @FXML
    private void requestFuel() {
        String car = cboCars.getValue();
        if (car == null || car.endsWith("(Brand)")) {
            showAlert(Alert.AlertType.WARNING, "Selection Required", "Please select a car model from the list");
            return;
        }
        
        if (txtLiters.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Amount Required", "Please enter the amount of fuel needed");
            return;
        }
        
        // Create detailed request summary
        try {
            double liters = Double.parseDouble(txtLiters.getText());
            String fuelType = cboFuelType.getValue();
            String paymentOption = rbPayNow.isSelected() ? "Pay Now" : "Pay Later (+25%)";
            double cost = liters * fuelPrices.get(fuelType) * (rbPayNow.isSelected() ? 1 : 1.25);
            
            String message = String.format(
                "🎉 FUEL REQUEST SUBMITTED!\n\n" +
                "📋 REQUEST DETAILS:\n" +
                "━━━━━━━━━━━━━━━━━━━━━━━━\n" +
                "Vehicle: %s\n" +
                "Fuel Type: %s\n" +
                "Amount: %.2f Litres\n" +
                "Payment: %s\n" +
                "Total Cost: R %.2f\n" +
                "━━━━━━━━━━━━━━━━━━━━━━━━\n\n" +
                "✅ Your request has been processed!\n" +
                "🔔 You will receive a confirmation shortly.",
                car.trim(), fuelType, liters, paymentOption, cost
            );
            
            showAlert(Alert.AlertType.INFORMATION, "Request Submitted", message);
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Please enter a valid fuel amount");
        }
    }

    @FXML
    private void fillTank() {
        if (selectedCarModel == null) {
            showAlert(Alert.AlertType.WARNING, "No Car Selected", "Please select a car model first");
            return;
        }
        
        txtLiters.setText(String.valueOf(selectedCarCapacity));
        calculateFuelCost();
        
        showAlert(Alert.AlertType.INFORMATION, "Tank Fill", 
                 "Set to fill entire tank: " + selectedCarCapacity + " litres");
    }

    @FXML
    private void clearAll() {
        cboCars.setValue(null);
        txtLiters.clear();
        cboFuelType.setValue("Petrol 95");
        rbPayNow.setSelected(true);
        lblCalculation.setText("💡 Enter fuel amount to see calculations");
        lblRemainingCapacity.setText("");
        imgCarPhoto.setVisible(false);
        imgCarPhoto.setImage(null);
        lblCarImage.setText("No image uploaded");
        selectedCarModel = null;
        selectedCarCapacity = 0;
        
        lblPriceInfo.clear();
        updatePriceLabel();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.show();
    }

    @FXML
    private void goLogin() {
        SceneNavigator.switchScene(root, "Login.fxml", "Login");
    }
}