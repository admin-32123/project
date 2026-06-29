package main;
import utils.DBconnector;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@SuppressWarnings("unused")
public class Login extends JFrame implements ActionListener {
    private static final long serialVersionUID = 1L;

    // 创建窗口基本组件
    JLabel JLUserName = new JLabel("用户名:");
    JLabel JLPaw = new JLabel("密  码:");
    JTextField JTUserName = new JTextField();
    JPasswordField JTpaw = new JPasswordField();

    // 设置窗口图标标签
    JLabel label_headLogin = new JLabel("IB智慧公交系统");
    // 创建按钮对象
    JButton JB1 = new JButton("登录");
    JButton JB2 = new JButton("退出");

    // 颜色定义
    private static final Color PRIMARY_COLOR = new Color(0, 102, 204); // 主色调
    private static final Color SECONDARY_COLOR = new Color(255, 255, 255); // 白色
    private static final Color ACCENT_COLOR = new Color(0, 153, 255); // 强调色
    private static final Color BG_COLOR = new Color(240, 245, 255); // 背景色

    // 构造方法
    public Login() {
        // 设置窗口标题
        this.setTitle("IB智慧公交系统");
        this.setLayout(new BorderLayout());
        this.getContentPane().setBackground(BG_COLOR);

        // 创建主面板
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setOpaque(false);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 头部面板
        JPanel headerPanel = new JPanel();
        headerPanel.setOpaque(false);
        label_headLogin.setFont(new Font("微软雅黑", Font.BOLD, 32));
        label_headLogin.setForeground(PRIMARY_COLOR);
        headerPanel.add(label_headLogin);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // 中心面板 - 使用GridBagLayout进行更精细的布局控制
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // 组件间距
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // 用户名标签
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLUserName.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        JLUserName.setForeground(Color.DARK_GRAY);
        centerPanel.add(JLUserName, gbc);
        
        // 用户名输入框
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JTUserName.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        JTUserName.setPreferredSize(new Dimension(250, 35));
        JTUserName.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        centerPanel.add(JTUserName, gbc);
        
        // 密码标签
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        JLPaw.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        JLPaw.setForeground(Color.DARK_GRAY);
        centerPanel.add(JLPaw, gbc);
        
        // 密码输入框
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        JTpaw.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        JTpaw.setPreferredSize(new Dimension(250, 35));
        JTpaw.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        centerPanel.add(JTpaw, gbc);
        
        // 按钮面板
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        
        // 登录按钮
        JB1.setFont(new Font("微软雅黑", Font.BOLD, 16));
        JB1.setPreferredSize(new Dimension(100, 40));
        JB1.setBackground(PRIMARY_COLOR);
        JB1.setForeground(Color.WHITE);
        JB1.setFocusPainted(false);
        JB1.setBorderPainted(false);
        JB1.setOpaque(true);
        JB1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                JB1.setBackground(ACCENT_COLOR);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                JB1.setBackground(PRIMARY_COLOR);
            }
        });
        centerPanel.add(JB1, gbc);
        
        // 退出按钮
        gbc.gridx = 2;
        gbc.gridy = 2;
        JB2.setFont(new Font("微软雅黑", Font.BOLD, 16));
        JB2.setPreferredSize(new Dimension(100, 40));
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
        centerPanel.add(JB2, gbc);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        // 添加底部版权信息
        JLabel footerLabel = new JLabel("© 2025 IB智慧公交系统 版权所有", SwingConstants.CENTER);
        footerLabel.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        footerLabel.setForeground(new Color(100, 100, 100));
        footerLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        mainPanel.add(footerLabel, BorderLayout.SOUTH);

        this.add(mainPanel, BorderLayout.CENTER);

        // 添加事件监听
        JB1.addActionListener(this);
        JB2.addActionListener(this);

        // 窗口设置
        this.setSize(700, 500);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 确保关闭窗口退出程序
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        // 如果点击登录按钮
        if (e.getSource() == JB1) {
            // 获取输入的用户名
            String username = JTUserName.getText();
            // 获取输入的密码
            String psw = new String(JTpaw.getPassword());
            
            // 验证输入
            if (username.isEmpty() || psw.isEmpty()) {
                JOptionPane.showMessageDialog(this, "用户名和密码不能为空", "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Connection connection = null;
            PreparedStatement preparedStatement = null;
            ResultSet resultSet = null;
            
            try {
                // 获取数据库连接
                connection = DBconnector.getConnection();

                // 根据用户名和密码查询用户的类型（管理员，调度员，员工）
                String status = null;
                // 使用参数化查询防止SQL注入
                String getStatusSql = "SELECT status FROM user WHERE name = ? AND pass = ?";
                
                preparedStatement = connection.prepareStatement(getStatusSql);
                preparedStatement.setString(1, username);
                preparedStatement.setString(2, psw);
                
                resultSet = preparedStatement.executeQuery();
                
                if (resultSet.next()) {
                    status = resultSet.getString("status");
                }

                // 如果根据用户名和密码查询不到权限
                if (status == null) {
                    JOptionPane.showMessageDialog(this, "用户名或密码错误", "登录失败", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // 登录成功后关闭当前登录窗口
                this.dispose();
                
                // 根据用户类型打开相应界面
                if (status.equals("管理员")) {
                    SwingUtilities.invokeLater(() -> {
                        new administrator();
                    });
                } else if (status.equals("调度员")) {
                    SwingUtilities.invokeLater(() -> {
                        new dispatcher();
                    });
                } else if (status.equals("驾驶员")) {
                    // 根据用户名查询用户id
                    String userCode = getUserCode(username);
                    if (userCode != null) {
                        SwingUtilities.invokeLater(() -> {
                            employee emp = new employee();
                            emp.userCode = userCode;
                            emp.setVisible(true);
                        });
                    } else {
                        JOptionPane.showMessageDialog(this, "无法获取员工信息", "错误", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "数据库连接错误: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            } finally {
                // 确保关闭数据库资源
                DBconnector.closeResource(connection, preparedStatement, resultSet);
            }
        }
        // 退出按钮
        else if (e.getSource() == JB2) {
            System.exit(0); // 完全退出程序
        }
    }
    
    // 辅助方法：获取用户ID
    private String getUserCode(String username) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        String userCode = null;
        
        try {
            connection = DBconnector.getConnection();
            String sql = "SELECT idcode FROM user WHERE name = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, username);
            resultSet = preparedStatement.executeQuery();
            
            if (resultSet.next()) {
                userCode = resultSet.getString("idcode");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        } finally {
            DBconnector.closeResource(connection, preparedStatement, resultSet);
        }
        return userCode;
    }

    public static void main(String[] args) {
        // 使用SwingUtilities确保GUI线程安全
        SwingUtilities.invokeLater(() -> {
            try {
                // 设置系统UI风格
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            new Login();
        });
    }
}