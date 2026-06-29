package bus;

import utils.DBconnector;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Update_bus extends JFrame implements ActionListener {

    private static final long SerialVersionUID = 1L;

    // 组件声明
    private JTextField JTbusCode, JTbusLicense, JTbusType, JTstartTime;
    private JRadioButton JRB1, JRB2;
    private JButton JB1, JB2, JB3;

    public Update_bus() {
        // 设置窗口属性
        setTitle("车辆信息更新系统");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // 设置主面板
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(245, 250, 255));
        add(mainPanel);
        
        // 标题面板
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(70, 130, 180));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        JLabel titleLabel = new JLabel("更新车辆信息");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        
        // 表单面板 - 使用GridLayout改进布局
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 25, 25));
        formPanel.setBackground(new Color(245, 250, 255));
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(100, 149, 237), 2), 
                "车辆详细信息",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("微软雅黑", Font.BOLD, 20),
                new Color(25, 25, 112)
            ),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));
        
        // 第一行：车辆编号
        JPanel codePanel = createInputPanel("车辆编号:", JTbusCode = new JTextField(15));
        formPanel.add(codePanel);
        
        // 第一行：车牌号
        JPanel licensePanel = createInputPanel("车牌号:", JTbusLicense = new JTextField(15));
        formPanel.add(licensePanel);
        
        // 第二行：车辆状态
        JPanel statusPanel = new JPanel(new BorderLayout(10, 0));
        statusPanel.setBackground(new Color(245, 250, 255));
        
        JLabel statusLabel = new JLabel("车辆状态:");
        statusLabel.setFont(new Font("微软雅黑", Font.BOLD, 20));
        statusPanel.add(statusLabel, BorderLayout.WEST);
        
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        radioPanel.setBackground(new Color(245, 250, 255));
        
        ButtonGroup BG = new ButtonGroup();
        JRB1 = new JRadioButton("开启");
        JRB2 = new JRadioButton("关闭");
        JRB1.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        JRB2.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        JRB1.setBackground(new Color(245, 250, 255));
        JRB2.setBackground(new Color(245, 250, 255));
        BG.add(JRB1);
        BG.add(JRB2);
        radioPanel.add(JRB1);
        radioPanel.add(JRB2);
        statusPanel.add(radioPanel, BorderLayout.CENTER);
        formPanel.add(statusPanel);
        
        // 第二行：车型
        JPanel typePanel = createInputPanel("车   型:", JTbusType = new JTextField(15));
        formPanel.add(typePanel);
        
        // 第三行：起运时间（跨两列）
        JPanel timePanel = new JPanel(new BorderLayout(10, 0));
        timePanel.setBackground(new Color(245, 250, 255));
        
        JLabel timeLabel = new JLabel("起运时间:");
        timeLabel.setFont(new Font("微软雅黑", Font.BOLD, 20));
        timePanel.add(timeLabel, BorderLayout.WEST);
        
        JTstartTime = new JTextField(15);
        JTstartTime.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        JTstartTime.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 149, 237)),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        timePanel.add(JTstartTime, BorderLayout.CENTER);
        formPanel.add(timePanel);
        
        // 第四行：提示信息（跨两列）
        JPanel hintPanel = new JPanel();
        hintPanel.setBackground(new Color(245, 250, 255));
        JLabel hintLabel = new JLabel("提示：请先输入车辆编号，然后修改其他信息");
        hintLabel.setFont(new Font("微软雅黑", Font.ITALIC, 16));
        hintLabel.setForeground(new Color(200, 0, 0));
        hintPanel.add(hintLabel);
        formPanel.add(hintPanel);
        
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 20));
        buttonPanel.setBackground(new Color(245, 250, 255));
        
        // 创建按钮
        JB1 = createStyledButton("更新信息", new Color(70, 130, 180));
        JB2 = createStyledButton("重置表单", new Color(100, 149, 237));
        JB3 = createStyledButton("退出系统", new Color(150, 150, 150));
        
        // 添加事件监听
        JB1.addActionListener(this);
        JB2.addActionListener(this);
        JB3.addActionListener(this);
        
        buttonPanel.add(JB1);
        buttonPanel.add(JB2);
        buttonPanel.add(JB3);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // 添加窗口监听器
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
        
        setVisible(true);
    }
    
    // 创建统一风格的输入面板
    private JPanel createInputPanel(String labelText, JTextField textField) {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setBackground(new Color(245, 250, 255));
        
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("微软雅黑", Font.BOLD, 20));
        panel.add(label, BorderLayout.WEST);
        
        textField.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 149, 237)),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        panel.add(textField, BorderLayout.CENTER);
        
        return panel;
    }
    
    // 创建带样式的按钮
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("微软雅黑", Font.BOLD, 20));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(bgColor.darker(), 1),
            BorderFactory.createEmptyBorder(8, 25, 8, 25)
        ));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(180, 45));
        
        // 添加鼠标悬停效果
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }

    // 按钮事件
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == JB1) {
            bus bus = new bus();//实例化对象
            bus.setBusCode(JTbusCode.getText());
            bus.setBusLicense(JTbusLicense.getText());

            // 设置车辆状态
            if (JRB1.isSelected()) {
                bus.setBusStatus("开启");
            } else if (JRB2.isSelected()) {
                bus.setBusStatus("关闭");
            } else {
                JOptionPane.showMessageDialog(this, "请选择车辆状态", 
                        "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }

            bus.setBusType(JTbusType.getText());
            bus.setStartTime(JTstartTime.getText());

            // 验证车辆编号是否为空
            if (bus.getBusCode().isEmpty()) {
                JOptionPane.showMessageDialog(this, "车辆编号不能为空", 
                        "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // 验证车牌号是否为空
            if (bus.getBusLicense().isEmpty()) {
                JOptionPane.showMessageDialog(this, "车牌号不能为空", 
                        "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 数据库查询语句
            String sql = "select * from bus where busCode=" + bus.getBusCode();
            //连接数据库
            DBconnector conn = new DBconnector();
            Connection con = conn.getConnection();
            Statement stmt = null;
            ResultSet rs = null;
            try {
                stmt = con.createStatement();
                rs = stmt.executeQuery(sql);
                if (rs.next()) {
                    sql = "update bus set busLicense='" + bus.getBusLicense() + 
                          "',busStatus='" + bus.getBusStatus() + 
                          "',busType='" + bus.getBusType() + 
                          "',startTime='" + bus.getStartTime() + 
                          "' where busCode=" + bus.getBusCode();

                    int n = stmt.executeUpdate(sql);
                    if (n > 0) {
                        JOptionPane.showMessageDialog(this, "车辆信息更新成功！", 
                                "操作成功", JOptionPane.INFORMATION_MESSAGE);
                        // 重置表单
                        JTbusCode.setText("");
                        JTbusLicense.setText("");
                        JTbusType.setText("");
                        JTstartTime.setText("");
                        JRB1.setSelected(false);
                        JRB2.setSelected(false);
                        JTbusCode.requestFocus();
                    } else {
                        JOptionPane.showMessageDialog(this, "更新操作未完成", 
                                "操作失败", JOptionPane.ERROR_MESSAGE);
                    }

                } else {
                    JOptionPane.showMessageDialog(this, "车辆编号不存在", 
                            "查找失败", JOptionPane.WARNING_MESSAGE);
                }
            } catch (SQLException e1) {
                JOptionPane.showMessageDialog(this, "数据库错误: " + e1.getMessage(), 
                        "操作失败", JOptionPane.ERROR_MESSAGE);
                e1.printStackTrace();
            } finally {
                //关闭资源
                DBconnector.closeResource(con, stmt, rs);
            }
        } else if (e.getSource() == JB2) {
            // 重置表单
            JTbusCode.setText("");
            JTbusLicense.setText("");
            JTbusType.setText("");
            JTstartTime.setText("");
            JRB1.setSelected(false);
            JRB2.setSelected(false);
            JTbusCode.requestFocus();
        } else if (e.getSource() == JB3) {
            this.dispose();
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
            new Update_bus();
        });
    }
}