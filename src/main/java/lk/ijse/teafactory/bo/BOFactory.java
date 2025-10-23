package lk.ijse.teafactory.bo;

import lk.ijse.teafactory.bo.custom.Impl.*;
import lk.ijse.teafactory.dao.custom.impl.CustomerDAOImpl;
import lk.ijse.teafactory.dao.custom.impl.DeliveryDAOImpl;

public class BOFactory {
    private static BOFactory boFactory;

    private BOFactory() {

    }

    public static BOFactory getInstance() {
        return boFactory == null ?
                (boFactory = new BOFactory()) : boFactory;
    }

    @SuppressWarnings("uncheked")
    public <T extends SuperBO> T getBO(BOTypes botype) {
        return switch (botype) {
            case CUSTOMER -> (T) new CustomerBOImpl();
            case ITEM -> (T) new ItemBOImpl();
            case ATTENDANCE -> (T) new AttendanceBOImpl();
            case EMPLOYEE -> (T) new EmployeeBOImpl();
            case INVENTORY -> (T) new InventoryBOImpl();
            case DELIVERY -> (T) new DeliverBOImpl();

            case SALARY -> (T) new SalaryBOImpl();
            case STOCK ->  (T) new StockBOImpl();
            case VEHICLE ->  (T) new VehicleBOImpl();
            case ORDER ->  (T) new OrderBOImpl();
            case SUPPLIER -> (T) new SupplierBOImpl();
            case PAYMENT -> (T) new PaymentBOImpl();
            case FINISHED_PRODUCT ->  (T) new FinishedProductBOImpl();
            case CASHIER ->  (T) new CashierBOImpl();
            case ORDER_DETAILS ->  (T) new  OrderDetailsBOImpl();

        };
    }
}



