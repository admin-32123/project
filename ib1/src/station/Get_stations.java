package station;

import utils.DBconnector;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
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

public class Get_stations extends JFrame {
    private static final long serialVersionUID = 1L;

    // 颜色定义
    private final Color BG_COLOR = new Color(245, 248, 250);
    private final Color HEADER_COLOR = new Color(70, 130, 180);
    private final Color TABLE_HEADER_COLOR = new Color(50, 100, 150);
    private final Color TABLE_ROW_COLOR = new Color(240, 248, 255);
    private final Color TABLE_ALT_ROW_COLOR = new Color(225, 239, 250);
    
    // 字体定义
    private final Font TITLE_FONT = new Font("微软雅黑", Font.BOLD, 24);
    private final Font HEADER_FONT = new Font("微软雅黑", Font.BOLD, 16);
    private final Font TABLE_FONT = new Font("微软雅黑", Font.PLAIN, 14);
    private final Font BUTTON_FONT = new Font("微软雅黑", Font.BOLD, 14);
    
    private JTable stationTable;
    private JScrollPane scrollPane;
    private JButton refreshButton;
    private JButton closeButton;
    
    private String sql = "select * from station;";

    public Get_stations() {
        // 设置窗口
        this.setTitle("站点信息查询");
        this.setSize(900, 600);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.getContentPane().setBackground(BG_COLOR);
        this.setLayout(new BorderLayout());
        
        // 创建主面板
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // 创建标题面板
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(HEADER_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JLabel titleLabel = new JLabel("所有站点信息");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.WEST);
        
        // 添加统计信息标签
        JLabel countLabel = new JLabel("共加载 0 条记录");
        countLabel.setFont(new Font("微软雅黑", Font.BOLD, 14));
        countLabel.setForeground(new Color(255, 255, 200));
        headerPanel.add(countLabel, BorderLayout.EAST);
        
        // 创建按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        buttonPanel.setBackground(HEADER_COLOR);
        
        refreshButton = createButton("刷新数据", new Color(100, 149, 237));
        closeButton = createButton("关闭窗口", new Color(205, 92, 92));
        
        buttonPanel.add(refreshButton);
        buttonPanel.add(closeButton);
        headerPanel.add(buttonPanel, BorderLayout.CENTER);
        
        // 创建表格面板
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        tablePanel.setBackground(Color.WHITE);
        
        // 初始化表格
        initializeTable();
        
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        // 添加组件到主面板
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        
        this.add(mainPanel);
        this.setVisible(true);
        
        // 添加事件监听
        refreshButton.addActionListener(e -> refreshData());
        closeButton.addActionListener(e -> dispose());
        
        // 初始加载数据
        loadStationData();
        
        // 更新统计信息
        countLabel.setText("共加载 " + stationTable.getRowCount() + " 条记录");
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }
    
    private void initializeTable() {
        // 创建表头
        String[] columns = {"站点编号", "站点名称", "经度", "纬度", "地区", "街道"};
        
        // 创建空模型
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // 所有单元格不可编辑
            }
        };
        
        stationTable = new JTable(model);
        stationTable.setFont(TABLE_FONT);
        stationTable.setRowHeight(30);
        stationTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        stationTable.setShowGrid(false);
        stationTable.setIntercellSpacing(new Dimension(0, 0));
        
        // 设置表头样式
        JTableHeader header = stationTable.getTableHeader();
        header.setFont(HEADER_FONT);
        header.setBackground(TABLE_HEADER_COLOR);
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);
        
        // 设置表格渲染器
        stationTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, 
                        isSelected, hasFocus, row, column);
                
                // 设置交替行颜色
                if (row % 2 == 0) {
                    c.setBackground(TABLE_ROW_COLOR);
                } else {
                    c.setBackground(TABLE_ALT_ROW_COLOR);
                }
                
                // 设置选中行样式
                if (isSelected) {
                    c.setBackground(new Color(255, 215, 0));
                }
                
                // 设置居中对齐
                setHorizontalAlignment(SwingConstants.CENTER);
                setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
                
                return c;
            }
        });
        
        scrollPane = new JScrollPane(stationTable);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
    }
    
    private void loadStationData() {
        DefaultTableModel model = (DefaultTableModel) stationTable.getModel();
        model.setRowCount(0); // 清空表格
        
        DBconnector conn = new DBconnector();
        Connection con = conn.getConnection();
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            stmt = con.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Object[] rowData = {
                    rs.getString("stationCode"),
                    rs.getString("stationName"),
                    rs.getFloat("longitude"),
                    rs.getFloat("latitude"),
                    rs.getString("region"),
                    rs.getString("street")
                };
                model.addRow(rowData);
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                    "数据库错误: " + e.getMessage(), 
                    "错误", 
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } finally {
            DBconnector.closeResource(con, stmt, rs);
        }
    }
    
    private void refreshData() {
        loadStationData();
        JOptionPane.showMessageDialog(this, "数据已刷新", "刷新成功", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createRaisedBevelBorder(),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // 添加悬停效果
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new Get_stations();
        });
    }
}