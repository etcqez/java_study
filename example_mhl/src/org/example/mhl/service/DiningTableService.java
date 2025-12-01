package org.example.mhl.service;

import org.example.mhl.dao.DiningTableDAO;
import org.example.mhl.domain.DiningTable;

import java.util.List;

public class DiningTableService {

    private DiningTableDAO diningTableDAO = new DiningTableDAO();

    // 返回所有餐桌信息
    public List<DiningTable> list() {

        List<DiningTable> diningTables = diningTableDAO.queryMulti("SELECT id, state FROM diningTable", DiningTable.class);
        return diningTables;
    }

    // 查询餐桌对象
    public DiningTable getDiningTableById(int id) {
        return diningTableDAO.querySingle("SELECT id, state FROM diningTable WHERE id=?", DiningTable.class, id);
    }

    // 订餐
    public boolean orderDiningTable(int id, String orderName, String orderTel) {

        int update = diningTableDAO.update("UPDATE diningTable SET state='已经预定', orderName=?, orderTel=? WHERE id=?", orderName, orderTel, id);
        return update > 0;
    }

    // 修改餐桌状态
    public boolean updataDiningTableState(int id, String state) {
        int update = diningTableDAO.update("UPDATE diningTable SET state=? WHERE id=?", state, id);
        return update > 0;
    }

    // 修改餐桌状态为空闲
    public boolean updateDiningTableToFree(int id, String state) {
        int update = diningTableDAO.update("UPDATE diningTable SET state=?, orderName='', orderTel='' WHERE id=?", state, id);
        return update > 0;
    }

}
