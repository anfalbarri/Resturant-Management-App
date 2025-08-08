package restaurantmanagementapp;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class RestaurantManagementApp extends Application {

    private static ArrayList<Person> people = new ArrayList<>();
    private static ArrayList<Menu> menus = new ArrayList<>();
    private static ArrayList<Order> orders = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) {
        showFirstGUI(primaryStage);
    }

    private void showFirstGUI(Stage primaryStage) {

        // Create a grid pane for the login form
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        // Add a title
        Label sceneTitle = new Label("Welcome");
        sceneTitle.setStyle("-fx-font-size: 20px;");
        grid.add(sceneTitle, 0, 0, 2, 1);

        // Add username and password labels and fields
        Label userLabel = new Label("Username:");
        grid.add(userLabel, 0, 1);
        TextField userTextField = new TextField();
        grid.add(userTextField, 1, 1);

        Label passLabel = new Label("Password:");
        grid.add(passLabel, 0, 2);
        TextField passTextField = new TextField();
        grid.add(passTextField, 1, 2);

        // Add a login button and message label
        Button loginButton = new Button("Login");
        HBox hbBtn = new HBox(10);
        hbBtn.setAlignment(Pos.BOTTOM_RIGHT);
        hbBtn.getChildren().add(loginButton);
        grid.add(hbBtn, 1, 4);
        Label loginMessage = new Label();
        grid.add(loginMessage, 1, 6);

        // Handle login button click
        loginButton.setOnAction(e -> {
            String username = userTextField.getText();
            String password = passTextField.getText();

            //assume the correct credentials are "admin"
            if (username.equals("admin") && password.equals("admin")) {
                Stage st = new Stage();
                showSecondGUI(st);

                primaryStage.close();
            } else {
                loginMessage.setText("Incorrect username or password!");
                loginMessage.setStyle("-fx-text-fill: red;");
            }
        });

        // Set the scene with the grid pane
        Scene scene = new Scene(grid, 500, 275);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Restaurant Management - Login");
        primaryStage.show();
    }

    private void showSecondGUI(Stage primaryStage) {

        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(10));
        vbox.setAlignment(Pos.CENTER);

        Label menuTitle = new Label("Restaurant Menu");
        menuTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        vbox.getChildren().add(menuTitle);

        /*ComboBox<String> menuList=new ComboBox<>();
         Menu menu = createSampleMenu();*/
        ListView<String> menuList = new ListView<>();
        Menu menu = createSampleMenu();

        for (MenuItem item : menu.getItems()) {
            menuList.getItems().add(item.toString());
        }

        vbox.getChildren().add(menuList);

        Scene scene = new Scene(vbox, 500, 300);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Restaurant Management - Menu");
        primaryStage.show();
    }

    private Menu createSampleMenu() {
        Menu menu = new Menu();
        menu.addItem(new MenuItem("Pizza", 12.99));
        menu.addItem(new MenuItem("Pasta", 8.99));
        menu.addItem(new MenuItem("Salad", 5.99));
        menu.addItem(new MenuItem("Soda", 1.99));
        menu.addItem(new MenuItem("Coffee", 2.99));
        menus.add(menu);
        return menu;
    }

    public static void main(String[] args) {
        // Create objects
        Employee emp1 = new Employee("Nouran Aljehad", "558987662", "nouran@gmail.com", "E001", "Manager");
        Employee emp2 = new Employee("Marwa Alnser", "509988762", "marwa@gmail.com", "E002", "Chef");

        Customer cust1 = new Customer("Jad Alnajar", "555123456", "jad@gmail.com", "C001", 200);
        Customer cust2 = new Customer("Omar Mohsen", "555987654", "omar@gmail.com", "C002", 150);

        MenuItem item1 = new MenuItem("Pizza", 12.99);
        MenuItem item2 = new MenuItem("Pasta", 8.99);
        MenuItem item3 = new MenuItem("Salad", 5.99);
        MenuItem item4 = new MenuItem("Soda", 1.99);
        MenuItem item5 = new MenuItem("Coffee", 2.99);

        Menu menu = new Menu();
        menu.addItem(item1);
        menu.addItem(item2);
        menu.addItem(item3);
        menu.addItem(item4);
        menu.addItem(item5);

        Order order1 = new Order("O001");
        order1.addOrderedItem(item1);
        order1.addOrderedItem(item3);

        Order order2 = new Order("O002");
        order2.addOrderedItem(item2);
        order2.addOrderedItem(item4);

        // Add to lists
        people.add(emp1);
        people.add(emp2);
        people.add(cust1);
        people.add(cust2);

        menus.add(menu);

        orders.add(order1);
        orders.add(order2);

        // Display objects
        System.out.println(emp1);
        System.out.println(emp2);

        System.out.println(cust1);
        System.out.println(cust2);

        System.out.println(menu);

        System.out.println(order1);
        System.out.println(order2);

        // Compare two employees
        if (emp1.equals(emp2)) {
            System.out.println("Employees are the same.");
        } else {
            System.out.println("Employees are different.");
        }

        // Read data from a file
        try {
            Customer custFromFile = readFile("customer1.txt");
            System.out.println(custFromFile);
            people.add(custFromFile);
        } catch (IOException e) {
            System.out.println("File not found");
        }

        // Display report
        display();

        // Launch the JavaFX application
        launch(args);

    }

    public static Customer readFile(String fileName) throws IOException {

        Scanner sc = new Scanner(new File(fileName));
        String name = sc.nextLine();
        String contactNumber = sc.nextLine();
        String email = sc.nextLine();
        String customerId = sc.nextLine();
        int loyaltyPoints = Integer.parseInt(sc.nextLine());

        return new Customer(name, contactNumber, email, customerId, loyaltyPoints);

    }

    public static void display() {
        System.out.println("\n--- Report ---");
        System.out.println("People:");
        for (Person person : people) {
            System.out.println(person);
        }

        System.out.println("\nMenus:");
        for (Menu menu : menus) {
            System.out.println(menu);
        }

        System.out.println("\nOrders:");
        for (Order order : orders) {
            order.printReceipt();
        }
    }
}//RestaurantManagementApp
