package lk.ijse.teafactory.bo.custom.Impl;

import lk.ijse.teafactory.bo.custom.StockBO;
import lk.ijse.teafactory.bo.util.EntityDTOConventer;
import lk.ijse.teafactory.dao.DAOFactory;
import lk.ijse.teafactory.dao.DAOTypes;
import lk.ijse.teafactory.dao.custom.StockDAO;
import lk.ijse.teafactory.dto.StockDto;
import lk.ijse.teafactory.entity.Cashier;
import lk.ijse.teafactory.entity.Stock;

import java.sql.SQLException;
import java.util.List;

public class StockBOImpl implements StockBO {

  private final EntityDTOConventer entityDTOConventer = new EntityDTOConventer();
  private final StockDAO stockDAO = DAOFactory.getInstance().getDAO(DAOTypes.STOCK);
    @Override
    public boolean save(StockDto stockDto) throws SQLException {
        Stock stock =entityDTOConventer.getStock(stockDto);
        return stockDAO.save(stock);
    }

    @Override
    public boolean delete(String ID) throws Exception {
        return  stockDAO.delete(ID);
    }

    @Override
    public boolean update(StockDto stockDto) throws SQLException {
        Stock stock = entityDTOConventer.getStock(stockDto);
        return  stockDAO.update(stock);
    }

    @Override
    public String getNextId() throws SQLException {
        List<String> nextId = stockDAO.getNextId();
        if (nextId.isEmpty()) {
            return null;
        } else {
            return nextId.get(0);
        }
    }

    @Override
    public List<StockDto> getAllStock() throws SQLException, ClassNotFoundException {
        List<Stock> stocks = stockDAO.getAll();
        return entityDTOConventer.getAllStocks(stocks);
    }
}
