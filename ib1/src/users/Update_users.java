package users;

import utils.DBconnector;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Update_users extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;
    
    // 主面板
    private JPanel mainPanel;
    private JPanel formPanel;
    private JPanel buttonPanel;
    
    // 标签和输入组件
    private JLabel JLidcode = new JLabel("ID号:");
    private JTextField JTidcode = new JTextField();

    private JLabel JLname = new JLabel("姓名:");
    private JTextField JTname = new JTextField();

    private JLabel JLphone = new JLabel("电话:");
    private JTextField JTphone = new JTextField();

    private JLabel JLidCard = new JLabel("身份证:");
    private JTextField JTidCard = new JTextField();

    private JLabel JLdriving = new JLabel("驾龄:");
    private JTextField JTdriving = new JTextField();

    private JLabel JLstatus = new JLabel("权限:");
    private JComboBox<String> statusBox = new JComboBox<>();

    // 按钮
    private JButton JB1 = new JButton("修改");
    private JButton JB2 = new JButton("重置");
    private JButton JB3 = new JButton("删除");
    private String sql = "";

    public Update_users() {
        // 初始化UI
        initUI();
    }

    private void initUI() {
        // 设置窗口基本属性
        this.setTitle("用户信息管理");
        this.setSize(750, 550);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // 创建主面板
        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(245, 245, 245));
        
        // 创建表单面板
        formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(245, 245, 245));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // 设置字体
        Font labelFont = new Font("微软雅黑", Font.PLAIN, 16);
        Font textFont = new Font("微软雅黑", Font.PLAIN, 16);
        
        // 添加ID字段
        JLidcode.setFont(labelFont);
        JTidcode.setFont(textFont);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.2;
        formPanel.add(JLidcode, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.3;
        formPanel.add(JTidcode, gbc);
        
        // 添加姓名字段
        JLname.setFont(labelFont);
        JTname.setFont(textFont);
        gbc.gridx = 2;
        gbc.weightx = 0.2;
        formPanel.add(JLname, gbc);
        
        gbc.gridx = 3;
        gbc.weightx = 0.3;
        formPanel.add(JTname, gbc);
        
        // 添加电话字段
        JLphone.setFont(labelFont);
        JTphone.setFont(textFont);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.2;
        formPanel.add(JLphone, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.3;
        formPanel.add(JTphone, gbc);
        
        // 添加身份证字段
        JLidCard.setFont(labelFont);
        JTidCard.setFont(textFont);
        gbc.gridx = 2;
        gbc.gridy = 1;
        gbc.weightx = 0.2;
        formPanel.add(JLidCard, gbc);
        
        gbc.gridx = 3;
        gbc.weightx = 0.3;
        formPanel.add(JTidCard, gbc);
        
        // 添加驾龄字段
        JLdriving.setFont(labelFont);
        JTdriving.setFont(textFont);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.2;
        formPanel.add(JLdriving, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.3;
        formPanel.add(JTdriving, gbc);
        
        // 添加权限字段
        JLstatus.setFont(labelFont);
        statusBox.setFont(textFont);
        String items[] = {"驾驶员", "调度员", "管理员"};
        statusBox.setModel(new DefaultComboBoxModel<>(items));
        
        gbc.gridx = 2;
        gbc.gridy = 2;
        gbc.weightx = 0.2;
        formPanel.add(JLstatus, gbc);
        
        gbc.gridx = 3;
        gbc.weightx = 0.3;
        formPanel.add(statusBox, gbc);
        
        // 创建按钮面板
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        buttonPanel.setBackground(new Color(245, 245, 245));
        
        // 设置按钮样式
        JB1.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        JB1.setPreferredSize(new Dimension(120, 40));
        JB1.setBackground(new Color(52, 152, 219));
        JB1.setForeground(Color.WHITE);
        JB1.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        JB1.setFocusPainted(false);
        JB1.addActionListener(this);
        
        JB2.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        JB2.setPreferredSize(new Dimension(120, 40));
        JB2.setBackground(new Color(230, 126, 34));
        JB2.setForeground(Color.WHITE);
        JB2.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        JB2.setFocusPainted(false);
        JB2.addActionListener(this);
        
        JB3.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        JB3.setPreferredSize(new Dimension(120, 40));
        JB3.setBackground(new Color(231, 76, 60));
        JB3.setForeground(Color.WHITE);
        JB3.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        JB3.setFocusPainted(false);
        JB3.addActionListener(this);
        
        buttonPanel.add(JB1);
        buttonPanel.add(JB2);
        buttonPanel.add(JB3);
        
        // 添加标题
        JLabel titleLabel = new JLabel("用户信息管理");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setForeground(new Color(52, 73, 94));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        
        // 将所有面板添加到主面板
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // 添加主面板到窗口
        this.setContentPane(mainPanel);
        
        // 窗口关闭事件
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    // 按钮事件处理
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == JB1) {
            updateUser();
        } else if (e.getSource() == JB2) {
            resetFields();
        } else if (e.getSource() == JB3) {
            deleteUser();
        }
    }
    
    // 更新用户信息
    private void updateUser() {
        // 输入验证
        if (JTidcode.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入ID号", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (JTname.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入姓名", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (JTphone.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入电话", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (JTidCard.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入身份证号", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (JTdriving.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入驾龄", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            Integer.parseInt(JTdriving.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "驾龄必须是数字", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        users user = new users();
        user.setIdcode(JTidcode.getText());
        user.setName(JTname.getText());
        user.setPhone(JTphone.getText());
        user.setIdCard(JTidCard.getText());
        user.setDriving(Integer.parseInt(JTdriving.getText()));
        user.setStatus((String) statusBox.getSelectedItem());

        // 连接数据库
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            con = DBconnector.getConnection();
            
            // 检查用户是否存在
            String checkSql = "SELECT * FROM user WHERE idcode = ?";
            pstmt = con.prepareStatement(checkSql);
            pstmt.setString(1, user.getIdcode());
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                // 更新用户信息
                String updateSql = "UPDATE user SET name=?, phone=?, idCard=?, driving=?, status=? WHERE idcode=?";
                pstmt = con.prepareStatement(updateSql);
                pstmt.setString(1, user.getName());
                pstmt.setString(2, user.getPhone());
                pstmt.setString(3, user.getIdCard());
                pstmt.setInt(4, user.getDriving());
                pstmt.setString(5, user.getStatus());
                pstmt.setString(6, user.getIdcode());
                
                int rowsAffected = pstmt.executeUpdate();
                
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "更新成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                    resetFields();
                } else {
                    JOptionPane.showMessageDialog(this, "更新失败", "错误", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "此编号不存在", "提示", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e1) {
            JOptionPane.showMessageDialog(this, "数据库操作错误: " + e1.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            e1.printStackTrace();
        } finally {
            // 关闭资源
            DBconnector.closeResource(con, pstmt, rs);
        }
    }
    
    // 重置输入字段
    private void resetFields() {
        JTidcode.setText("");
        JTname.setText("");
        JTphone.setText("");
        JTidCard.setText("");
        JTdriving.setText("");
        statusBox.setSelectedIndex(0);
    }
    
    // 删除用户
    private void deleteUser() {
        String idcode = JTidcode.getText().trim();
        
        if (idcode.isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入要删除的用户ID", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // 确认对话框
        int confirm = JOptionPane.showConfirmDialog(
            this, 
            "确定要删除ID为 " + idcode + " 的用户吗？", 
            "确认删除", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.WARNING_MESSAGE
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            Connection con = null;
            PreparedStatement pstmt = null;
            ResultSet rs = null;
            
            try {
                con = DBconnector.getConnection();
                
                // 检查用户是否存在
                String checkSql = "SELECT * FROM user WHERE idcode = ?";
                pstmt = con.prepareStatement(checkSql);
                pstmt.setString(1, idcode);
                rs = pstmt.executeQuery();
                
                if (rs.next()) {
                    // 删除用户
                    String deleteSql = "DELETE FROM user WHERE idcode = ?";
                    pstmt = con.prepareStatement(deleteSql);
                    pstmt.setString(1, idcode);
                    
                    int rowsAffected = pstmt.executeUpdate();
                    
                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(this, "删除成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                        resetFields();
                    } else {
                        JOptionPane.showMessageDialog(this, "删除失败", "错误", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "此编号不存在", "提示", JOptionPane.WARNING_MESSAGE);
                }
            } catch (SQLException e1) {
                JOptionPane.showMessageDialog(this, "数据库操作错误: " + e1.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
                e1.printStackTrace();
            } finally {
                // 关闭资源
                DBconnector.closeResource(con, pstmt, rs);
            }
        }
    }

    public static void main(String[] args) {
        // 在事件调度线程中创建和显示GUI
        SwingUtilities.invokeLater(() -> {
            Update_users frame = new Update_users();
            frame.setVisible(true);
        });
    }
}    