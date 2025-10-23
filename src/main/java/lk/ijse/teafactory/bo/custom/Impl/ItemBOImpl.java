package lk.ijse.teafactory.bo.custom.Impl;

import lk.ijse.teafactory.bo.custom.ItemBO;
import lk.ijse.teafactory.bo.util.ItemEntityDTOConventer;
import lk.ijse.teafactory.dao.DAOFactory;
import lk.ijse.teafactory.dao.DAOTypes;
import lk.ijse.teafactory.dao.custom.CustomerDAO;
import lk.ijse.teafactory.dao.custom.ItemDAO;
import lk.ijse.teafactory.dto.Itemdto;
import lk.ijse.teafactory.entity.Item;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ItemBOImpl implements ItemBO {

    private final ItemDAO itemDAO = DAOFactory.getInstance().getDAO(DAOTypes.ITEM);
    private final ItemEntityDTOConventer  itemEntityDTOConventer = new ItemEntityDTOConventer();

    @Override
    public boolean save(Itemdto itemdto) throws SQLException {
        Item item = itemEntityDTOConventer.getItem(itemdto);
        return itemDAO.save(item);
    }

    @Override
    public boolean delete(String ID) {
        try {
            return itemDAO.delete(ID);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Itemdto itemdto) throws SQLException {
        Item item = itemEntityDTOConventer.getItem(itemdto);
        return itemDAO.update(item);
    }

    @Override
    public List<Itemdto> getAllItems() throws SQLException {
        List<Item> allItems = itemDAO.getAllItems();
        return itemEntityDTOConventer.getAllItemDTOs(allItems);
    }

    @Override
    public String getNextId() throws SQLException {
        String lastId = itemDAO.getLastId();
        if (lastId != null) {
            int newId = Integer.parseInt(lastId.replace("I", "")) + 1;
            return "I" + newId;
        } else {
            return "I1"; // If no items exist, start with I1
        }
    }

    @Override
    public ArrayList<Itemdto> getAllitem() {
        try {
            List<Item> allItems = itemDAO.getAllItems();
            return new ArrayList<>(itemEntityDTOConventer.getAllItemDTOs(allItems));
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public ItemDAO getItemDAO() {
        return itemDAO;
    }
}
