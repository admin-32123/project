package bus;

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

public class Add_bus extends JDialog implements ActionListener {
    private static final long SerialVersionUID = 1L;

    // 颜色定义
    private static final Color PRIMARY_COLOR = new Color(0, 102, 204); // 主色调
    private static final Color SECONDARY_COLOR = new Color(245, 248, 251); // 背景色
    private static final Color ACCENT_COLOR = new Color(0, 153, 255); // 强调色
    private static final Color BUTTON_COLOR = new Color(70, 130, 180); // 按钮颜色
    
    // 组件
    JLabel JLbusCode = new JLabel("车辆编号:");
    JTextField JTbusCode = new JTextField();
    
    JLabel JLbusLicense = new JLabel("车牌号:");
    JTextField JTbusLicense = new JTextField();
    
    JLabel JLbusStatus = new JLabel("车辆状态:");
    JPanel statusPanel = new JPanel();
    ButtonGroup BG = new ButtonGroup();
    JRadioButton JRB1 = new JRadioButton("启用");
    JRadioButton JRB2 = new JRadioButton("停用");
    
    JLabel JLbusType = new JLabel("车型:");
    JTextField JTbusType = new JTextField();
    
    JLabel JLstartTime = new JLabel("起运时间:");
    JTextField JTstartTime = new JTextField();
    
    // 按钮
    JButton JB1 = new JButton("添加");
    JButton JB2 = new JButton("重置");
    JButton JB3 = new JButton("退出");
    
    // 连接数据
    String sql = "";
    
