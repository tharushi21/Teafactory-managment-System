package lk.ijse.teafactory.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import lk.ijse.teafactory.dto.Itemdto;
import lk.ijse.teafactory.dto.OrderDetailsDTO;
import lk.ijse.teafactory.dto.OrderDto;
import lk.ijse.teafactory.dto.Tm.CartTm;


import lk.ijse.teafactory.model.CustomerModel;
import lk.ijse.teafactory.model.ItemModel;
import lk.ijse.teafactory.model.OrderModel;

import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.ResourceBundle;

public class OrderViewController implements Initializable {
    private final OrderModel orderModel = new OrderModel();
    private final CustomerModel customerModel = new CustomerModel();
    private final ItemModel itemModel = new ItemModel();

    private final ObservableList<CartTm> cartData = FXCollections.observableArrayList();

    @FXML
    private AnchorPane ancker1;

    @FXML
    private Button bttnAddCart;

    @FXML
    private ComboBox<String> cmbCustomerId;

    @FXML
    private ComboBox<String> cmbItemId;

    @FXML
    private TableColumn<CartTm, Button> colAction;

    @FXML
    private TableColumn<CartTm, String> colItemId;

    @FXML
    private TableColumn<CartTm, String> colName;

    @FXML
    private TableColumn<CartTm, Double> colPrice;

    @FXML
    private TableColumn<CartTm, Integer> colQuantity;

    @FXML
    private TableColumn<CartTm, Double> colTotal;

    @FXML
    private Label lbQon;

    @FXML
    private Label lbQty;

    @FXML
    private Label lbcustId;

    @FXML
    private Label lbcustName;

    @FXML
    private Label lbitemId;

    @FXML
    private Label lbitemName;

    @FXML
    private HBox lbitemid;

    @FXML
    private Label lblCustomerName;

    @FXML
    private Label lblItemName;

    @FXML
    private Label lblItemPrice;

    @FXML
    private Label lblItemQty;

    @FXML
    private Label lblOrderId;

    @FXML
    private Label lboid;

    @FXML
    private Label orderDate;

    @FXML
    private TableView<CartTm> tblCart;

    @FXML
    private TextField txtAddToCartQty;


    @FXML
    void btnAddToCartOnAction(ActionEvent event) {
        String selectedItemId = (String) cmbItemId.getValue();
        String cartQtyString = txtAddToCartQty.getText().trim();

        if (selectedItemId == null) {
            new Alert(Alert.AlertType.WARNING, "Please select an item id").show();
            return;
        }

        if (cartQtyString.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Quantity field cannot be empty").show();
            return;
        }

        if (!cartQtyString.matches("\\d+")) {
            new Alert(Alert.AlertType.WARNING, "Please enter a valid numeric quantity").show();
            return;
        }

        int cartQty = Integer.parseInt(cartQtyString);
        int itemStockQty = Integer.parseInt(lblItemQty.getText());

        if (itemStockQty < cartQty) {
            new Alert(Alert.AlertType.WARNING, "Not enough item quantity..!").show();
            return;
        }

        String itemName = lblItemName.getText();
        double itemUnitPrice = Double.parseDouble(lblItemPrice.getText());
        double total = itemUnitPrice * cartQty;

        for (CartTm cartTM : cartData) {
            if (cartTM.getItemId().equals(selectedItemId)) {
                // 20 + 10
                int newQty = cartTM.getCartQty() + cartQty;

                if (itemStockQty < newQty) {
                    new Alert(
                            Alert.AlertType.WARNING,
                            "Not enough item quantity..!"
                    ).show();
                    return;
                }

                cartTM.setCartQty(newQty);
                cartTM.setTotal(newQty * itemUnitPrice);

                txtAddToCartQty.setText("");
                tblCart.refresh();

                return;
            }
        }

//        Button removeBtn = new Button("Remove");
        javafx.scene.control.Button removeBtn = new javafx.scene.control.Button("Remove");
        CartTm cartTM = new CartTm(
                selectedItemId,
                itemName,
                cartQty,
                itemUnitPrice,
                total,
                removeBtn
        );

        removeBtn.setOnAction(action -> {
            cartData.remove(cartTM);
            tblCart.refresh();
        });

        cartData.add(cartTM);
        txtAddToCartQty.setText("");


    }

