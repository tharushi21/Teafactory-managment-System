package lk.ijse.teafactory.bo.custom;

import lk.ijse.teafactory.bo.SuperBO;
import lk.ijse.teafactory.dto.Attendancedto;
import lk.ijse.teafactory.dto.StockDto;

import java.sql.SQLException;
import java.util.List;

public interface StockBO extends SuperBO {
    boolean save(StockDto stockDto) throws SQLException;
    boolean delete(String ID) throws Exception;
    boolean update(StockDto stockDto) throws SQLException;
    String getNextId() throws SQLException;
    List<StockDto> getAllStock() throws SQLException, ClassNotFoundException;
}
