package line;

import utils.DBconnector;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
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

public class Get_line extends JFrame {
    private static final long serialVersionUID = 1L;

    public Get_line() {
        // 窗口设置
        this.setTitle("线路信息查询");
        this.setSize(900, 600);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(new BorderLayout(10, 20));
        getContentPane().setBackground(new Color(245, 249, 252));

        // 标题面板
        JPanel titlePanel = new JPanel();
        titlePanel.setBorder(new EmptyBorder(15, 0, 15, 0));
        titlePanel.setBackground(new Color(245, 249, 252));
        
        JLabel titleLabel = new JLabel("线路信息查询");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 28));
        titleLabel.setForeground(new Color(0, 102, 204));
        titlePanel.add(titleLabel);
        this.add(titlePanel, BorderLayout.NORTH);

        // 创建表格模型和表格
        DefaultTableModel tableModel = new DefaultTableModel();
        JTable table = new JTable(tableModel);
        table.setRowHeight(35);
        table.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        table.setSelectionBackground(new Color(200, 230, 255));
        table.setGridColor(new Color(220, 220, 220));
        table.setShowGrid(true);
        table.setIntercellSpacing(new Dimension(0, 1));
        
        // 设置表头样式
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("微软雅黑", Font.BOLD, 16));
        header.setBackground(new Color(70, 130, 180));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 40));
        header.setReorderingAllowed(false);
        
        // 设置表格内容居中
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
        // 添加表头
        tableModel.addColumn("线路编号");
        tableModel.addColumn("线路名称");
        tableModel.addColumn("线路状态");
        tableModel.addColumn("开线时间");
        tableModel.addColumn("线路方向");
        tableModel.addColumn("起始站点");
        tableModel.addColumn("结束站点");

        // 滚动面板
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);
        this.add(scrollPane, BorderLayout.CENTER);
        
        // 状态栏面板
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        statusPanel.setBackground(new Color(245, 249, 252));
        statusPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 15, 0));
        
        JLabel statusLabel = new JLabel("共加载 0 条记录");
        statusLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        statusLabel.setForeground(new Color(100, 100, 100));
        statusPanel.add(statusLabel);
        this.add(statusPanel, BorderLayout.SOUTH);

        // 连接数据库并加载数据
        loadLineData(tableModel, statusLabel);

        // 窗口关闭事件
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        this.setVisible(true);
    }

    private void loadLineData(DefaultTableModel tableModel, JLabel statusLabel) {
        String sql = "SELECT * FROM line";
        DBconnector conn = new DBconnector();
        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            con = conn.getConnection();
            stmt = con.createStatement();
            rs = stmt.executeQuery(sql);
            
            int rowCount = 0;
            while (rs.next()) {
                rowCount++;
                tableModel.addRow(new Object[]{
                    rs.getString("lineCode"),
                    rs.getString("lineName"),
                    rs.getString("status"),
                    rs.getString("startLineTime"),
                    rs.getString("direction"),
                    rs.getString("startStation"),
                    rs.getString("endStation")
                });
            }
            statusLabel.setText("共加载 " + rowCount + " 条记录");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "数据库错误: " + e.getMessage(), 
                "数据加载失败", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } finally {
            DBconnector.closeResource(con, stmt, rs);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new Get_line();
        });
    }
}