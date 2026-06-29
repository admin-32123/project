package bus;

import utils.DBconnector;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;

public class Get_bus extends JFrame {
    private static final long serialVersionUID = 1L;

    Vector<Vector<Object>> all = new Vector<>();
    Vector<String> tablehead = new Vector<>();
    JScrollPane jsl = new JScrollPane();
    String sql = "";
    private JTable JT;

    public Get_bus() {
        // 设置窗口属性
        setTitle("车辆信息查询系统");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // 设置主面板
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(245, 250, 255));
        add(mainPanel);
        
        // 标题面板
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(70, 130, 180));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        JLabel titleLabel = new JLabel("车辆信息查询");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        
        // 信息面板（修正后的边框设置）
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        infoPanel.setBackground(new Color(230, 240, 255));
        
        // 正确设置复合边框的方法
        Border lineBorder = BorderFactory.createLineBorder(new Color(200, 220, 240));
        Border emptyBorder = BorderFactory.createEmptyBorder(15, 15, 15, 15);
        infoPanel.setBorder(BorderFactory.createCompoundBorder(lineBorder, emptyBorder));
        
        JLabel infoLabel = new JLabel("当前系统中共有车辆信息：");
        infoLabel.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        infoLabel.setForeground(new Color(50, 50, 50));
        infoPanel.add(infoLabel);
        
        JLabel countLabel = new JLabel("0");
        countLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
        countLabel.setForeground(new Color(220, 60, 60));
        infoPanel.add(countLabel);
        
        JLabel unitLabel = new JLabel("条记录");
        unitLabel.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        unitLabel.setForeground(new Color(50, 50, 50));
        infoPanel.add(unitLabel);
        
        mainPanel.add(infoPanel, BorderLayout.SOUTH);
        
        // 连接数据库获取数据
        loadBusData(countLabel);
        
        // 将表格放入滚动面板
        jsl.setViewportView(JT);
        jsl.setBorder(BorderFactory.createLineBorder(new Color(180, 200, 220)));
        jsl.getViewport().setBackground(Color.WHITE);
        mainPanel.add(jsl, BorderLayout.CENTER);
        
        // 添加窗口监听器
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
        
        setVisible(true);
    }
    
    private void loadBusData(JLabel countLabel) {
        sql = "select * from bus;";
        DBconnector conn = new DBconnector();
        Connection con = conn.getConnection();
        ResultSet rs = null;
        Statement stmt = null;
        int rowCount = 0;
        
        try {
            stmt = con.createStatement();
            rs = stmt.executeQuery(sql);

            tablehead.add("车辆编号");
            tablehead.add("车牌号");
            tablehead.add("车辆状态");
            tablehead.add("车型");
            tablehead.add("起运时间");

            while (rs.next()) {
                Vector<Object> vc = new Vector<>();
                vc.add(rs.getString("busCode"));
                vc.add(rs.getString("busLicense"));
                vc.add(rs.getString("busStatus"));
                vc.add(rs.getString("busType"));
                vc.add(rs.getString("startTime"));
                
                all.add(vc);
                rowCount++;
            }

            // 更新记录数
            countLabel.setText(String.valueOf(rowCount));
            
            // 创建表格模型
            DefaultTableModel model = new DefaultTableModel(all, tablehead);
            JT = new JTable(model);
            
            // 设置表格样式
            JT.setRowHeight(35);
            JT.setFont(new Font("微软雅黑", Font.PLAIN, 16));
            JT.setGridColor(new Color(220, 230, 240));
            JT.setSelectionBackground(new Color(70, 130, 180, 100));
            JT.setSelectionForeground(Color.BLACK);
            JT.setShowGrid(true);
            JT.setIntercellSpacing(new Dimension(0, 1));
            
            // 设置表头样式
            JTableHeader header = JT.getTableHeader();
            header.setFont(new Font("微软雅黑", Font.BOLD, 18));
            header.setBackground(new Color(70, 130, 180));
            header.setForeground(Color.WHITE);
            header.setPreferredSize(new Dimension(header.getWidth(), 40));
            
            // 设置单元格居中
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(JLabel.CENTER);
            for (int i = 0; i < JT.getColumnCount(); i++) {
                JT.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
            }
            
        } catch (SQLException e1) {
            e1.printStackTrace();
            JOptionPane.showMessageDialog(this, "数据库错误: " + e1.getMessage(), 
                    "数据加载失败", JOptionPane.ERROR_MESSAGE);
        } finally {
            DBconnector.closeResource(con, stmt, rs);
        }
    }

    public static void main(String[] args) {
        // 设置系统UI风格
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new Get_bus();
        });
    }
}