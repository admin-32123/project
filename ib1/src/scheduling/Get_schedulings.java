package scheduling;

import utils.DBconnector;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;

public class Get_schedulings extends JFrame {
    private static final long serialVersionUID = 1L;

    // 创建标题与窗体
    private JLabel titleLabel = new JLabel("排班信息查询", JLabel.CENTER);
    private JScrollPane scrollPane;
    private JTable table;
    private JButton refreshButton = new JButton("刷新数据");
    private JButton closeButton = new JButton("关闭窗口");

    public Get_schedulings() {
        // 设置窗口
        this.setTitle("排班信息管理系统");
        this.setSize(900, 600);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.getContentPane().setBackground(new Color(240, 248, 255));
        
        // 设置布局
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(240, 248, 255));
        
        // 标题面板
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setOpaque(true);
        titleLabel.setBackground(new Color(70, 130, 180));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        add(titleLabel, BorderLayout.NORTH);
        
        // 主内容面板
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        contentPanel.setBackground(new Color(240, 248, 255));
        add(contentPanel, BorderLayout.CENTER);
        
        // 创建表格模型
        Vector<String> tableHead = new Vector<>();
        tableHead.add("排班编号");
        tableHead.add("线路编号");
        tableHead.add("车牌信息");
        tableHead.add("趟次");
        tableHead.add("每趟时间(分钟)");
        tableHead.add("司机ID");
        tableHead.add("始发时间");
        
        Vector<Vector<Object>> tableData = new Vector<>();
        
        // 创建表格
        table = new JTable(tableData, tableHead);
        table.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.setGridColor(new Color(200, 220, 240));
        table.setSelectionBackground(new Color(100, 149, 237));
        table.setSelectionForeground(Color.WHITE);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(true);
        table.setFillsViewportHeight(true);
        
        // 设置表头样式
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("微软雅黑", Font.BOLD, 16));
        header.setBackground(new Color(70, 130, 180));
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);
        
        // 设置表格内容居中
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
        // 添加表格到滚动面板
        scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
            new TitledBorder(BorderFactory.createLineBorder(new Color(100, 149, 237), 2), "排班信息列表"),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        scrollPane.setBackground(new Color(240, 248, 255));
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        
        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        buttonPanel.setBackground(new Color(240, 248, 255));
        
        // 设置按钮样式
        styleButton(refreshButton, new Color(70, 130, 180));
        styleButton(closeButton, new Color(150, 150, 150));
        
        // 添加按钮事件
        refreshButton.addActionListener(e -> loadSchedulingData());
        closeButton.addActionListener(e -> dispose());
        
        buttonPanel.add(refreshButton);
        buttonPanel.add(closeButton);
        
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // 加载数据
        loadSchedulingData();
        
        // 窗口关闭事件
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
        
        this.setVisible(true);
    }
    
    // 美化按钮
    private void styleButton(JButton button, Color bgColor) {
        button.setFont(new Font("微软雅黑", Font.BOLD, 16));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(140, 40));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createRaisedBevelBorder(),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
    }
    
    // 加载排班数据
    private void loadSchedulingData() {
        // 清空现有数据
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        
        // 数据库查询语句
        String sql = "SELECT * FROM scheduling";
        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            con = DBconnector.getConnection();
            stmt = con.createStatement();
            rs = stmt.executeQuery(sql);
            
            // 添加数据到表格模型
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getString("code"));
                row.add(rs.getString("lineCode"));
                row.add(rs.getString("busLinense"));
                row.add(rs.getString("tcNumber"));
                row.add(rs.getString("tcTime"));
                row.add(rs.getString("userCode"));
                row.add(rs.getString("startTime"));
                
                model.addRow(row);
            }
            
            // 更新表格
            table.setModel(model);
            
            // 设置列宽自适应
            table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
            
            // 显示数据统计
            JOptionPane.showMessageDialog(this, 
                "成功加载 " + model.getRowCount() + " 条排班记录", 
                "数据加载完成", 
                JOptionPane.INFORMATION_MESSAGE);
            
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
        // 设置更现代的UI风格
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // 使用SwingUtilities确保线程安全
        SwingUtilities.invokeLater(() -> {
            new Get_schedulings();
        });
    }
}