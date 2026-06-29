package station;

import utils.DBconnector;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Update_station extends JFrame implements ActionListener {

    private static final long SerialVersionUID = 1L;

    // 颜色定义
    private final Color BG_COLOR = new Color(245, 248, 250);
    private final Color HEADER_COLOR = new Color(70, 130, 180);
    private final Color BUTTON_COLOR1 = new Color(100, 149, 237); // 修改按钮
    private final Color BUTTON_COLOR2 = new Color(205, 92, 92);  // 重置按钮
    private final Color BUTTON_COLOR3 = new Color(46, 139, 87);  // 退出按钮
    private final Color FIELD_BORDER_COLOR = new Color(200, 200, 200);

    // 字体定义
    private final Font TITLE_FONT = new Font("微软雅黑", Font.BOLD, 24);
    private final Font LABEL_FONT = new Font("微软雅黑", Font.BOLD, 16);
    private final Font FIELD_FONT = new Font("微软雅黑", Font.PLAIN, 16);
    private final Font BUTTON_FONT = new Font("微软雅黑", Font.BOLD, 16);

    // 组件声明
    private JLabel JLstationCode = new JLabel("站点编号:");
    private JTextField JTstationCode = new JTextField();

    private JLabel JLstationName = new JLabel("站点名称:");
    private JTextField JTstationName = new JTextField();

    private JLabel JLlongitude = new JLabel("经度:");
    private JTextField JTlongitude = new JTextField();

    private JLabel JLlatitude = new JLabel("纬度:");
    private JTextField JTlatitude = new JTextField();

    private JLabel JLregion = new JLabel("地区:");
    private JTextField JTregion = new JTextField();

    private JLabel JLstreet = new JLabel("街道:");
    private JTextField JTstreet = new JTextField();

    private JButton JB1 = new JButton("修改");
    private JButton JB2 = new JButton("重置");
    private JButton JB3 = new JButton("退出");

    private String sql = "";

    public Update_station() {
        // 设置窗口
        this.setTitle("修改站点信息");
        this.setSize(700, 550);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.getContentPane().setBackground(BG_COLOR);

        // 主面板使用BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        // 创建标题面板
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(HEADER_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        headerPanel.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("修改站点信息");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(titleLabel);

        // 创建表单面板
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(BG_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // 设置文本框边框
        Border fieldBorder = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(FIELD_BORDER_COLOR),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        );

        // 添加各个字段
        addLabelFieldPair(formPanel, JLstationCode, JTstationCode, 0, fieldBorder);
        addLabelFieldPair(formPanel, JLstationName, JTstationName, 1, fieldBorder);

        // 经度和纬度特殊处理（同一行）
        JPanel locationPanel = new JPanel(new GridBagLayout());
        locationPanel.setBackground(BG_COLOR);
        
        GridBagConstraints locGbc = new GridBagConstraints();
        locGbc.insets = new Insets(0, 0, 0, 10);
        locGbc.anchor = GridBagConstraints.EAST;
        
        // 经度标签
        locGbc.gridx = 0;
        locGbc.gridy = 0;
        JLlongitude.setFont(LABEL_FONT);
        locationPanel.add(JLlongitude, locGbc);
        
        // 经度文本框
        locGbc.gridx = 1;
        locGbc.fill = GridBagConstraints.HORIZONTAL;
        locGbc.anchor = GridBagConstraints.WEST;
        JTlongitude.setFont(FIELD_FONT);
        JTlongitude.setBorder(fieldBorder);
        JTlongitude.setPreferredSize(new Dimension(150, 30));
        locationPanel.add(JTlongitude, locGbc);
        
        // 纬度标签
        locGbc.gridx = 2;
        locGbc.fill = GridBagConstraints.NONE;
        locGbc.anchor = GridBagConstraints.EAST;
        JLlatitude.setFont(LABEL_FONT);
        locationPanel.add(JLlatitude, locGbc);
        
        // 纬度文本框
        locGbc.gridx = 3;
        locGbc.fill = GridBagConstraints.HORIZONTAL;
        locGbc.anchor = GridBagConstraints.WEST;
        JTlatitude.setFont(FIELD_FONT);
        JTlatitude.setBorder(fieldBorder);
        JTlatitude.setPreferredSize(new Dimension(150, 30));
        locationPanel.add(JTlatitude, locGbc);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);
        formPanel.add(locationPanel, gbc);

        // 继续添加其他字段
        addLabelFieldPair(formPanel, JLregion, JTregion, 3, fieldBorder);
        addLabelFieldPair(formPanel, JLstreet, JTstreet, 4, fieldBorder);

        // 创建按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        buttonPanel.setBackground(BG_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // 创建按钮并添加到面板
        JB1 = createButton("修改", BUTTON_COLOR1);
        JB2 = createButton("重置", BUTTON_COLOR2);
        JB3 = createButton("退出", BUTTON_COLOR3);

        buttonPanel.add(JB1);
        buttonPanel.add(JB2);
        buttonPanel.add(JB3);

        // 添加事件监听
        JB1.addActionListener(this);
        JB2.addActionListener(this);
        JB3.addActionListener(this);

        // 添加组件到主窗口
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        this.add(mainPanel);
        this.setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    // 辅助方法：添加标签和文本框对
    private void addLabelFieldPair(JPanel panel, JLabel label, JTextField field, int gridy, Border border) {
        GridBagConstraints gbc = new GridBagConstraints();
        
        // 标签设置
        gbc.gridx = 0;
        gbc.gridy = gridy;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.insets = new Insets(5, 5, 5, 10);
        label.setFont(LABEL_FONT);
        panel.add(label, gbc);
        
        // 文本框设置
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 0, 5, 5);
        field.setFont(FIELD_FONT);
        field.setBorder(border);
        field.setPreferredSize(new Dimension(200, 30));
        panel.add(field, gbc);
    }

    // 辅助方法：创建美观的按钮
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(120, 40));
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

    // 按钮事件处理
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == JB1) {
            String stationCode = JTstationCode.getText().trim();
            
            if (stationCode.isEmpty()) {
                JOptionPane.showMessageDialog(this, "请输入站点编号", "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            try {
                station station = new station();
                station.setStationCode(stationCode);
                station.setStationName(JTstationName.getText().trim());
                station.setLongitude(Float.parseFloat(JTlongitude.getText().trim()));
                station.setLatitude(Float.parseFloat(JTlatitude.getText().trim()));
                station.setRegion(JTregion.getText().trim());
                station.setStreet(JTstreet.getText().trim());
                
                // 检查站点是否存在
                sql = "SELECT * FROM station WHERE stationCode = '" + station.getStationCode() + "'";
                
                DBconnector conn = new DBconnector();
                Connection con = conn.getConnection();
                Statement stmt = null;
                ResultSet rs = null;
                
                try {
                    stmt = con.createStatement();
                    rs = stmt.executeQuery(sql);
                    
                    if (rs.next()) {
                        // 更新站点信息
                        sql = "UPDATE station SET " +
                              "stationName = '" + station.getStationName() + "', " +
                              "longitude = " + station.getLongitude() + ", " +
                              "latitude = " + station.getLatitude() + ", " +
                              "region = '" + station.getRegion() + "', " +
                              "street = '" + station.getStreet() + "' " +
                              "WHERE stationCode = '" + station.getStationCode() + "'";
                        
                        int rowsAffected = stmt.executeUpdate(sql);
                        
                        if (rowsAffected > 0) {
                            JOptionPane.showMessageDialog(this, "站点信息更新成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(this, "站点信息更新失败", "错误", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "站点编号不存在: " + station.getStationCode(), "错误", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, 
                        "数据库错误: " + ex.getMessage(), 
                        "错误", 
                        JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                } finally {
                    DBconnector.closeResource(con, stmt, rs);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, 
                    "经度和纬度必须是有效的数字", 
                    "输入错误", 
                    JOptionPane.WARNING_MESSAGE);
            }
        } else if (e.getSource() == JB2) {
            // 重置所有字段
            JTstationCode.setText("");
            JTstationName.setText("");
            JTlongitude.setText("");
            JTlatitude.setText("");
            JTregion.setText("");
            JTstreet.setText("");
        } else if (e.getSource() == JB3) {
            this.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new Update_station();
        });
    }
}