    @FXML
    void btnPlaceOrderOnAction(ActionEvent event) {
        if (tblCart.getItems().isEmpty()) {
            new Alert(
                    Alert.AlertType.WARNING,
                    "Please add items to cart..!"
            ).show();
            return;
        }

        if (cmbCustomerId.getValue().isEmpty()) {
            new Alert(
                    Alert.AlertType.WARNING,
                    "Please select customer for place order..!"
            ).show();
            return;
        }
        String selectedCustomerId = (String) cmbCustomerId.getValue();
        String orderId = lblOrderId.getText();
        LocalDate localDate = LocalDate.parse(orderDate.getText());
        Date date = java.sql.Date.valueOf(String.valueOf(localDate));

        ArrayList<OrderDetailsDTO> cartList = new ArrayList<>();

        for (CartTm cartTM : cartData) {
            OrderDetailsDTO orderDetailsDTO = new OrderDetailsDTO(

                    orderId,
                    cartTM.getItemId(),
                    cartTM.getCartQty(),
                    cartTM.getUnitPrice()
            );
            cartList.add(orderDetailsDTO);
        }

        OrderDto orderDTO = new OrderDto(
                orderId,
                selectedCustomerId,
                date,
                cartList
        );

        try {
            boolean isPlaced = OrderModel.placeOrder(orderDTO);

            if (isPlaced) {
                new Alert(Alert.AlertType.INFORMATION, "Order placed successfully").show();
                resetPage();
            } else {
                new Alert(Alert.AlertType.ERROR, "Fail to place order..!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail to place order..!").show();
        }


    }

    private void resetPage() {
        try {
            // Clear the cart
            cartData.clear();
            tblCart.refresh();

            // Clear form fields
            txtAddToCartQty.clear();
            cmbCustomerId.getSelectionModel().clearSelection();
            cmbItemId.getSelectionModel().clearSelection();
            lblCustomerName.setText("");
            lblItemName.setText("");
            lblItemQty.setText("");
            lblItemPrice.setText("");

            // Generate a new order ID
            String nextOrderId = OrderModel.generateNextOrderId();
            lblOrderId.setText(nextOrderId);

            // Set current date
            orderDate.setText(LocalDate.now().toString());
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error resetting page: " + e.getMessage(), ButtonType.OK).show();
        }
    }

    @FXML
    void btnResetOnAction(ActionEvent event) {
        cartData.clear();
        tblCart.refresh();
        txtAddToCartQty.clear();
        cmbCustomerId.getSelectionModel().clearSelection();
        cmbItemId.getSelectionModel().clearSelection();
        lblCustomerName.setText("");
        lblItemName.setText("");
        lblItemQty.setText("");
        lblItemPrice.setText("");

    }

    @FXML
    void cmbCustomerOnAction(ActionEvent event) throws SQLException {
        String selectedId = (String) cmbCustomerId.getSelectionModel().getSelectedItem();
        String name = CustomerModel.findNameById(selectedId);

        lblCustomerName.setText(name);

    }

    @FXML
    void cmbItemOnAction(ActionEvent event) throws SQLException {
        String selectedId = (String) cmbItemId.getSelectionModel().getSelectedItem();
        Itemdto itemDto = ItemModel.findById(selectedId);

        if (itemDto != null) {
            lblItemName.setText(itemDto.getItemName());
            lblItemQty.setText(String.valueOf(itemDto.getQuantity()));
            lblItemPrice.setText(String.valueOf(itemDto.getUnitPrice()));
        } else {
            lblItemName.setText("");
            lblItemQty.setText("");
            lblItemPrice.setText("");
        }

    }

    private void loadItemIds() throws SQLException, ClassNotFoundException {
        ArrayList<String> itemIds = ItemModel.getAllItemIds();
        ObservableList<String> observableItemIds = FXCollections.observableArrayList();
        observableItemIds.addAll(itemIds);
        cmbItemId.setItems(observableItemIds);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colItemId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("cartQty"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        colAction.setCellValueFactory(new PropertyValueFactory<>("btnRemove"));

        // Set up cell factories for the button column to ensure proper display
        colAction.setCellFactory(column -> {
            return new TableCell<>() {
                @Override
                protected void updateItem(Button item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setGraphic(null);
                    } else {
                        setGraphic(item);
                    }
                }
            };
        });


        tblCart.setItems(cartData);
        try {
            loadCustomerIds();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        try {
            loadItemIds();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        try {
            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Faild Load data", ButtonType.OK).show();
        }
    }

    private void loadCustomerIds() throws SQLException, ClassNotFoundException {
        ArrayList<String> customerIdsList = CustomerModel.getAllCustomerIds();
        //ArrayList<String> customerIdsList = CustomerModel.getAllCustomerIds();
        ObservableList<String> customerIds = FXCollections.observableArrayList();
        customerIds.addAll(customerIdsList);
        cmbCustomerId.setItems(customerIds);

    }

//    public OrderViewController() throws SQLException {
//    }
//
//    @FXML
//    void btnAddToCartOnAction(ActionEvent event) {
//        String selectedItemId = (String) cmbItemId.getValue();
//        String cartQtyString = txtAddToCartQty.getText().trim();
//
//        if (selectedItemId == null) {
//            new Alert(Alert.AlertType.WARNING, "Please select an item id").show();
//            return;
//        }
//
//        if (cartQtyString.isEmpty()) {
//            new Alert(Alert.AlertType.WARNING, "Quantity field cannot be empty").show();
//            return;
//        }
//
//        if (!cartQtyString.matches("\\d+")) {
//            new Alert(Alert.AlertType.WARNING, "Please enter a valid numeric quantity").show();
//            return;
//        }
//
//        int cartQty = Integer.parseInt(cartQtyString);
//        int itemStockQty = Integer.parseInt(lblItemQty.getText());
//
//        if (itemStockQty < cartQty) {
//            new Alert(Alert.AlertType.WARNING, "Not enough item quantity..!").show();
//            return;
//        }
//
//        String itemName = lblItemName.getText();
//        double itemUnitPrice = Double.parseDouble(lblItemPrice.getText());
//        double total = itemUnitPrice * cartQty;
//
//        for (CartTm cartTM : cartData) {
//            if (cartTM.getItemId().equals(selectedItemId)) {
//
//                int newQty = cartTM.getCartQty() + cartQty;
//
//                if (itemStockQty < newQty) {
//                    new Alert(
//                            Alert.AlertType.WARNING,
//                            "Not enough item quantity..!"
//                    ).show();
//                    return;
//                }
//
//                cartTM.setCartQty(newQty);
//                cartTM.setTotal(newQty * itemUnitPrice);
//
//                txtAddToCartQty.setText("");
//                tblCart.refresh();
//
//                return;
//            }
//        }
//
//        Button removeBtn = new Button("Remove");
//        CartTm cartTM = new CartTm(
//                selectedItemId,
//                itemName,
//                cartQty,
//                itemUnitPrice,
//                total,
//                removeBtn
//        );
//
//        removeBtn.setOnAction(action -> {
//            cartData.remove(cartTM);
//            tblCart.refresh();
//        });
//
//        txtAddToCartQty.setText("");
//        cartData.add(cartTM);
//
//    }
//
//    @FXML
//    void btnPlaceOrderOnAction(ActionEvent event) {
//        if (tblCart.getItems().isEmpty()) {
//            new Alert(
//                    Alert.AlertType.WARNING,
//                    "Please add items to cart..!"
//            ).show();
//            return;
//        }
//
//        if (cmbCustomerId.getValue().isEmpty()) {
//            new Alert(
//                    Alert.AlertType.WARNING,
//                    "Please select customer for place order..!"
//            ).show();
//            return;
//        }
//        String selectedCustomerId = (String) cmbCustomerId.getValue();
//        String orderId = lblOrderId.getText();
//        LocalDate localDate = LocalDate.parse(orderDate.getText());
//        Date date = java.sql.Date.valueOf(String.valueOf(localDate));
//
//        ArrayList<OrderDetailsDTO> cartList = new ArrayList<>();
//
//        for (CartTm cartTM : cartData) {
//            OrderDetailsDTO orderDetailsDTO = new OrderDetailsDTO(
//
//                    cartTM.getItemId(),
//                    orderId,
//                    cartTM.getCartQty(),
//                    cartTM.getUnitPrice()
//            );
//            cartList.add(orderDetailsDTO);
//        }
//
//        OrderDto orderDTO = new OrderDto(
//                orderId,
//                selectedCustomerId,
//                date,
//                cartList
//        );
//
//        try {
//            boolean isPlaced = OrderModel.placeOrder(orderDTO);
//
//            if (isPlaced) {
//                new Alert(Alert.AlertType.INFORMATION,"Order placed successfully").show();
//                resetPage();
//            } else {
//                new Alert(Alert.AlertType.ERROR, "Fail to place order..!").show();
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            new Alert(Alert.AlertType.ERROR, "Fail to place order..!").show();
//        }
//
//
//
//    }
//
//    private void resetPage() {
//
//        try {
//            cartData.clear();
//            tblCart.refresh();
//
//            //clearing form fileds
//            txtAddToCartQty.clear();
//            cmbCustomerId.getSelectionModel().clearSelection();
//            cmbItemId.getSelectionModel().clearSelection();
//            lblCustomerName.setText("");
//            lblItemName.setText("");
//            lblItemQty.setText("");
//            lblItemPrice.setText("");
//
//
//            //generate a new orderId
//
//            String nextOrderId = OrderModel.generateNextOrderId();
//            lblOrderId.setText(nextOrderId);
//
//            //set kara current date eka
//            orderDate.setText(LocalDate.now().toString());
//        } catch (SQLException e){
//            e.printStackTrace();
//            new Alert(Alert.AlertType.ERROR, "Error resting page:" + e.getMessage(), ButtonType.OK).show();
//        }
//    }
//
//    @FXML
//    void btnResetOnAction(ActionEvent event) {
//        cartData.clear();
//        tblCart.refresh();
//        txtAddToCartQty.clear();
//        cmbCustomerId.getSelectionModel().clearSelection();
//        cmbItemId.getSelectionModel().clearSelection();
//        lblCustomerName.setText("");
//        lblItemName.setText("");
//        lblItemQty.setText("");
//        lblItemPrice.setText("");
//
//    }
//
//    @FXML
//    void cmbCustomerOnAction(ActionEvent event) throws SQLException {
//        String selectedId = (String) cmbCustomerId.getSelectionModel().getSelectedItem();
//        String name = CustomerModel.findNameById(selectedId);
//
//        lblCustomerName.setText(name);
//
//    }
//
//    @FXML
//    void cmbItemOnAction(ActionEvent event) throws SQLException {
//        String selectedId = (String) cmbItemId.getSelectionModel().getSelectedItem();
//       Itemdto itemDto =  ItemModel.findById(selectedId);
//
//        if(itemDto != null) {
//            lblItemName.setText(itemDto.getItemName());
//            lblItemQty.setText(String.valueOf(itemDto.getQuantity()));
//            lblItemPrice.setText(String.valueOf(itemDto.getUnitPrice()));
//        } else {
//            lblItemName.setText("");
//            lblItemQty.setText("");
//            lblItemPrice.setText("");
//        }
//
//    }

//    private void loadItemIds() throws SQLException, ClassNotFoundException {
//        ArrayList<Itemdto> itemDtos = ItemModel.getAllItemIds();
//        ObservableList<String> itemIds = FXCollections.observableArrayList();
//
//        // Extract item IDs from the ItemDto objects
//        for (Itemdto item : itemDtos) {
//            itemIds.add(item.getItemId());
//        }
//
//        cmbItemId.setItems(itemIds);
//    }
////    private void loadItemIds() throws SQLException, ClassNotFoundException {
////        ArrayList<Itemdto> itemIdsList = ItemModel.getAllItemIds();
////        ObservableList<String> itemIds = FXCollections.observableArrayList();
////
////        for (Itemdto item: itemIdsList) {
////            itemIds.add(item.getItemId());
////        }
//////        ((ObservableList<String>) itemIds).addAll(String.valueOf(itemIdsList));
////        cmbItemId.setItems(itemIds);
////    }
//
//    @Override
//    public void initialize(URL url, ResourceBundle resourceBundle) {
//        colItemId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
//        colName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
//        colQuantity.setCellValueFactory(new PropertyValueFactory<>("cartQty"));
//        colPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
//        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
//        colAction.setCellValueFactory(new PropertyValueFactory<>("btnRemove"));
//
//
//        tblCart.setItems(cartData);
//        try {
//            loadCustomerIds();
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        } catch (ClassNotFoundException e) {
//            throw new RuntimeException(e);
//        }
//        try {
//            loadItemIds();
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        } catch (ClassNotFoundException e) {
//            throw new RuntimeException(e);
//        }
//        try {
//            resetPage();
//        }catch (Exception e) {
//            e.printStackTrace();
//            new Alert(Alert.AlertType.ERROR,"Faild Load data",ButtonType.OK).show();
//        }
//    }
//
//    private void loadCustomerIds() throws SQLException, ClassNotFoundException {
//        ArrayList<String> customerIdsList= CustomerModel.getAllCustomerIds();
//        //ArrayList<String> customerIdsList = CustomerModel.getAllCustomerIds();
//        ObservableList<String> customerIds = FXCollections.observableArrayList();
//        customerIds.addAll(customerIdsList);
//        cmbCustomerId.setItems(customerIds);
//
//    }

}

