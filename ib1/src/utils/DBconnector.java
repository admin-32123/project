package utils;

import java.sql.*;

public class DBconnector {
    private static final String DBDRIVER = "com.mysql.cj.jdbc.Driver"; // 驱动串
    private static final String DBURL = "jdbc:mysql://localhost:3306/ib_myself";// 连接URL
    private static final String DBUSER = "root"; // 用户名
    private static final String DBPASSWORD = "123456"; // 密码


    //获取连接
    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName(DBDRIVER);//加载驱动
            //获取连接
            conn = DriverManager.getConnection(DBURL, DBUSER, DBPASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("驱动加载异常");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("连接异常");
            e.printStackTrace();
        }
        return conn;
    }

    //关闭修改资源(Connection,PreparedStatement)
    public static void closeResource(Connection con, Statement st) {

        try {
            if (st != null) {
                st.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    //关闭查询资源()
    public static void closeResource(Connection con, Statement st, ResultSet rs) {
        try {
            if (st != null) {
                st.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

}
