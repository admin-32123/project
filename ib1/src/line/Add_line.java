package line;

import utils.DBconnector;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.*;

public class Add_line extends JDialog implements ActionListener {

    private static final long SerialVersionUID = 1L;

    // 组件声明
    private JTextField JTlineCode, JTlineName, JTstartLineTime, JTdirection, JTStartStation, JTEndStation;
    private JRadioButton JRB1, JRB2;
    private JButton JB1, JB2, JB3;

    public Add_line() {
        // 设置窗口属性
        setTitle("线路信息管理系统");
        setSize(800, 650);
        setLocationRelativeTo(null);
        setModal(true);
        setLayout(new BorderLayout());
        
        // 设置主面板
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(245, 250, 255));
        getContentPane().add(mainPanel);
        
        // 标题面板
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(65, 105, 225)); // 皇家蓝色
        titlePanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        JLabel titleLabel = new JLabel("添加新线路信息");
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
                "线路详细信息",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("微软雅黑", Font.BOLD, 20),
                new Color(25, 25, 112)
            ),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));
        
        // 线路编号
        formPanel.add(createInputPanel("线路编号:", JTlineCode = new JTextField()));
        
        // 线路名称
        formPanel.add(createInputPanel("线路名称:", JTlineName = new JTextField()));
        
        // 线路状态
        JPanel statusPanel = new JPanel(new BorderLayout(10, 0));
        statusPanel.setBackground(new Color(245, 250, 255));
        JLabel statusLabel = new JLabel("线路状态:");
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
        JRB1.setSelected(true); // 默认选中"开启"
        BG.add(JRB1);
        BG.add(JRB2);
        radioPanel.add(JRB1);
        radioPanel.add(JRB2);
        statusPanel.add(radioPanel, BorderLayout.CENTER);
        formPanel.add(statusPanel);
        
        // 开线时间
        formPanel.add(createInputPanel("开线时间:", JTstartLineTime = new JTextField()));
        
        // 线路方向
        formPanel.add(createInputPanel("线路方向:", JTdirection = new JTextField()));
        
        // 起始站点
        formPanel.add(createInputPanel("起始站点:", JTStartStation = new JTextField()));
        
        // 结束站点
        formPanel.add(createInputPanel("结束站点:", JTEndStation = new JTextField()));
        
        // 添加提示信息
        JPanel hintPanel = new JPanel();
        hintPanel.setBackground(new Color(245, 250, 255));
        JLabel hintLabel = new JLabel("提示：请填写所有必填信息");
        hintLabel.setFont(new Font("微软雅黑", Font.ITALIC, 16));
        hintLabel.setForeground(new Color(200, 0, 0));
        hintPanel.add(hintLabel);
        formPanel.add(hintPanel);
        
        // 空面板占位
        formPanel.add(new JPanel());
        
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        buttonPanel.setBackground(new Color(245, 250, 255));
        
        // 创建按钮
        JB1 = createStyledButton("添加线路", new Color(65, 105, 225)); // 皇家蓝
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

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == JB1) {
            line line = new line();//实例化对象
            line.setLineCode(JTlineCode.getText());
            line.setLineName(JTlineName.getText());

            // 设置线路状态
            if (JRB1.isSelected()) {
                line.setStatus("开启");
            } else {
                line.setStatus("关闭");
            }

            line.setStartLineTime(JTstartLineTime.getText());
            line.setDirection(JTdirection.getText());
            line.setStartStation(JTStartStation.getText());
            line.setEndStation(JTEndStation.getText());

            // 验证必填字段
            if (line.getLineCode().isEmpty() || line.getLineName().isEmpty() || 
                line.getStartLineTime().isEmpty() || line.getDirection().isEmpty() || 
                line.getStartStation().isEmpty() || line.getEndStation().isEmpty()) {
                
                JOptionPane.showMessageDialog(this, "请填写所有必填信息", 
                        "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }

            //连接数据库
            String sql = "select * from line where lineCode='" + line.getLineCode() + "'";
            DBconnector db = new DBconnector();
            Connection con = db.getConnection();
            ResultSet rs = null;
            Statement stmt = null;
            
            try {
                stmt = con.createStatement();
                rs = stmt.executeQuery(sql);
                
                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "该线路编号已经存在", 
                            "添加失败", JOptionPane.WARNING_MESSAGE);
                } else {
                    sql = "insert into line(lineCode, lineName, status, startLineTime, direction, startStation, endStation) "
                            + "values('" + line.getLineCode() + "','" + line.getLineName() + "','" 
                            + line.getStatus() + "','" + line.getStartLineTime() + "','" 
                            + line.getDirection() + "','" + line.getStartStation() + "','" 
                            + line.getEndStation() + "')";
                    
                    int i = stmt.executeUpdate(sql);
                    if (i > 0) {
                        JOptionPane.showMessageDialog(this, "线路信息添加成功！", 
                                "操作成功", JOptionPane.INFORMATION_MESSAGE);
                        // 重置表单
                        resetForm();
                    } else {
                        JOptionPane.showMessageDialog(this, "添加操作未完成", 
                                "操作失败", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (SQLException e1) {
                JOptionPane.showMessageDialog(this, "数据库错误: " + e1.getMessage(), 
                        "操作失败", JOptionPane.ERROR_MESSAGE);
                e1.printStackTrace();
            } finally {
                DBconnector.closeResource(con, stmt, rs);
            }
        } else if (e.getSource() == JB2) {
            // 重置表单
            resetForm();
        } else if (e.getSource() == JB3) {
            dispose();
        }
    }
    
    // 重置表单方法
    private void resetForm() {
        JTlineCode.setText("");
        JTlineName.setText("");
        JTstartLineTime.setText("");
        JTdirection.setText("");
        JTStartStation.setText("");
        JTEndStation.setText("");
        JRB1.setSelected(true); // 默认选中"开启"
        JRB2.setSelected(false);
        JTlineCode.requestFocus();
    }

    public static void main(String[] args) {
        // 设置系统UI风格
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new Add_line();
        });
    }
}