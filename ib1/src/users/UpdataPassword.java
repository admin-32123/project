package users;

import utils.DBconnector;

import javax.swing.*;
import javax.swing.border.CompoundBorder;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdataPassword extends JFrame implements ActionListener {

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
    private JLabel JLuserName = new JLabel("工号:");
    private JTextField JTuserName = new JTextField();
    
    private JLabel JL1 = new JLabel("原密码:");
    private JPasswordField JP1 = new JPasswordField();
    
    private JLabel JL2 = new JLabel("新密码:");
    private JPasswordField JP2 = new JPasswordField();
    
    private JButton JB1 = new JButton("修改");
    private JButton JB2 = new JButton("重置");
    private JButton JB3 = new JButton("退出");
    
    private String sql = "";

    public UpdataPassword() {
        // 设置窗口
        this.setTitle("修改密码");
        this.setSize(500, 400);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.getContentPane().setBackground(BG_COLOR);
        
        // 主面板使用BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        // 创建标题面板
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(HEADER_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel titleLabel = new JLabel("修改密码", JLabel.CENTER);
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        
        // 创建表单面板
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(BG_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        // 设置文本框边框
        CompoundBorder fieldBorder = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(FIELD_BORDER_COLOR),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        );
        
        // 配置GridBagConstraints
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10); // 外边距
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // 工号行
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        JLuserName.setFont(LABEL_FONT);
        formPanel.add(JLuserName, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        JTuserName.setFont(FIELD_FONT);
        JTuserName.setBorder(fieldBorder);
        JTuserName.setPreferredSize(new Dimension(200, 35));
        formPanel.add(JTuserName, gbc);
        
        // 原密码行
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        JL1.setFont(LABEL_FONT);
        formPanel.add(JL1, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        JP1.setFont(FIELD_FONT);
        JP1.setBorder(fieldBorder);
        JP1.setPreferredSize(new Dimension(200, 35));
        formPanel.add(JP1, gbc);
        
        // 新密码行
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        JL2.setFont(LABEL_FONT);
        formPanel.add(JL2, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        JP2.setFont(FIELD_FONT);
        JP2.setBorder(fieldBorder);
        JP2.setPreferredSize(new Dimension(200, 35));
        formPanel.add(JP2, gbc);
        
        // 创建按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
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
    
    // 辅助方法：创建美观的按钮
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(100, 40));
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

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == JB1) {
            String idcode = JTuserName.getText().trim();
            char[] password1 = JP1.getPassword();
            char[] password2 = JP2.getPassword();
            
            String paw1 = new String(password1);
            String paw2 = new String(password2);
            
            // 清空密码字符数组
            java.util.Arrays.fill(password1, '0');
            java.util.Arrays.fill(password2, '0');
            
            // 输入验证
            if (idcode.isEmpty() || paw1.isEmpty() || paw2.isEmpty()) {
                JOptionPane.showMessageDialog(this, "请填写所有字段", "输入不完整", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            if (paw1.equals(paw2)) {
                JOptionPane.showMessageDialog(this, "新密码不能与原密码相同", "密码错误", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            DBconnector conn = new DBconnector();
            Connection con = conn.getConnection();
            Statement stmt = null;
            ResultSet rs = null;
            
            try {
                stmt = con.createStatement();
                sql = "SELECT * FROM user WHERE idcode='" + idcode + "'";
                rs = stmt.executeQuery(sql);
                
                if (rs.next()) {
                    String dbPassword = rs.getString("pass");
                    if (dbPassword != null && dbPassword.equals(paw1)) {
                        sql = "UPDATE user SET pass = '" + paw2 + "' WHERE idcode = '" + idcode + "'";
                        int i = stmt.executeUpdate(sql);
                        if (i > 0) {
                            JOptionPane.showMessageDialog(this, "密码修改成功", "操作成功", JOptionPane.INFORMATION_MESSAGE);
                            // 清空表单
                            JTuserName.setText("");
                            JP1.setText("");
                            JP2.setText("");
                        } else {
                            JOptionPane.showMessageDialog(this, "密码修改失败", "操作失败", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "原密码输入错误", "验证失败", JOptionPane.WARNING_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "工号不存在: " + idcode, "查找失败", JOptionPane.WARNING_MESSAGE);
                }
            } catch (SQLException e1) {
                JOptionPane.showMessageDialog(this, 
                    "数据库错误: " + e1.getMessage(), 
                    "错误", 
                    JOptionPane.ERROR_MESSAGE);
                e1.printStackTrace();
            } finally {
                DBconnector.closeResource(con, stmt, rs);
            }
        } else if (e.getSource() == JB2) {
            // 重置所有字段
            JTuserName.setText("");
            JP1.setText("");
            JP2.setText("");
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
            new UpdataPassword();
        });
    }
}