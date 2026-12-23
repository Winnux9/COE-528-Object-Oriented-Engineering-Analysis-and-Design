package coe528project;

import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;

import javafx.stage.Stage;

import javafx.scene.control.Button;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class BookstoreApp extends Application {

    private final Owner owner = new Owner();
    private Customer currentCust;
    private static final Files file = new Files();
    public DataManager dataManager = new DataManager();
    
    Button loginBtn = new Button("Login");
    Button booksBtn = new Button("Books");
    Button customersBtn = new Button("Customers");
    Button logoutBtn1 = new Button("Logout");
    
    Button addButton = new Button("Add");
    Button deleteButton = new Button("Delete");
    Button backButton1 = new Button("Back");
    
    Button backButton2 = new Button("Back");
    
    Button buyBtn = new Button("Buy");
    Button redeemBtn = new Button("Redeem points and Buy");
    Button logoutBtn2 = new Button("Logout");
    
    Button logoutBtn3 = new Button("Logout");
    
    TextField userTextField = new TextField();
    PasswordField userPwordField = new PasswordField();
    private TextField nameField;
    private TextField priceField;
    
    HBox hbBtn = new HBox(10);
    private TableView<Book> table;
    
    //private final Stage stage;
    private final ObservableList<Customer> observableCustomers;
    private final ObservableList<Book> observableBooks;

    public BookstoreApp() {
        this.observableCustomers = FXCollections.observableArrayList(Files.customers);
        this.observableBooks = FXCollections.observableArrayList(Files.books);
    }
    
    //private DataManager dataManager = new DataManager();
    //private DataManager dataManager;

    @Override // Override the start method in the Application class
  public void start(Stage primaryStage) {

    // Create a scene and place it in the stage
    primaryStage.setTitle("BookStore App"); // Set the stage title
    primaryStage.setScene(new Scene(loginScreen(false), 500, 250)); // Place the scene in the stage
    primaryStage.show(); // Display the stage
    
    //FlowPane pane = new FlowPane();
    //grid.setGridLinesVisible(true);
    
    loginBtn.setOnAction(event -> {
            String enteredUsername = userTextField.getText();
            String enteredPassword = userPwordField.getText();
     
                if (enteredUsername.equals(owner.getUsername()) && enteredPassword.equals(owner.getPassword())) {
                    primaryStage.setScene(new Scene(ownerStartScreen(), 500, 250));
                } else {
                    for (Customer tempCust : observableCustomers) {
                    if (enteredUsername.equals(tempCust.getUsername()) && enteredPassword.equals(tempCust.getPassword())) {
                    currentCust = tempCust;
                    primaryStage.setScene(new Scene(customerStartScreen(currentCust), 500, 250));
                    //primaryStage.setScene(new Scene(ownerStartScreen(), 500, 250));
                    } else {
                    primaryStage.setScene(new Scene(loginScreen(true), 500, 250));
                    }
                    }
                }
            
    });
    
    
    booksBtn.setOnAction(event -> {
                    primaryStage.setScene(new Scene(ownerBooksScreen(), 500, 250));
    });
    
    addButton.setOnAction(event -> { 
                    addButtonClicked();
    });
        
    deleteButton.setOnAction(event -> { 
                    deleteButtonClicked();
    });

    backButton1.setOnAction(event -> {
                    primaryStage.setScene(new Scene(ownerStartScreen(), 500, 250));
    });
    
    
    
    customersBtn.setOnAction(event -> {
                    primaryStage.setScene(new Scene(ownerCustomersScreen(), 500, 500));
    });
    
    backButton2.setOnAction(event -> {
                    primaryStage.setScene(new Scene(ownerStartScreen(), 500, 250));
    });
    
    logoutBtn2.setOnAction(event -> {
                    userTextField.clear();
                    userPwordField.clear();
                    primaryStage.setScene(new Scene(loginScreen(false), 500, 250));
                    //userTextField.clear();
                    //userPwordField.clear();
    });
    
    buyBtn.setOnAction(event -> { 
                    primaryStage.setScene(new Scene(customerCostScreen(currentCust, false), 500, 250));
    });
    redeemBtn.setOnAction(event -> { 
                    primaryStage.setScene(new Scene(customerCostScreen(currentCust, true), 500, 250));
    });
    
    logoutBtn3.setOnAction(event -> {
                    userTextField.clear();
                    userPwordField.clear();
                    primaryStage.setScene(new Scene(loginScreen(false), 500, 250));
                    //userTextField.clear();
                    //userPwordField.clear();
    });
    
    
    logoutBtn1.setOnAction(event -> {
                    userTextField.clear();
                    userPwordField.clear();
                    primaryStage.setScene(new Scene(loginScreen(false), 500, 250));
                    //userTextField.clear();
                    //userPwordField.clear();
    });
    
    
    
  }
  
    public GridPane loginScreen(boolean status){
    GridPane grid = new GridPane();
    HBox btn = new HBox(10);
    grid.setAlignment(Pos.BASELINE_CENTER);
    grid.setPadding(new Insets(50, 25, 15, 25));
    grid.setHgap(5);
    grid.setVgap(10);

    Label title = new Label("Welcome to the BookStore App");
    grid.add(title, 0, 0);
    
    Label userName = new Label("Username:");
    grid.add(userName, 0, 1);

    grid.add(userTextField, 2, 1);

    Label pw = new Label("Password:");
    grid.add(pw, 0, 2);

    grid.add(userPwordField, 2, 2);
    
    
    btn.setAlignment(Pos.BOTTOM_LEFT);
    btn.getChildren().add(loginBtn);
    grid.add(btn, 2, 4);

    if(status == true){
    Label resultLabel = new Label();
    resultLabel.setText("Login failed.");
    grid.add(resultLabel, 2, 5);
    }
        
    return grid;
    }
  
    public VBox ownerStartScreen(){
    VBox osc = new VBox();
    //GridPane grid = new GridPane();
    osc.setAlignment(Pos.TOP_CENTER);
    osc.setPadding(new Insets(50, 25, 15, 25));
    osc.setSpacing(10);
    
    osc.getChildren().addAll(booksBtn, customersBtn, logoutBtn1);
    booksBtn.setPrefSize(150,100);
    customersBtn.setPrefSize(150,100);
    logoutBtn1.setPrefSize(150,100);
    
    return osc;
    }
    
    public VBox ownerBooksScreen(){
        VBox osc = new VBox();
        osc.setAlignment(Pos.TOP_CENTER);
        osc.setPadding(new Insets(50, 25, 15, 25));
        osc.setSpacing(10);
        
        // Table setup
        TableColumn<Book, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        
        TableColumn<Book, Double> priceColumn = new TableColumn<>("Price");
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        
        
        table = new TableView<>();
        table.getColumns().addAll(nameColumn, priceColumn);
        table.setItems(getBookData());

        // Input fields
        nameField = new TextField();
        nameField.setPromptText("Name");
        priceField = new TextField();
        priceField.setPromptText("Price");

        // Buttons
        //Button addButton = new Button("Add");
        //addButton.setOnAction(e -> addButtonClicked());
        
        //Button deleteButton = new Button("Delete");
        //deleteButton.setOnAction(e -> deleteButtonClicked());
        
        //Button backButton = new Button("Back");
        //backButton.setOnAction(e -> ownerStartScreen());

        // Layouts
        HBox inputLayout = new HBox(10, nameField, priceField, addButton);
        inputLayout.setPadding(new Insets(10));
        inputLayout.setAlignment(Pos.CENTER_LEFT);
        
        HBox buttonLayout = new HBox(10, deleteButton, backButton1);
        buttonLayout.setPadding(new Insets(10));
        buttonLayout.setAlignment(Pos.CENTER_LEFT);
        
        VBox mainLayout = new VBox(10, table, inputLayout, buttonLayout);
        mainLayout.setPadding(new Insets(10));
        
    return mainLayout;
    }
    
    private ObservableList<Book> getBookData() {
        return FXCollections.observableArrayList(dataManager.getBooks());
    }
    
    private void addButtonClicked() {
    // Get name and price values from text fields
    String name = nameField.getText();
    String priceStr = priceField.getText();
    if (name.isEmpty() || priceStr.isEmpty()) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Error: Adding Book");
        alert.setHeaderText("Field(s) are empty");
        alert.showAndWait();
        return;
    }

    // Add duplicate check (minimal change)
    for (Book book : dataManager.getBooks()) {
        if (book.getName().equalsIgnoreCase(name)) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Error: Duplicate Book");
            alert.setHeaderText("Book '" + name + "' already exists");
            alert.showAndWait();
            return;
        }
    }

    double price = Double.parseDouble(priceStr);
    Book newBook = new Book(name, price);
    dataManager.addBooks(newBook);
    nameField.clear();
    priceField.clear();
    table.setItems(getBookData());
    }
    
    private void deleteButtonClicked() {
        //ObservableList<Book> selectedBooks = table.getItems().filtered(Book::isSelected);
        ObservableList<Book> selectedBooks = table.getSelectionModel().getSelectedItems();
        if (selectedBooks.isEmpty()) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Error: Deleting Books");
            alert.setHeaderText("Select book to delete");
            alert.showAndWait();
            return;
        }
        // Update books file with new book data
    
            dataManager.removeBooks(selectedBooks);
            getBookData().removeAll(selectedBooks);
            table.setItems(getBookData());
    }

    public BorderPane ownerCustomersScreen(){
    BorderPane root = new BorderPane();

        //  TableView of Customers ---
        TableView<Customer> table = new TableView<>(observableCustomers);
        TableColumn<Customer, String> userCol = new TableColumn<>("Username");
        userCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getUsername()));
        TableColumn<Customer, String> passCol = new TableColumn<>("Password");
        passCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPassword()));
        TableColumn<Customer, String> pointsCol = new TableColumn<>("Points");
        pointsCol.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().getPoints())));
        table.getColumns().addAll(userCol, passCol, pointsCol);
        root.setTop(table);

        table.setItems(getCustomerData());
        
        // adding customer
        TextField userField = new TextField();
        userField.setPromptText("Username");
        TextField passField = new TextField();
        passField.setPromptText("Password");
        Button addBtn = new Button("Add");
        addBtn.setOnAction(e -> {
            String u = userField.getText().trim();
            String p = passField.getText().trim();
            if (!u.isEmpty() && !p.isEmpty()) {
                // default with zero points
                Customer newCustomer = new Customer(u, p, 0);
                Files.customers.add(newCustomer);
                observableCustomers.add(newCustomer);
                userField.clear();
                passField.clear();
            }
            
            for (Customer customer : dataManager.getCustomers()) {
            if (customer.getUsername().equalsIgnoreCase(u)) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error: Duplicate Customer");
            alert.setHeaderText("Customer '" + u + "' already exists");
            alert.showAndWait();
            return;
            }
            }

                Customer newCust = new Customer(u, p, 0);
                dataManager.addCustomers(newCust);
                userField.clear();
                passField.clear();
                table.setItems(getCustomerData());
            
            
        });
        HBox addBox = new HBox(10, userField, passField, addBtn);
        addBox.setPadding(new Insets(10));
        root.setCenter(addBox);

        //  Delete and Back Buttons 
        Button deleteBtn = new Button("Delete");
        deleteBtn.setOnAction(e -> {
            
        ObservableList<Customer> selectedCust = table.getSelectionModel().getSelectedItems();
        if (selectedCust.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error: Deleting Customer");
            alert.setHeaderText("Select Customer to delete");
            alert.showAndWait();
            return;
        }
            dataManager.removeCustomers(selectedCust);
            getBookData().removeAll(selectedCust);
            table.setItems(getCustomerData());
        });
        
        //Button backBtn = new Button("Back");
        //backBtn.setOnAction(e -> new OwnerScreen(stage).show());
        
        HBox bottomBox = new HBox(10, deleteBtn, backButton2);
        bottomBox.setPadding(new Insets(10));
        root.setBottom(bottomBox);
        
    return root;
    }
    
    private ObservableList<Customer> getCustomerData() {
        return FXCollections.observableArrayList(dataManager.getCustomers());
    }
    
    public BorderPane customerStartScreen(Customer c){
      BorderPane root = new BorderPane();

        // TOP: Welcome message
        Label welcome = new Label("Welcome " + c.getUsername() +
                ". You have " + c.getPoints() +
                " points. Your status is " + c.getStatus());
        VBox topBox = new VBox(welcome);
        topBox.setPadding(new Insets(10));
        root.setTop(topBox);

        // MIDDLE: TableView of Books with checkboxes
        TableView<Book> table = new TableView<>(observableBooks);
        table.setEditable(true);  // Enable editing for checkboxes

        TableColumn<Book, String> nameCol = new TableColumn<>("Book Name");
        nameCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getName()));

        TableColumn<Book, String> priceCol = new TableColumn<>("Book Price");
        priceCol.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().getPrice())));

        TableColumn<Book, Boolean> selectCol = new TableColumn<>("Select");
        selectCol.setCellValueFactory(data -> data.getValue().selectedProperty());
        selectCol.setCellFactory(CheckBoxTableCell.forTableColumn(selectCol));

        table.getColumns().addAll(nameCol, priceCol, selectCol);
        table.setItems(getBookData());
        
        VBox centerBox = new VBox(10, table);
        centerBox.setPadding(new Insets(10));
        root.setCenter(centerBox);

        // BOTTOM: [Buy], [Redeem points and Buy], [Logout]
        //Button buyBtn = new Button("Buy");
        //Button redeemBtn = new Button("Redeem points and Buy");
        //Button logoutBtn = new Button("Logout");

        //buyBtn.setOnAction(e -> handlePurchase(false));
        //redeemBtn.setOnAction(e -> handlePurchase(true));
        
        //logoutBtn.setOnAction(e -> new LoginScreen(stage).show());

        HBox bottomBox = new HBox(10, buyBtn, redeemBtn, logoutBtn2);
        bottomBox.setPadding(new Insets(10));
        root.setBottom(bottomBox);

    return root;
    }
    
    public BorderPane customerCostScreen(Customer c, boolean redeem){
    BorderPane mainLayout = new BorderPane();
        mainLayout.setPadding(new Insets(10));
        double finalCost = 0;
  
        ArrayList<Book> selectedBooks = new ArrayList<Book>();
        double totalCost = 0;
        // Gather selected books
        for (Book b : dataManager.getBooks()) {
            if (b.isSelected()) {
                selectedBooks.add(b);
                totalCost += b.getPrice();
            }
        }
        
        //if (selectedBooks.isEmpty()) return null; // Nothing selected

        if (redeem == true) {
            finalCost = c.redeemPoints(totalCost);
        } else if (redeem == false){
            finalCost = totalCost;
            c.addPoints(totalCost);
        }

        /*String msg = "Total Cost: " + finalCost +
                "\nPoints: " + cust.getPoints() +
                ", Status: " + cust.getStatus();
        Alert alert = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        alert.setHeaderText("Purchase Summary");
        alert.showAndWait();*/

        // Clear checkboxes for selected books
        for (Book b : selectedBooks) {
            b.setSelected(false);
        }
        
        // Create the top section with the Total Cost label
        Label totalCostLabel = new Label("Total Cost: $" + finalCost);
        totalCostLabel.setStyle("-fx-font-size: 24;");
        mainLayout.setTop(totalCostLabel);
        BorderPane.setAlignment(totalCostLabel, Pos.CENTER);

        // Create the middle section with the Points and Status labels
        Label pointsLabel = new Label("Points: " + c.getPoints());
        Label statusLabel = new Label("Status: " + c.getStatus());
        HBox pointsStatusBox = new HBox(20, pointsLabel, statusLabel);
        pointsStatusBox.setAlignment(Pos.CENTER);
        mainLayout.setCenter(pointsStatusBox);

        VBox logoutBox = new VBox(logoutBtn3);
        logoutBox.setAlignment(Pos.CENTER);
        mainLayout.setBottom(logoutBox);
    
    return mainLayout;
    }
    
    
    
    
  /**
   * The main method is only needed for the IDE with limited
   * JavaFX support. Not needed for running from the command line.
     * @param args
   */
  public static void main(String[] args) {
    launch(args);
  }
}
