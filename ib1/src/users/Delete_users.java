package users;

import utils.DBconnector;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.*;

public class Delete_users extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    // 颜色定义
    private final Color BG_COLOR = new Color(245, 248, 250);
    private final Color HEADER_COLOR = new Color(70, 130, 180);
    private final Color BUTTON_COLOR1 = new Color(205, 92, 92);  // 删除按钮
    private final Color BUTTON_COLOR2 = new Color(100, 149, 237); // 重置按钮
    private final Color BUTTON_COLOR3 = new Color(46, 139, 87);  // 退出按钮
    private final Color FIELD_BORDER_COLOR = new Color(200, 200, 200);
    private final Color WARNING_COLOR = new Color(255, 165, 0); // 警告颜色
    
    // 字体定义
    private final Font TITLE_FONT = new Font("微软雅黑", Font.BOLD, 24);
    private final Font HEADER_FONT = new Font("微软雅黑", Font.BOLD, 20);
    private final Font LABEL_FONT = new Font("微软雅黑", Font.BOLD, 16);
    private final Font FIELD_FONT = new Font("微软雅黑", Font.PLAIN, 16);
    private final Font BUTTON_FONT = new Font("微软雅黑", Font.BOLD, 16);
    private final Font WARNING_FONT = new Font("微软雅黑", Font.BOLD, 14);

    // 组件声明
    private JLabel JLidcode = new JLabel("员工ID号:");
    private JTextField JTidcode = new JTextField();
    private JLabel adminWarningLabel = new JLabel("注意: 管理员不能删除自己的账户");

    private JButton JB1 = new JButton("删除");
    private JButton JB2 = new JButton("重置");
    private JButton JB3 = new JButton("退出");

    private String currentAdminId = "1"; // 假设管理员ID为1，实际应从登录状态获取

    public Delete_users() {
        // 设置窗口
        this.setTitle("删除员工信息");
        this.setSize(600, 450);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.getContentPane().setBackground(BG_COLOR);
        
        // 主面板使用BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 20, 20));
        
        // 创建标题面板
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(HEADER_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel titleLabel = new JLabel("删除员工信息", JLabel.CENTER);
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        
        // 创建警告面板
        JPanel warningPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        warningPanel.setBackground(BG_COLOR);
        warningPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        
        JLabel warningLabel = new JLabel("警告：此操作将永久删除员工数据，请谨慎操作！");
        warningLabel.setFont(WARNING_FONT);
        warningLabel.setForeground(new Color(205, 92, 92));
        warningPanel.add(warningLabel);
        
        // 创建管理员警告面板
        JPanel adminWarningPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 5));
        adminWarningPanel.setBackground(BG_COLOR);
        adminWarningPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 20, 0));
        
        adminWarningLabel.setFont(new Font("微软雅黑", Font.ITALIC, 13));
        adminWarningLabel.setForeground(WARNING_COLOR);
        adminWarningPanel.add(adminWarningLabel);
        
        // 创建输入面板
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(BG_COLOR);
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.anchor = GridBagConstraints.CENTER;
        
        // 设置文本框边框
        CompoundBorder fieldBorder = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(FIELD_BORDER_COLOR),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        );
        
        // 添加ID号标签和输入框
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        JLidcode.setFont(LABEL_FONT);
        inputPanel.add(JLidcode, gbc);
        
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        JTidcode.setFont(FIELD_FONT);
        JTidcode.setBorder(fieldBorder);
        JTidcode.setPreferredSize(new Dimension(250, 35));
        inputPanel.add(JTidcode, gbc);
        
        // 创建按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        buttonPanel.setBackground(BG_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        // 创建按钮并添加到面板
        JB1 = createButton("删除", BUTTON_COLOR1);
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
        mainPanel.add(warningPanel, BorderLayout.NORTH);
        mainPanel.add(adminWarningPanel, BorderLayout.NORTH);
        mainPanel.add(inputPanel, BorderLayout.CENTER);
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

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == JB1) {
            String idcode = JTidcode.getText().trim();
            
            if (idcode.isEmpty()) {
                JOptionPane.showMessageDialog(this, "请输入员工ID号", "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // 检查是否为管理员删除自己
            if (idcode.equals(currentAdminId)) {
                JOptionPane.showMessageDialog(
                    this, 
                    "管理员不能删除自己的账户", 
                    "操作限制", 
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }
            
            // 确认对话框
            int confirm = JOptionPane.showConfirmDialog(
                this, 
                "确定要永久删除ID为 " + idcode + " 的员工信息吗？", 
                "确认删除", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );
            
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
            
            Connection con = null;
            Statement stmt = null;
            ResultSet rs = null;
            try {
                DBconnector db = new DBconnector();
                con = db.getConnection();
                stmt = con.createStatement();
                
                // 检查员工是否存在
                String checkSql = "SELECT * FROM user WHERE idcode = '" + idcode + "'";
                rs = stmt.executeQuery(checkSql);
                
                if (!rs.next()) {
                    JOptionPane.showMessageDialog(
                        this, 
                        "员工ID不存在: " + idcode, 
                        "查找失败", 
                        JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }
                
                // 检查员工是否有排班记录
                String scheduleCheckSql = "SELECT * FROM scheduling WHERE userCode = '" + idcode + "'";
                ResultSet scheduleRs = stmt.executeQuery(scheduleCheckSql);
                
                if (scheduleRs.next()) {
                    JOptionPane.showMessageDialog(
                        this, 
                        "该员工存在排班记录，不能删除", 
                        "操作失败", 
                        JOptionPane.WARNING_MESSAGE
                    );
                    scheduleRs.close();
                    return;
                }
                scheduleRs.close();
                
                // 执行删除
                String deleteSql = "DELETE FROM user WHERE idcode = '" + idcode + "'";
                int n = stmt.executeUpdate(deleteSql);
                
                if (n > 0) {
                    JOptionPane.showMessageDialog(
                        this, 
                        "员工信息删除成功", 
                        "操作成功", 
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    JTidcode.setText("");
                } else {
                    JOptionPane.showMessageDialog(
                        this, 
                        "员工信息删除失败", 
                        "操作失败", 
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            } catch (SQLException e1) {
                JOptionPane.showMessageDialog(
                    this, 
                    "数据库错误: " + e1.getMessage(), 
                    "错误", 
                    JOptionPane.ERROR_MESSAGE
                );
                e1.printStackTrace();
            } finally {
                DBconnector.closeResource(con, stmt, rs);
            }
        } else if (e.getSource() == JB2) {
            JTidcode.setText("");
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
            new Delete_users();
        });
    }
}
