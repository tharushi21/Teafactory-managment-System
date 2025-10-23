package lk.ijse.teafactory.bo.util;

import lk.ijse.teafactory.bo.custom.Impl.ItemBOImpl;
import lk.ijse.teafactory.dto.Itemdto;
import lk.ijse.teafactory.entity.Item;

import java.util.ArrayList;
import java.util.List;

public class ItemEntityDTOConventer {
    public Item getItem(Itemdto itemdto){
       return new Item(
               itemdto.getItemId(),
               itemdto.getItemName(),
               itemdto.getItemType(),
               itemdto.getUnitPrice(),
               itemdto.getQuantity()
       );
    }
    public Itemdto getAllItem(Item item){
        return new Itemdto(
                item.getItemId(),
                item.getItemName(),
                item.getItemType(),
                item.getUnitPrice(),
                item.getQuantity()

        );
    }
    public List<Itemdto> getAllItems(List<Item> itemList) {
        List<Itemdto> dtoList = new ArrayList<Itemdto>();
        for (Item item : itemList) {
            dtoList.add(getAllItem(item));
        }
        return dtoList;

    }

    public List<Itemdto> getAllItemDTOs(List<Item> itemList) {
        List<Itemdto> dtoList = new ArrayList<Itemdto>();
        for (Item item : itemList) {
            dtoList.add(getAllItem(item));
        }
        return dtoList;



    }
}
