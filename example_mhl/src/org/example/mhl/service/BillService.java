package org.example.mhl.service;

import org.example.mhl.dao.BillDAO;
import org.example.mhl.dao.MultiTableDAO;
import org.example.mhl.domain.Bill;
import org.example.mhl.domain.MultiTableBean;

import java.util.List;
import java.util.UUID;

public class BillService {

    private BillDAO billDAO = new BillDAO();
    private MenuService menuService = new MenuService();
    private DiningTableService diningTableService = new DiningTableService();
    private MultiTableDAO multiTableDAO = new MultiTableDAO();

    public boolean orderMenu(int menuId, int nums, int diningTableId) {
        String billId = UUID.randomUUID().toString();
        int update = billDAO.update("INSERT INTO bill  VALUES (NULL, ?, ?, ?, ?, ?, now(), '未结账')", billId, menuId, nums, menuService.getMenuById(menuId).getPrice() * nums, diningTableId);
        if (update <= 0) {
            return false;
        }

        // 修改餐桌状态
        return diningTableService.updataDiningTableState(diningTableId, "就餐中");
    }

    public List<Bill> list() {
        return billDAO.queryMulti("select * from bill", Bill.class);
    }

    public List<MultiTableBean> list2() {
        return multiTableDAO.queryMulti("select bill.*, name from bill, menu WHERE bill.menuId=menu.id", MultiTableBean.class);
    }


    public boolean hasPayBillByDiningTableId(int diningTableId) {
        Bill bill = billDAO.querySingle("SELECT * FROM bill WHERE diningTableId=? AND state='未结账' LIMIT 0, 1", Bill.class, diningTableId);
        return bill != null;
    }

    // 结账
    public boolean payBill(int diningTableId, String payMode) {
        int update = billDAO.update("UPDATE bill SET state=? WHERE diningTableId=? AND  state='未结账'", payMode, diningTableId);
        if (update <= 0) {
            return false;
        }

        //修改diningTable表
        if (!diningTableService.updateDiningTableToFree(diningTableId,"空")) {
            return false;
        }

        return true;
    }
}
