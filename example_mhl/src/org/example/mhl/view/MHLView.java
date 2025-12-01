package org.example.mhl.view;

import org.example.mhl.dao.DiningTableDAO;
import org.example.mhl.domain.*;
import org.example.mhl.service.BillService;
import org.example.mhl.service.DiningTableService;
import org.example.mhl.service.EmployeeService;
import org.example.mhl.service.MenuService;
import org.example.mhl.utils.Utility;

import java.util.List;

public class MHLView {

    private boolean loop = true;
    private String key = "";
    private EmployeeService employeeService = new EmployeeService();
    private DiningTableService diningTableService = new DiningTableService();
    private MenuService menuService = new MenuService();
    private BillService billService = new BillService();

    public static void main(String[] args) {
        new MHLView().mainView();
    }

    public void mainView() {

        while (loop) {
            System.out.println("=============满汉楼===========");
            System.out.println("\t\t 1 登录满汉楼");
            System.out.println("\t\t 2 退出满汉楼");
            System.out.print("请输入你的选择：");
            key = Utility.readString(1);
            switch (key) {
                case "1":
                    System.out.print("请输入员工号：");
                    String empId = Utility.readString(50);
                    System.out.print("请输入密码：");
                    String pwd = Utility.readString(50);

                    Employee employee = employeeService.getEmploeeByIdAndPwd(empId, pwd);
                    if (employee != null) {
                        System.out.println("===============登录成功(" + employee.getName() + ")===============");
                        // 显示二级菜单
                        while (loop) {
                            System.out.println("=============满汉楼(二级菜单)===========");
                            System.out.println("\t\t 1 显示餐桌状态");
                            System.out.println("\t\t 2 预定餐桌");
                            System.out.println("\t\t 3 显示所有菜品");
                            System.out.println("\t\t 4 点餐服务");
                            System.out.println("\t\t 5 查看账单");
                            System.out.println("\t\t 6 结账");
                            System.out.println("\t\t 9 退出满汉楼");
                            System.out.print("请输入你的选择：");
                            key = Utility.readString(1);

                            switch (key) {
                                case "1":
                                    listDiningTable();
                                    break;
                                case "2":
                                    orderDiningTable();
                                    break;
                                case "3":
                                    listMenu();
                                    break;
                                case "4":
                                    orderMenu();
                                    break;
                                case "5":
                                    listBill();
                                    break;
                                case "6":
                                    payBill();
                                    break;
                                case "9":
                                    loop = false;
                                    break;
                                default:
                                    System.out.println("你输入有误，请重新输入：");
                                    break;
                            }
                        }
                    } else {
                        System.out.println("===============登录失败===============");
                    }
                    break;
                case "2":
                    loop = false;
                    break;
                default:
                    System.out.println("你输入有误，请重新输入：");
            }
        }
        System.out.println("退出满汉楼");
    }

    private void listDiningTable() {
        List<DiningTable> list = diningTableService.list();

        System.out.println("\n餐桌编号\t\t餐桌状态");
        for (DiningTable diningTable : list) {
            System.out.println(diningTable);
        }
        System.out.println();
    }

    private void orderDiningTable() {
        System.out.print("请选择要预定的餐桌编号(-1 退出)：");
        int orderId = Utility.readInt();
        if (orderId == -1) {
            System.out.println("\t\t 取消预定餐桌");
            return;
        }
        //该方法得到的是 Y 或者 N
        char key = Utility.readConfirmSelection();
        if (key == 'Y') {
            DiningTable diningTable = diningTableService.getDiningTableById(orderId);
            if (diningTable == null) {
                System.out.println("预订的餐桌不存在");
                return;
            }
            if (!("空".equals(diningTable.getState()))) {
                System.out.println("\t\t 该餐桌已经预定或或者就餐中");
                return;
            }
            System.out.print("预定人的名字：");
            String orderName = Utility.readString(50);
            System.out.print("预定人的电话：");
            String orderTel = Utility.readString(50);

            boolean b = diningTableService.orderDiningTable(orderId, orderName, orderTel);
            if (b) {
                System.out.println("\t\t 预订餐桌成功");
            } else {
                System.out.println("\t\t 预订餐桌失败");
            }
        } else {
            System.out.println("\t\t 取消预定");
        }
    }

    // 显示所有菜品
    public void listMenu() {
        List<Menu> list = menuService.list();
        System.out.println("\n菜品编号\t\t菜品名称\t\t类别\t\t价格");
        for (Menu menu : list) {
            System.out.println(menu);
        }
        System.out.println();
    }

    public void orderMenu() {
        System.out.print("请输入点餐的桌号(-1退出)：");
        int orderDiningTableId = Utility.readInt();
        if (orderDiningTableId == -1) {
            System.out.println("\t\t 取消点餐");
            return;
        }
        System.out.print("请输入点餐的菜品编号(-1退出)：");
        int orderMenuId = Utility.readInt();
        if (orderMenuId == -1) {
            System.out.println("\t\t 取消点餐");
            return;
        }
        System.out.print("请输入点餐的菜品数量(-1退出)：");
        int orderNums = Utility.readInt();
        if (orderNums == -1) {
            System.out.println("\t\t 取消点餐");
            return;
        }

        // 验证
        DiningTable diningTable = diningTableService.getDiningTableById(orderDiningTableId);
        if (diningTable == null) {
            System.out.println("\t\t 餐桌号不存在");
            return;
        }
        Menu menu = menuService.getMenuById(orderMenuId);
        if (menu == null) {
            System.out.println("\t\t 菜品号不存在");
            return;
        }

        // 点餐
        if (billService.orderMenu(orderMenuId, orderNums, orderDiningTableId)) {
            System.out.println("\t\t 点餐成功");
        } else {
            System.out.println("\t\t 点餐失败");
        }
    }

    public void listBill() {
        List<MultiTableBean> multiTableBeans = billService.list2();
        System.out.println("\n编号\t\t菜品号\t\t菜品量\t\t金额\t\t桌号\t\t日期\t\t\t\t\t\t\t状态\t\t菜品名");
        for (MultiTableBean bill : multiTableBeans) {
            System.out.println(bill);
        }
        System.out.println();
    }

    public void payBill() {
        System.out.println("\t\t 结账服务");
        System.out.print("请选择要结账的餐桌编号(-1退出)：");
        int diningTableId = Utility.readInt();
        if (diningTableId == -1) {
            System.out.println("\t\t 取消结账");
            return;
        }

        // 验证餐桌是否存在
        DiningTable diningTable = diningTableService.getDiningTableById(diningTableId);
        if (diningTable == null) {
            System.out.println("\t\t 结账的餐桌不存在");
            return;
        }

        // 验证餐桌是否有需要结账的账单
        if (!billService.hasPayBillByDiningTableId(diningTableId)) {
            System.out.println("\t\t 该餐位没有未结账账单");
            return;
        }
        System.out.print("结账方式(现金/支付宝/微信)(回车表示退出)：");
        // 如果回车就是返回 ""
        String payMode = Utility.readString(20, "");
        if ("".equals(payMode)) {
            System.out.println("\t\t 取消结账");
            return;
        }
        char key = Utility.readConfirmSelection();
        if (key == 'Y') {
            if (billService.payBill(diningTableId, payMode)) {
                System.out.println("\t\t 完成结账");
            } else {
                System.out.println("\t\t 结账失败");
            }
        } else {
            System.out.println("\t\t 取消结账");
        }

    }
}
