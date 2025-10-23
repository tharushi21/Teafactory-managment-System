package lk.ijse.teafactory.bo.util;

import lk.ijse.teafactory.dto.*;
import lk.ijse.teafactory.entity.*;

import java.util.ArrayList;
import java.util.List;

public class EntityDTOConventer {
    public Customer getCustomer(Customerdto customerdto) {
        return new Customer(
                customerdto.getCustomerId(),
                customerdto.getFirstName(),
                customerdto.getLastName(),
                customerdto.getContact(),
                customerdto.getAddress(),
                java.sql.Date.valueOf(String.valueOf(customerdto.getDate()))
        );

    }

    public Customerdto getAllCustomers(Customer customer) {
        return new Customerdto(
                customer.getCustomerId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getContact(),
                customer.getAddress(),
                java.sql.Date.valueOf(String.valueOf(customer.getDate()))
        );
    }

    public List<Customerdto> getAllCustomers(List<Customer> customerList) {
        List<Customerdto> dtoList = new ArrayList<>();
        for (Customer customer : customerList) {
            dtoList.add(getAllCustomers(customer));
        }
        return dtoList;
    }

    public Cashier getCashier(Cashierdto cashierdto) {
        return new Cashier(
                cashierdto.getCashierId(),
                cashierdto.getName(),
                cashierdto.getPhone_number(),
                cashierdto.getShift(),
                cashierdto.getCash_handled()

        );
    }

    public Cashierdto getAllCashier(Cashier cashier) {
        return new Cashierdto(
                cashier.getCashierId(),
                cashier.getName(),
                cashier.getPhone_number(),
                cashier.getShift(),
                cashier.getCash_handled()
        );
    }

    public List<Cashierdto> getAllCashier(List<Cashier> cashierList) {
        List<Cashierdto> dtoList = new ArrayList<>();
        for (Cashier cashier : cashierList) {
            // dtoList.add(getAllAttendance(attendance));
            dtoList.add(getAllCashier(cashier));
        }
        return dtoList;
    }

    public FinishedProduct getFinishedProduct(FinishedProductdto finishedProductdto) {
        return new FinishedProduct(
                Integer.parseInt(String.valueOf(finishedProductdto.getProductId())), // String → int
                finishedProductdto.getName(),
                finishedProductdto.getBatchNumber(),
                finishedProductdto.getQuantity(),
                finishedProductdto.getExpiryDate()
        );
    }


    public FinishedProductdto getAllFinishedProducts(FinishedProduct finishedProduct) {
        return new FinishedProductdto(
                finishedProduct.getProductId(),
                finishedProduct.getName(),
                finishedProduct.getBatchNumber(),
                finishedProduct.getQuantity(),
                finishedProduct.getExpiryDate()
        );
    }

    public List<FinishedProductdto> getAllFinishedProducts(List<FinishedProduct> finishedProductList) {
        List<FinishedProductdto> dtoList = new ArrayList<>();
        for (FinishedProduct finishedProduct : finishedProductList) {
            dtoList.add(getAllFinishedProducts(finishedProduct));
        }
        return dtoList;
    }

    public Order getOrder(OrderDto orderDto) {
        return new Order(
                orderDto.getOrderId(),
                orderDto.getCustomerId(),
                orderDto.getDate(),
                orderDto.getCartList(),
                orderDto.getItems()

        );
    }

    public OrderDto getAllOrders(Order order) {
        return new OrderDto(
                order.getOrderId(),
                order.getCustomerId(),
                order.getDate(),
                order.getCartList(),
                order.getItems()
        );
    }
    public List<OrderDto> getAllOrders(List<Order> orderList) {
        List<OrderDto> dtoList = new ArrayList<>();
        for (Order order : orderList) {
            dtoList.add(getAllOrders(order));
        }
        return dtoList;
    }
    public OrderDetails getOrderDetails(OrderDetailsDTO orderDetailsDTO) {
        return new OrderDetails(
                orderDetailsDTO.getOrderId(),
                orderDetailsDTO.getItemId(),
                orderDetailsDTO.getQty(),
                orderDetailsDTO.getUnitPrice()
        );
    }
    public OrderDetailsDTO getAllOrderDetails(OrderDetails orderDetails) {
        return new OrderDetailsDTO(
                orderDetails.getOrderId(),
                orderDetails.getItemId(),
                orderDetails.getQty(),
                orderDetails.getUnitPrice()
        );
    }
    public List<OrderDetailsDTO> getAllOrderDetails(List<OrderDetails> orderDetailsList) {
        List<OrderDetailsDTO> dtoList = new ArrayList<>();
        for (OrderDetails orderDetails : orderDetailsList) {
            dtoList.add(getAllOrderDetails(orderDetails));
        }
        return dtoList;
    }


