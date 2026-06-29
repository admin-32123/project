package line;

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

public class Delete_line extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    // 组件声明
    private JLabel titleLabel = new JLabel("线路信息删除");
    private JLabel JLlineCode = new JLabel("线路编号：");
    private JTextField JTlineCode = new JTextField(15);
    private JButton JB1 = new JButton("删除");
    private JButton JB2 = new JButton("重置");
    private JButton JB3 = new JButton("退出");

    private String sql = "";

    public Delete_line() {
        // 窗口设置
        this.setTitle("删除线路信息");
        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(new BorderLayout(10, 20));
        getContentPane().setBackground(new Color(240, 245, 250));

        // 标题面板
        JPanel titlePanel = new JPanel();
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 28));
        titleLabel.setForeground(new Color(0, 102, 204));
        titlePanel.add(titleLabel);
        titlePanel.setBackground(new Color(240, 245, 250));
        this.add(titlePanel, BorderLayout.NORTH);

        // 输入面板
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(new Color(240, 245, 250));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.WEST;
        
        // 线路编号标签
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLlineCode.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        inputPanel.add(JLlineCode, gbc);
        
        // 输入框
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JTlineCode.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        JTlineCode.setPreferredSize(new Dimension(250, 35));
        JTlineCode.setToolTipText("请输入要删除的线路编号");
        inputPanel.add(JTlineCode, gbc);
        
        this.add(inputPanel, BorderLayout.CENTER);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        buttonPanel.setBackground(new Color(240, 245, 250));
        
        // 设置按钮样式
        styleButton(JB1, new Color(220, 80, 80), Color.WHITE); // 红色删除按钮
        styleButton(JB2, new Color(70, 130, 180), Color.WHITE); // 蓝色重置按钮
        styleButton(JB3, new Color(100, 100, 100), Color.WHITE); // 灰色退出按钮
        
        buttonPanel.add(JB1);
        buttonPanel.add(JB2);
        buttonPanel.add(JB3);
        
        this.add(buttonPanel, BorderLayout.SOUTH);

        // 添加事件监听
        JB1.addActionListener(this);
        JB2.addActionListener(this);
        JB3.addActionListener(this);

        // 窗口关闭事件
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        this.setVisible(true);
    }

    // 按钮样式统一设置方法
    private void styleButton(JButton button, Color bgColor, Color textColor) {
        button.setFont(new Font("微软雅黑", Font.BOLD, 18));
        button.setBackground(bgColor);
        button.setForeground(textColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 25, 8, 25));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == JB1) {
            // 删除逻辑保持不变
            line line = new line();
            line.setLineCode(JTlineCode.getText());
            
            if (line.getLineCode().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "请输入线路编号", "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            sql = "select * from line where lineCode='" + line.getLineCode() + "'";
            DBconnector conn = new DBconnector();
            Connection con = conn.getConnection();
            Statement stmt = null;
            ResultSet rs = null;
            
            try {
                stmt = con.createStatement();
                rs = stmt.executeQuery(sql);
                
                if (rs.next()) {
                    int confirm = JOptionPane.showConfirmDialog(
                        this, 
                        "确定要删除线路 " + line.getLineCode() + " 吗？", 
                        "确认删除", 
                        JOptionPane.YES_NO_OPTION
                    );
                    
                    if (confirm == JOptionPane.YES_OPTION) {
                        sql = "delete from line where lineCode='" + line.getLineCode() + "'";
                        int n = stmt.executeUpdate(sql);
                        
                        if (n > 0) {
                            JOptionPane.showMessageDialog(
                                this, 
                                "线路 " + line.getLineCode() + " 删除成功", 
                                "操作成功", 
                                JOptionPane.INFORMATION_MESSAGE
                            );
                            JTlineCode.setText("");
                        } else {
                            JOptionPane.showMessageDialog(
                                this, 
                                "删除失败，请重试", 
                                "操作失败", 
                                JOptionPane.ERROR_MESSAGE
                            );
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(
                        this, 
                        "线路编号 " + line.getLineCode() + " 不存在", 
                        "查询失败", 
                        JOptionPane.WARNING_MESSAGE
                    );
                }
            } catch (SQLException e1) {
                JOptionPane.showMessageDialog(
                    this, 
                    "数据库错误: " + e1.getMessage(), 
                    "操作异常", 
                    JOptionPane.ERROR_MESSAGE
                );
                e1.printStackTrace();
            } finally {
                DBconnector.closeResource(con, stmt, rs);
            }
        } else if (e.getSource() == JB2) {
            JTlineCode.setText("");
        } else if (e.getSource() == JB3) {
            this.dispose();
        }
    }

    public static void main(String[] args) {
        // 使用SwingUtilities确保GUI线程安全
        SwingUtilities.invokeLater(() -> {
            try {
                // 设置系统UI风格
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new Delete_line();
        });
    }
}