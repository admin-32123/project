package scheduling;

import utils.DBconnector;
import line.line;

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

public class Update_scheduling extends JFrame implements ActionListener {

    private static final long SerialVersionUID = 1L;

    // 组件声明
    private JTextField JTcode, JTlineCode, JTbusLinense, JTtcNumber, JTtcTime, JTuserCode, JTstartTime;
    private JButton JB1, JB2, JB3;

    public Update_scheduling() {
        // 设置窗口属性
        setTitle("排班信息管理系统");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // 设置主面板
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(245, 250, 255));
        add(mainPanel);
        
        // 标题面板
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(70, 130, 180)); // 钢蓝色
        titlePanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        JLabel titleLabel = new JLabel("更新排班信息");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        
        // 表单面板
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 20, 25));
        formPanel.setBackground(new Color(245, 250, 255));
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(100, 149, 237), 2), 
                "排班详细信息",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("微软雅黑", Font.BOLD, 20),
                new Color(25, 25, 112)
            ),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));
        
        // 排班编号
        formPanel.add(createInputPanel("排班编号:", JTcode = new JTextField()));
        
        // 线路名称
        formPanel.add(createInputPanel("线路名称:", JTlineCode = new JTextField()));
        
        // 车辆信息
        formPanel.add(createInputPanel("车辆信息:", JTbusLinense = new JTextField()));
        
        // 趟次
        formPanel.add(createInputPanel("趟       次:", JTtcNumber = new JTextField()));
        
        // 每趟时间
        formPanel.add(createInputPanel("每趟时间:", JTtcTime = new JTextField()));
        
        // 司机姓名
        formPanel.add(createInputPanel("司机姓名:", JTuserCode = new JTextField()));
        
        // 始发站点
        JPanel stationPanel = new JPanel(new BorderLayout(10, 0));
        stationPanel.setBackground(new Color(245, 250, 255));
        JLabel stationLabel = new JLabel("始发站点:");
        stationLabel.setFont(new Font("微软雅黑", Font.BOLD, 20));
        stationPanel.add(stationLabel, BorderLayout.WEST);
        
        JTstartTime = new JTextField();
        JTstartTime.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        JTstartTime.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 149, 237)),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        stationPanel.add(JTstartTime, BorderLayout.CENTER);
        formPanel.add(stationPanel);
        
        // 添加提示信息
        JPanel hintPanel = new JPanel();
        hintPanel.setBackground(new Color(245, 250, 255));
        JLabel hintLabel = new JLabel("提示：请先输入排班编号，然后修改其他信息");
        hintLabel.setFont(new Font("微软雅黑", Font.ITALIC, 16));
        hintLabel.setForeground(new Color(200, 0, 0));
        hintPanel.add(hintLabel);
        formPanel.add(hintPanel);
        
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 20));
        buttonPanel.setBackground(new Color(245, 250, 255));
        
        // 创建按钮
        JB1 = createStyledButton("更新排班", new Color(70, 130, 180)); // 钢蓝色
        JB2 = createStyledButton("重置表单", new Color(100, 149, 237)); // 矢车菊蓝
        JB3 = createStyledButton("退出系统", new Color(150, 150, 150)); // 灰色
        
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
            // 从文本框获取的线路编号
            String lineCode = JTlineCode.getText();

            scheduling scheduling = new scheduling();
            scheduling.setCode(JTcode.getText());
            scheduling.setLineCode(lineCode);
            scheduling.setBusLinense(JTbusLinense.getText());
            scheduling.setTcNumber(JTtcNumber.getText());
            scheduling.setTcTime(JTtcTime.getText());
            scheduling.setUserCode(JTuserCode.getText());
            scheduling.setStartTime(JTstartTime.getText());

            // 验证必填字段
            if (scheduling.getCode().isEmpty() || scheduling.getLineCode().isEmpty() || 
                scheduling.getBusLinense().isEmpty() || scheduling.getTcNumber().isEmpty() || 
                scheduling.getTcTime().isEmpty() || scheduling.getUserCode().isEmpty() || 
                scheduling.getStartTime().isEmpty()) {
                
                JOptionPane.showMessageDialog(this, "请填写所有必填信息", 
                        "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 数据库查询语句
            String sql1 = "select * from scheduling where code='" + scheduling.getCode() + "'";
            String sql2 = "select * from line where lineName='" + lineCode + "'";
            
            // 连接数据库
            DBconnector conn = new DBconnector();
            Connection con = conn.getConnection();
            Statement stmt1 = null;
            ResultSet rs1 = null;
            Statement stmt2 = null;
            ResultSet rs2 = null;
            
            try {
                stmt1 = con.createStatement();
                rs1 = stmt1.executeQuery(sql1);
                
                stmt2 = con.createStatement();
                rs2 = stmt2.executeQuery(sql2);
                
                if (rs1.next()) {
                    if (rs2.next()) {
                        String sql = "update scheduling set lineCode='" + lineCode + 
                                    "', busLinense='" + scheduling.getBusLinense() + 
                                    "', tcNumber='" + scheduling.getTcNumber() + 
                                    "', tcTime='" + scheduling.getTcTime() + 
                                    "', userCode='" + scheduling.getUserCode() + 
                                    "', startTime='" + scheduling.getStartTime() + 
                                    "' where code='" + scheduling.getCode() + "'";

                        int n = stmt1.executeUpdate(sql);
                        if (n > 0) {
                            JOptionPane.showMessageDialog(this, "排班信息更新成功！", 
                                    "操作成功", JOptionPane.INFORMATION_MESSAGE);
                            // 重置表单
                            resetForm();
                        } else {
                            JOptionPane.showMessageDialog(this, "更新操作未完成", 
                                    "操作失败", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "该线路不存在，请先在线路中添加！", 
                                "线路错误", JOptionPane.WARNING_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "此排班编号不存在", 
                            "查找失败", JOptionPane.WARNING_MESSAGE);
                }
            } catch (SQLException e1) {
                JOptionPane.showMessageDialog(this, "数据库错误: " + e1.getMessage(), 
                        "操作失败", JOptionPane.ERROR_MESSAGE);
                e1.printStackTrace();
            } finally {
                // 关闭资源
                DBconnector.closeResource(con, stmt1, rs1);
                DBconnector.closeResource(null, stmt2, rs2);
            }
        } else if (e.getSource() == JB2) {
            // 重置表单
            resetForm();
        } else if (e.getSource() == JB3) {
            this.dispose();
        }
    }
    
    // 重置表单方法
    private void resetForm() {
        JTcode.setText("");
        JTlineCode.setText("");
        JTbusLinense.setText("");
        JTtcNumber.setText("");
        JTtcTime.setText("");
        JTuserCode.setText("");
        JTstartTime.setText("");
        JTcode.requestFocus();
    }

    public static void main(String[] args) {
        // 设置系统UI风格
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new Update_scheduling();
        });
    }
}