    public Add_bus() {
        // 设置对话框为模态
        super((JFrame) null, "添加车辆信息", true);
        
        // 主面板
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(SECONDARY_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        this.add(mainPanel);
        
        // 标题面板
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(SECONDARY_COLOR);
        JLabel titleLabel = new JLabel("添加车辆信息");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_COLOR);
        titlePanel.add(titleLabel);
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        
        // 表单面板
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 15, 20));
        formPanel.setBackground(SECONDARY_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        
        // 设置组件样式
        Font labelFont = new Font("微软雅黑", Font.BOLD, 18);
        Font fieldFont = new Font("微软雅黑", Font.PLAIN, 16);
        
        // 车辆编号
        JLbusCode.setFont(labelFont);
        JLbusCode.setForeground(Color.DARK_GRAY);
        formPanel.add(JLbusCode);
        
        JTbusCode.setFont(fieldFont);
        JTbusCode.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        formPanel.add(JTbusCode);
        
        // 车牌号
        JLbusLicense.setFont(labelFont);
        JLbusLicense.setForeground(Color.DARK_GRAY);
        formPanel.add(JLbusLicense);
        
        JTbusLicense.setFont(fieldFont);
        JTbusLicense.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        formPanel.add(JTbusLicense);
        
        // 车辆状态
        JLbusStatus.setFont(labelFont);
        JLbusStatus.setForeground(Color.DARK_GRAY);
        formPanel.add(JLbusStatus);
        
        statusPanel.setBackground(SECONDARY_COLOR);
        statusPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 0));
        JRB1.setFont(fieldFont);
        JRB1.setSelected(true);
        JRB1.setOpaque(false);
        JRB2.setFont(fieldFont);
        JRB2.setOpaque(false);
        BG.add(JRB1);
        BG.add(JRB2);
        statusPanel.add(JRB1);
        statusPanel.add(JRB2);
        formPanel.add(statusPanel);
        
        // 车型
        JLbusType.setFont(labelFont);
        JLbusType.setForeground(Color.DARK_GRAY);
        formPanel.add(JLbusType);
        
        JTbusType.setFont(fieldFont);
        JTbusType.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        formPanel.add(JTbusType);
        
        // 起运时间
        JLstartTime.setFont(labelFont);
        JLstartTime.setForeground(Color.DARK_GRAY);
        formPanel.add(JLstartTime);
        
        JTstartTime.setFont(fieldFont);
        JTstartTime.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        formPanel.add(JTstartTime);
        
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        buttonPanel.setBackground(SECONDARY_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        // 设置按钮样式
        Font buttonFont = new Font("微软雅黑", Font.BOLD, 16);
        Dimension buttonSize = new Dimension(120, 40);
        
        JB1.setFont(buttonFont);
        JB1.setPreferredSize(buttonSize);
        JB1.setBackground(BUTTON_COLOR);
        JB1.setForeground(Color.WHITE);
        JB1.setFocusPainted(false);
        JB1.setBorderPainted(false);
        JB1.setOpaque(true);
        JB1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                JB1.setBackground(ACCENT_COLOR);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                JB1.setBackground(BUTTON_COLOR);
            }
        });
        buttonPanel.add(JB1);
        
        JB2.setFont(buttonFont);
        JB2.setPreferredSize(buttonSize);
        JB2.setBackground(new Color(120, 120, 120));
        JB2.setForeground(Color.WHITE);
        JB2.setFocusPainted(false);
        JB2.setBorderPainted(false);
        JB2.setOpaque(true);
        JB2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                JB2.setBackground(new Color(150, 150, 150));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                JB2.setBackground(new Color(120, 120, 120));
            }
        });
        buttonPanel.add(JB2);
        
        JB3.setFont(buttonFont);
        JB3.setPreferredSize(buttonSize);
        JB3.setBackground(new Color(180, 70, 70));
        JB3.setForeground(Color.WHITE);
        JB3.setFocusPainted(false);
        JB3.setBorderPainted(false);
        JB3.setOpaque(true);
        JB3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                JB3.setBackground(new Color(200, 90, 90));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                JB3.setBackground(new Color(180, 70, 70));
            }
        });
        buttonPanel.add(JB3);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // 添加事件监听
        JB1.addActionListener(this);
        JB2.addActionListener(this);
        JB3.addActionListener(this);
        
        // 窗口设置
        this.setSize(600, 500);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        this.setVisible(true);
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }
    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == JB1) {
            bus bus = new bus();
            bus.setBusCode(JTbusCode.getText());
            bus.setBusLicense(JTbusLicense.getText());
            
            // 修正车辆状态逻辑
            bus.setBusStatus(JRB1.isSelected() ? "启用" : "停用");
            
            bus.setBusType(JTbusType.getText());
            bus.setStartTime(JTstartTime.getText());
            
            sql = "select * from bus where busCode='" + bus.getBusCode() + "'";
            Connection con = null;
            Statement stmt = null;
            ResultSet rs = null;
            
            try {
                con = DBconnector.getConnection();
                stmt = con.createStatement();
                rs = stmt.executeQuery(sql);
                
                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "该车辆编号已经存在", "错误", JOptionPane.ERROR_MESSAGE);
                } else {
                    sql = "insert into bus(busCode,busLicense,busStatus,busType,startTime) " +
                          "values('" + bus.getBusCode() + "','" + bus.getBusLicense() + "','" + 
                          bus.getBusStatus() + "','" + bus.getBusType() + "','" + bus.getStartTime() + "');";
                    
                    int i = stmt.executeUpdate(sql);
                    if (i > 0) {
                        JOptionPane.showMessageDialog(this, "车辆信息添加成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                        resetForm();
                    } else {
                        JOptionPane.showMessageDialog(this, "添加失败", "错误", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (SQLException e1) {
                JOptionPane.showMessageDialog(this, "数据库错误: " + e1.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
                e1.printStackTrace();
            } finally {
                DBconnector.closeResource(con, stmt, rs);
            }
        } else if (e.getSource() == JB2) {
            resetForm();
        } else if (e.getSource() == JB3) {
            this.dispose();
        }
    }
    
    // 重置表单
    private void resetForm() {
        JTbusCode.setText("");
        JTbusLicense.setText("");
        JRB1.setSelected(true);
        JTbusType.setText("");
        JTstartTime.setText("");
        JTbusCode.requestFocus(); // 将焦点设置回第一个输入框
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            new Add_bus();
        });
    }
}