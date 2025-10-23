package lk.ijse.teafactory.bo.custom;

import lk.ijse.teafactory.bo.SuperBO;
import lk.ijse.teafactory.dto.Customerdto;
import lk.ijse.teafactory.dto.Itemdto;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public interface ItemBO  extends SuperBO {
//    boolean save(Itemdto itemdto) throws SQLException;
//    boolean delete(String ID) throws Exception;
//    boolean update(Itemdto itemdto) throws SQLException;
//
//List<Itemdto> getAllItems() throws SQLException;
//    String getNextId() throws SQLException;
boolean save(Itemdto itemdto) throws SQLException;
    boolean delete(String ID) throws SQLException;
    boolean update(Itemdto itemdto) throws SQLException;
    List<Itemdto> getAllItems() throws SQLException;
    String getNextId() throws SQLException;

    ArrayList<Itemdto> getAllitem();
}
