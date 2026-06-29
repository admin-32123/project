package bus;

import utils.DBconnector;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.*;

public class Delete_bus extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    // 组件
    JLabel JLbusLicense = new JLabel("车牌号:");
    JTextField JTbusLicense = new JTextField();
    JButton JB1 = new JButton("删除");
    JButton JB2 = new JButton("重置");
    JButton JB3 = new JButton("退出");

    public Delete_bus() {
        // 设置窗口
        this.setTitle("删除车辆信息");
        this.setSize(700, 450);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // 设置主面板
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(245, 250, 255));
        this.add(mainPanel);
        
        // 标题面板
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(70, 130, 180));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        JLabel titleLabel = new JLabel("删除车辆信息");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        
        // 中心面板
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridBagLayout());
        centerPanel.setBackground(new Color(245, 250, 255));
        
        // 使用GridBagConstraints布局
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // 车牌号标签
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLbusLicense.setFont(new Font("微软雅黑", Font.BOLD, 20));
        centerPanel.add(JLbusLicense, gbc);
        
        // 车牌号输入框
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        JTbusLicense.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        JTbusLicense.setPreferredSize(new Dimension(250, 35));
        JTbusLicense.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 149, 237)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        centerPanel.add(JTbusLicense, gbc);
        
        // 添加提示信息
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        JLabel hintLabel = new JLabel("提示：请输入要删除的车牌号");
        hintLabel.setFont(new Font("微软雅黑", Font.ITALIC, 14));
        hintLabel.setForeground(new Color(100, 100, 100));
        centerPanel.add(hintLabel, gbc);
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        // 按钮面板
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 40, 20));
        buttonPanel.setBackground(new Color(245, 250, 255));
        
        // 设置按钮样式
        JB1.setFont(new Font("微软雅黑", Font.BOLD, 18));
        JB1.setBackground(new Color(70, 130, 180));
        JB1.setForeground(Color.WHITE);
        JB1.setPreferredSize(new Dimension(120, 40));
        JB1.setFocusPainted(false);

        JB2.setFont(new Font("微软雅黑", Font.BOLD, 18));
        JB2.setBackground(new Color(100, 149, 237));
        JB2.setForeground(Color.WHITE);
        JB2.setPreferredSize(new Dimension(120, 40));
        JB2.setFocusPainted(false);
        JB2.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createRaisedBevelBorder(),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        
        JB3.setFont(new Font("微软雅黑", Font.BOLD, 18));
        JB3.setBackground(new Color(150, 150, 150));
        JB3.setForeground(Color.WHITE);
        JB3.setPreferredSize(new Dimension(120, 40));
        JB3.setFocusPainted(false);
        JB3.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createRaisedBevelBorder(),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        
        buttonPanel.add(JB1);
        buttonPanel.add(JB2);
        buttonPanel.add(JB3);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // 添加事件监听
        JB1.addActionListener(this);
        JB2.addActionListener(this);
        JB3.addActionListener(this);
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
        
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == JB1) {
            String busLicense = JTbusLicense.getText().trim();
            
            // 检查输入是否为空
            if (busLicense.isEmpty()) {
                JOptionPane.showMessageDialog(this, "车牌号不能为空", "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Connection con = null;
            PreparedStatement checkStmt = null;
            PreparedStatement scheduleStmt = null;
            PreparedStatement deleteStmt = null;
            ResultSet rs = null;
            
            try {
                con = DBconnector.getConnection();
                con.setAutoCommit(false); // 开启事务
                
                // 检查车辆是否存在
                String checkSql = "SELECT * FROM bus WHERE busLicense = ?";
                checkStmt = con.prepareStatement(checkSql);
                checkStmt.setString(1, busLicense);
                rs = checkStmt.executeQuery();
                
                if (!rs.next()) {
                    JOptionPane.showMessageDialog(this, "车牌号不存在: " + busLicense, "查询失败", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                // 检查车辆是否有排班信息 (使用预编译语句)
                rs.close(); // 关闭之前的ResultSet
                String scheduleCheckSql = "SELECT * FROM scheduling WHERE busLinense = ?";
                scheduleStmt = con.prepareStatement(scheduleCheckSql);
                scheduleStmt.setString(1, busLicense);
                rs = scheduleStmt.executeQuery();
                
                if (rs.next()) {
                    // 存在排班信息，阻止删除
                    JOptionPane.showMessageDialog(this, "该车辆存在排班信息，不能删除", "操作失败", JOptionPane.WARNING_MESSAGE);
                    con.rollback(); // 回滚事务
                    return;
                }
                
                // 执行删除操作
                String deleteSql = "DELETE FROM bus WHERE busLicense = ?";
                deleteStmt = con.prepareStatement(deleteSql);
                deleteStmt.setString(1, busLicense);
                int rowsAffected = deleteStmt.executeUpdate();
                
                if (rowsAffected > 0) {
                    con.commit(); // 提交事务
                    JOptionPane.showMessageDialog(this, "成功删除车辆信息", "操作成功", JOptionPane.INFORMATION_MESSAGE);
                    JTbusLicense.setText("");
                } else {
                    con.rollback(); // 回滚事务
                    JOptionPane.showMessageDialog(this, "删除操作未生效", "操作失败", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException ex) {
                try {
                    if (con != null) {
                        con.rollback(); // 发生异常时回滚事务
                    }
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
                JOptionPane.showMessageDialog(this, "数据库错误: " + ex.getMessage(), "系统错误", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            } finally {
                // 确保关闭所有资源
                try {
                    if (rs != null) rs.close();
                    if (checkStmt != null) checkStmt.close();
                    if (scheduleStmt != null) scheduleStmt.close();
                    if (deleteStmt != null) deleteStmt.close();
                    if (con != null) {
                        con.setAutoCommit(true); // 恢复自动提交
                        con.close();
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } else if (e.getSource() == JB2) {
            // 重置按钮
            JTbusLicense.setText("");
        } else if (e.getSource() == JB3) {
            // 退出按钮
            this.dispose();
        }
    }

    public static void main(String[] args) {
        // 设置UI风格
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new Delete_bus());
    }
}
