package lk.ijse.teafactory.dao;

import lk.ijse.teafactory.dao.custom.impl.*;

import static lk.ijse.teafactory.bo.BOTypes.CUSTOMER;
import static lk.ijse.teafactory.bo.BOTypes.INVENTORY;

public class DAOFactory {
    private static DAOFactory daoFactory;

    private DAOFactory() {
    }

    public static DAOFactory getInstance() {
        return daoFactory == null ? (daoFactory = new DAOFactory()) : daoFactory;
    }

    public <T extends SuperDAO> T getDAO(DAOTypes daoType) {
        return switch (daoType) {
            case CUSTOMER -> (T) new CustomerDAOImpl();
            case ITEM -> (T) new ItemDAOImpl();
            case ATTENDANCE -> (T) new AttendanceDAOImpl();
            case  EMPLOYEE -> (T) new EmployeeDAOImpl();
            case INVENTORY -> (T) new InventoryDAOImpl();
            case   DELIVERY -> (T) new DeliveryDAOImpl();
            case SALARY -> (T) new SalaryDAOImpl();
            case STOCK ->  (T) new StockDAOImpl();
            case VEHICLE ->  (T) new VehicleDAOImpl();
            case ORDER ->  (T) new OrderDAOImpl();
            case SUPPLIER -> (T) new SupplierDAOImpl();
            case PAYMENT -> (T) new PaymentDAOImpl();
            case FINISHED_PRODUCT ->  (T) new FinishedProductDAOImpl();
            case CASHIER ->  (T) new CashierDAOImpl();
            case ORDER_DETAILS -> (T) new  OrderDetailDAOImpl();

        };

   }
    }