    public Supplier getSupplier(Supplierdto supplierdto) {
        return new Supplier(
                supplierdto.getSupplierId(),
                supplierdto.getName(),
                supplierdto.getContactPerson(),
                supplierdto.getPhoneNumber(),
                supplierdto.getAddress()
        );
    }
    public Supplierdto getAllSuppliers(Supplier supplier) {
        return new Supplierdto(
                supplier.getSupplierId(),
                supplier.getName(),
                supplier.getContactPerson(),
                supplier.getPhoneNumber(),
                supplier.getAddress()
        );
    }
    public List<Supplierdto> getAllSuppliers(List<Supplier> supplierList) {
        List<Supplierdto> dtoList = new ArrayList<>();
        for (Supplier supplier : supplierList) {
            dtoList.add(getAllSuppliers(supplier));
        }
        return dtoList;
    }

    public Stock getStock(StockDto stockDto) {
        return new Stock(
                stockDto.getStockId(),
                stockDto.getItemId(),
                stockDto.getItemName(),
                stockDto.getItemType(),
                stockDto.getQuantity(),
                stockDto.getUnitPrice(),
                stockDto.getTotalValue(),
                stockDto.getLastUpdated()
        );
    }
    public StockDto getAllStocks(Stock stock) {
        return new StockDto(
                stock.getStockId(),
                stock.getItemId(),
                stock.getItemName(),
                stock.getItemType(),
                stock.getQuantity(),
                stock.getUnitPrice(),
                stock.getTotalValue(),
                stock.getLastUpdated()
        );
    }
    public List<StockDto> getAllStocks(List<Stock> stockList) {
        List<StockDto> dtoList = new ArrayList<>();
        for (Stock stock : stockList) {
            dtoList.add(getAllStocks(stock));
        }
        return dtoList;
    }

   public Vehicle getVehicle(Vehicledto vehicledto){
        return new  Vehicle(
                vehicledto.getVehicleId(),
                vehicledto.getType(),
                vehicledto.getName(),
                vehicledto.getLicensePlate()
        );
   }
   public Vehicledto getAllVehicledtos(Vehicle vehicle){
        return  new Vehicledto(
                vehicle.getVehicleId(),
                vehicle.getType(),
                vehicle.getName(),
                vehicle.getLicensePlate()
        );
   }
    public List<Vehicledto> getAllVehicledtos(List<Vehicle> vehicleList) {
          List<Vehicledto> dtoList = new ArrayList<>();
          for (Vehicle vehicle : vehicleList) {
                dtoList.add(getAllVehicledtos(vehicle));
          }
          return dtoList;
     }

    public Delivery getDelivery(Deliverydto deliverydto) {
        return new  Delivery(
                deliverydto.getDeliveryId(),
                deliverydto.getOrderId(),
                deliverydto.getDeliveryDate(),
                deliverydto.getDeliveryStatus(),
                deliverydto.getDeliveryAddress(),
                deliverydto.getContactNumber()
        );
    }
    public Deliverydto getAllDeliveries(Delivery delivery) {
        return new Deliverydto(
                delivery.getDeliveryId(),
                delivery.getOrderId(),
                delivery.getDeliveryDate(),
                delivery.getDeliveryStatus(),
                delivery.getDeliveryAddress(),
                delivery.getContactNumber()
        );
    }

    public Salary getSalary(Salarydto salarydto) {
        return new Salary(
               salarydto.getSalaryId(),
                salarydto.getEmployeeId(),
                salarydto.getBasicSalary(),
                salarydto.getBonuses(),
                salarydto.getDeductions(),
                salarydto.getNetPay(),
                salarydto.getPaymentDate()
        );
    }
    public Salarydto getAllSalaries(Salary salary) {
        return new Salarydto(
                salary.getSalaryId(),
                salary.getEmployeeId(),
                salary.getBasicSalary(),
                salary.getBasicSalary(),
                salary.getBasicSalary(),
                salary.getNetPay(),
                salary.getPaymentDate()
        );
    }
    public List<Salarydto> getAllSalaries(List<Salary> salaryList) {
        List<Salarydto> dtoList = new ArrayList<>();
        for (Salary salary : salaryList) {
            dtoList.add(getAllSalaries(salary));
        }
        return dtoList;
    }

    public ArrayList<Deliverydto> getAllDelivery(List<Delivery> deliveryList) {
        List<Deliverydto> dtoList = new ArrayList<>();
        for (Delivery delivery : deliveryList) {
            dtoList.add(getAllDeliveries(delivery));
        }
        return (ArrayList<Deliverydto>) dtoList;
    }
}

