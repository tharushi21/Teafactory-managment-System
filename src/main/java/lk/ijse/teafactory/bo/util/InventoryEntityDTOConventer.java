package lk.ijse.teafactory.bo.util;

import lk.ijse.teafactory.bo.custom.Impl.EmployeeBOImpl;
import lk.ijse.teafactory.dto.Customerdto;
import lk.ijse.teafactory.dto.Empolyeedto;
import lk.ijse.teafactory.dto.InventoryDto;
import lk.ijse.teafactory.entity.Customer;
import lk.ijse.teafactory.entity.Employee;
import lk.ijse.teafactory.entity.Inventory;

import java.util.ArrayList;
import java.util.List;

public class InventoryEntityDTOConventer {
    public Inventory getInventory(InventoryDto inventoryDto){
        return  new Inventory(
                inventoryDto.getItem_id(),
                inventoryDto.getTea_type(),
                inventoryDto.getQuantity(),
                inventoryDto.getStock_level()
        );

    }
    public InventoryDto getAllInventory(Inventory  inventory) {
        return new InventoryDto(
                inventory.getItem_id(),
                inventory.getTea_type(),
                inventory.getQuantity(),
                inventory.getStock_level()
        );
    }
    public List<InventoryDto> getAllInventory(List<Inventory> inventoryList) {
        List<InventoryDto> dtoList = new ArrayList<>();
        for (Inventory inventory : inventoryList) {
            dtoList.add(getAllInventory(inventory));
        }
        return dtoList;
    }

    public ArrayList<InventoryDto> getAllItems(List<Inventory> inventoryList) {
        List<InventoryDto> dtoList = new ArrayList<>();
        for (Inventory inventory : inventoryList) {
            dtoList.add(getAllInventory(inventory));
        }
        return (ArrayList<InventoryDto>) dtoList;

    }
}
