package scheduling;

import utils.DBconnector;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;

public class Get_scheduling extends JFrame implements ActionListener {
    private static final long serialVersionUID = 1L;

    // 存放所有信息
    private Vector all = new Vector();
    // 存储表头信息向量
    private Vector tablehead = new Vector();

    // 创建标题与窗体
    private JLabel JL = new JLabel("查询排班信息", JLabel.CENTER);
    private JScrollPane jsl = new JScrollPane();// 设置滚动面板
    
    // 查询类型标识
    private boolean isPersonalQuery = false;

    // 无参构造函数：查询所有排班信息
    public Get_scheduling() {
        initializeUI("查询所有排班信息", "SELECT * FROM scheduling");
    }
    
    // 有参构造函数：根据工号查询个人排班信息
    public Get_scheduling(String userCode) {
        isPersonalQuery = true;
        initializeUI("员工个人排班信息查询", 
                     "SELECT * FROM scheduling WHERE userCode = '" + userCode + "'");
    }

    private void initializeUI(String title, String sql) {
        // 初始化表头
        tablehead.add("排班编号");
        tablehead.add("线路编号");
        tablehead.add("车辆信息");
        tablehead.add("趟次");
        tablehead.add("每趟时间");
        tablehead.add("司机ID");
        tablehead.add("始发时间");

        // 数据库查询
        DBconnector conn = new DBconnector();
        Connection con = null;
        ResultSet rs = null;
        Statement stmt = null;
        
        try {
            con = conn.getConnection();
            stmt = con.createStatement();
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                // 建立对象
                scheduling scheduling = new scheduling();

                scheduling.setCode(rs.getString("code"));
                scheduling.setLineCode(rs.getString("lineCode"));
                scheduling.setBusLinense(rs.getString("busLinense"));
                scheduling.setTcNumber(rs.getString("tcNumber"));
                scheduling.setTcTime(rs.getString("tcTime"));
                scheduling.setUserCode(rs.getString("userCode"));
                scheduling.setStartTime(rs.getString("startTime"));

                Vector vc = new Vector();

                vc.add(scheduling.getCode());
                vc.add(scheduling.getLineCode());
                vc.add(scheduling.getBusLinense());
                vc.add(scheduling.getTcNumber());
                vc.add(scheduling.getTcTime());
                vc.add(scheduling.getUserCode());
                vc.add(scheduling.getStartTime());

                // 全部放入all集合中
                all.add(vc);
            }

            // 创建表格
            JTable JT = new JTable(all, tablehead);
            JT.setRowHeight(20); // 设置表格行高
            JT.setEnabled(false); // 设置表格不可编辑
            jsl.setViewportView(JT); // 显示在滚动面板

            // 设置窗口
            this.add(jsl, BorderLayout.CENTER);
            this.setTitle(title);
            this.setSize(700, 450);
            this.setLocationRelativeTo(null);
            this.setVisible(true);

            // 如果是个人查询且结果为空，显示提示
            if (isPersonalQuery && all.isEmpty()) {
                JOptionPane.showMessageDialog(this, "未找到您的排班信息", "查询结果", 
                                              JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (SQLException e1) {
            e1.printStackTrace();
            JOptionPane.showMessageDialog(this, "数据库错误: " + e1.getMessage(), 
                                          "错误", JOptionPane.ERROR_MESSAGE);
        } finally {
            DBconnector.closeResource(con, stmt, rs);
        }

        // 设置窗口监听器
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // 可添加按钮事件处理逻辑
    }

    public static void main(String[] args) {
        // 测试：查询所有排班信息
        SwingUtilities.invokeLater(() -> new Get_scheduling());
        
        // 测试：查询特定员工排班信息
        // SwingUtilities.invokeLater(() -> new Get_scheduling("员工工号"));
    }
}
