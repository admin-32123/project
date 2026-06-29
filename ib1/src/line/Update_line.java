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

public class Update_line extends JFrame implements ActionListener {

    private static final long SerialVersionUID = 1L;

    // 组件声明
    private JLabel titleLabel = new JLabel("线路信息修改");
    private JLabel JLlineCode = new JLabel("线路编号:");
    private JTextField JTlineCode = new JTextField();
    
    private JLabel JLlineName = new JLabel("线路名称:");
    private JTextField JTlineName = new JTextField();
    
    private JLabel JLstatus = new JLabel("线路状态:");
    private ButtonGroup BG = new ButtonGroup();
    private JRadioButton JRB1 = new JRadioButton("开启");
    private JRadioButton JRB2 = new JRadioButton("关闭");
    
    private JLabel JLstartLineTime = new JLabel("开线时间:");
    private JTextField JTstartLineTime = new JTextField();
    
    private JLabel JLdirection = new JLabel("线路方向:");
    private JTextField JTdirection = new JTextField();
    
    private JLabel JLStartStation = new JLabel("起始站点:");
    private JTextField JTStartStation = new JTextField();
    
    private JLabel JLEndStation = new JLabel("结束站点:");
    private JTextField JTEndStation = new JTextField();
    
    private JButton JB1 = new JButton("修改");
    private JButton JB2 = new JButton("重置");
    private JButton JB3 = new JButton("退出");
    
    private String sql = "";
    
    public Update_line() {
        // 窗口设置
        this.setTitle("线路信息修改");
        this.setSize(800, 600);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(240, 245, 250));
        
        // 主面板
        JPanel mainPanel = new JPanel(new BorderLayout(10, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(240, 245, 250));
        this.add(mainPanel);
        
        // 标题面板
        JPanel titlePanel = new JPanel();
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 28));
        titleLabel.setForeground(new Color(0, 102, 204));
        titlePanel.add(titleLabel);
        titlePanel.setBackground(new Color(240, 245, 250));
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        
        // 输入表单面板
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(240, 245, 250));
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder("线路信息"),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // 第一行：线路编号和线路名称
        gbc.gridx = 0;
        gbc.gridy = 0;
        addFormField(formPanel, JLlineCode, JTlineCode, gbc, "例如：L001");
        
        gbc.gridx = 1;
        gbc.gridy = 0;
        addFormField(formPanel, JLlineName, JTlineName, gbc, "例如：1号线");
        
        // 第二行：线路状态
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLstatus.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        formPanel.add(JLstatus, gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 1;
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        statusPanel.setBackground(new Color(240, 245, 250));
        
        JRB1.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        JRB2.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        JRB1.setBackground(new Color(240, 245, 250));
        JRB2.setBackground(new Color(240, 245, 250));
        JRB1.setSelected(true); // 默认选中开启
        
        BG.add(JRB1);
        BG.add(JRB2);
        
        statusPanel.add(JRB1);
        statusPanel.add(JRB2);
        formPanel.add(statusPanel, gbc);
        
        // 第三行：开线时间和线路方向
        gbc.gridx = 0;
        gbc.gridy = 2;
        addFormField(formPanel, JLstartLineTime, JTstartLineTime, gbc, "格式：YYYY-MM-DD");
        
        gbc.gridx = 1;
        gbc.gridy = 2;
        addFormField(formPanel, JLdirection, JTdirection, gbc, "例如：东西方向");
        
        // 第四行：起始站点和结束站点
        gbc.gridx = 0;
        gbc.gridy = 3;
        addFormField(formPanel, JLStartStation, JTStartStation, gbc, "例如：火车站");
        
        gbc.gridx = 1;
        gbc.gridy = 3;
        addFormField(formPanel, JLEndStation, JTEndStation, gbc, "例如：机场");
        
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        buttonPanel.setBackground(new Color(240, 245, 250));
        
        // 设置按钮样式
        styleButton(JB1, new Color(65, 105, 225), Color.WHITE); // 蓝色修改按钮
        styleButton(JB2, new Color(100, 149, 237), Color.WHITE); // 浅蓝色重置按钮
        styleButton(JB3, new Color(119, 136, 153), Color.WHITE); // 灰色退出按钮
        
        buttonPanel.add(JB1);
        buttonPanel.add(JB2);
        buttonPanel.add(JB3);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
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
    
    // 添加表单字段的辅助方法
    private void addFormField(JPanel panel, JLabel label, JTextField field, GridBagConstraints gbc, String tooltip) {
        label.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        field.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        field.setPreferredSize(new Dimension(250, 35));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 200, 230), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        field.setToolTipText(tooltip);
        
        panel.add(label, gbc);
        gbc.gridx++;
        panel.add(field, gbc);
    }
    
    // 按钮样式统一设置方法
    private void styleButton(JButton button, Color bgColor, Color textColor) {
        button.setFont(new Font("微软雅黑", Font.BOLD, 18));
        button.setBackground(bgColor);
        button.setForeground(textColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createRaisedBevelBorder(),
            BorderFactory.createEmptyBorder(8, 25, 8, 25)
        ));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }
    
    // 按钮事件
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == JB1) {
            line line = new line(); // 实例化对象
            line.setLineCode(JTlineCode.getText());
            line.setLineName(JTlineName.getText());
            
            // 获取单选按钮状态
            if (JRB1.isSelected()) {
                line.setStatus("开启");
            } else {
                line.setStatus("关闭");
            }
            
            line.setStartLineTime(JTstartLineTime.getText());
            line.setDirection(JTdirection.getText());
            line.setStartStation(JTStartStation.getText());
            line.setEndStation(JTEndStation.getText());
            
            // 验证输入
            if (line.getLineCode().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "请输入线路编号", "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // 数据库查询语句
            sql = "select * from line where lineCode='" + line.getLineCode() + "'";
            // 连接数据库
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
                        "确定要更新线路 " + line.getLineCode() + " 的信息吗？", 
                        "确认更新", 
                        JOptionPane.YES_NO_OPTION
                    );
                    
                    if (confirm == JOptionPane.YES_OPTION) {
                        sql = "update line set lineName='" + line.getLineName() + 
                              "', status='" + line.getStatus() + 
                              "', startLineTime='" + line.getStartLineTime() + 
                              "', direction='" + line.getDirection() + 
                              "', startStation='" + line.getStartStation() + 
                              "', endStation='" + line.getEndStation() + 
                              "' where lineCode='" + line.getLineCode() + "'";
                        
                        int n = stmt.executeUpdate(sql);
                        if (n > 0) {
                            JOptionPane.showMessageDialog(
                                this, 
                                "线路 " + line.getLineCode() + " 更新成功", 
                                "操作成功", 
                                JOptionPane.INFORMATION_MESSAGE
                            );
                        } else {
                            JOptionPane.showMessageDialog(
                                this, 
                                "更新失败，请重试", 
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
            // 重置所有字段
            JTlineCode.setText("");
            JTlineName.setText("");
            JRB1.setSelected(true);
            JRB2.setSelected(false);
            JTstartLineTime.setText("");
            JTdirection.setText("");
            JTStartStation.setText("");
            JTEndStation.setText("");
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
            new Update_line();
        });
    }
}