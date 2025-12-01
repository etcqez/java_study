package datasource;

import org.junit.Test;
import utils.JDBCUtils;

import java.sql.Connection;

public class ConQuestion {

    @Test
    public void testCon() {

        long startTime = System.currentTimeMillis();
        System.out.println("开始连接..");
        for (int i = 0; i < 5000; i++) {
            Connection connect = JDBCUtils.getConnect();
            JDBCUtils.close(null, null, connect);
        }
        long endTime = System.currentTimeMillis();
        System.out.println("传统方式5000次 耗时=" + (endTime - startTime)); // 传统方式5000次 耗时=4736
    }
}
