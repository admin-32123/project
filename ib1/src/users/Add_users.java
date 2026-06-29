package users;

import utils.DBconnector;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Add_users extends JDialog implements ActionListener {
    private static final long SerialVersionUID = 1L;

    // 颜色定义
    private final Color BG_COLOR = new Color(245, 248, 250);
    private final Color HEADER_COLOR = new Color(70, 130, 180);
    private final Color BUTTON_COLOR = new Color(100, 149, 237);
    private final Color FIELD_BORDER_COLOR = new Color(200, 200, 200);
    
    // 字体定义
    private final Font TITLE_FONT = new Font("微软雅黑", Font.BOLD, 24);
    private final Font LABEL_FONT = new Font("微软雅黑", Font.BOLD, 16);
    private final Font FIELD_FONT = new Font("微软雅黑", Font.PLAIN, 16);
    private final Font BUTTON_FONT = new Font("微软雅黑", Font.BOLD, 16);
    
    // 组件声明
    private JLabel JLidcode = new JLabel("ID号:");
    private JTextField JTidcode = new JTextField(15);

    private JLabel JLname = new JLabel("姓名:");
    private JTextField JTname = new JTextField(15);

    private JLabel JLphone = new JLabel("电话:");
    private JTextField JTphone = new JTextField(15);

    private JLabel JLidCard = new JLabel("身份证:");
    private JTextField JTidCard = new JTextField(15);

    private JLabel JLdriving = new JLabel("驾龄:");
    private JTextField JTdriving = new JTextField(15);

    private JLabel JLstatus = new JLabel("权限:");
    private JComboBox<String> statusBox = new JComboBox<>();

    private JButton JB1 = new JButton("添加");
    private String sql = "";

    public Add_users() {
        // 设置对话框
        this.setTitle("添加员工信息");
        this.setSize(700, 500);
        this.setLocationRelativeTo(null);
        this.setModal(true);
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
        
        JLabel titleLabel = new JLabel("添加员工信息", JLabel.CENTER);
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        
        // 创建表单面板 - 使用GridBagLayout确保正确显示所有内容
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(BG_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        // 设置文本框边框
        Border fieldBorder = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(FIELD_BORDER_COLOR),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        );
        
        // 设置组合框样式
        statusBox.setFont(FIELD_FONT);
        statusBox.setBackground(Color.WHITE);
        statusBox.setBorder(fieldBorder);
        statusBox.setPreferredSize(new Dimension(200, 30));
        statusBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, 
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setFont(FIELD_FONT);
                if (isSelected) {
                    setBackground(new Color(220, 240, 255));
                }
                return this;
            }
        });
        
        // 添加下拉选项
        String items[] = {"驾驶员", "调度员", "管理员"};
        for (String item : items) {
            statusBox.addItem(item);
        }
        
        // 配置GridBagConstraints
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // 外边距
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // 第一行：ID号
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        JLidcode.setFont(LABEL_FONT);
        formPanel.add(JLidcode, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        JTidcode.setFont(FIELD_FONT);
        JTidcode.setBorder(fieldBorder);
        formPanel.add(JTidcode, gbc);
        
        // 第二行：姓名
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        JLname.setFont(LABEL_FONT);
        formPanel.add(JLname, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        JTname.setFont(FIELD_FONT);
        JTname.setBorder(fieldBorder);
        formPanel.add(JTname, gbc);
        
        // 第三行：电话
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        JLphone.setFont(LABEL_FONT);
        formPanel.add(JLphone, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        JTphone.setFont(FIELD_FONT);
        JTphone.setBorder(fieldBorder);
        formPanel.add(JTphone, gbc);
        
        // 第四行：身份证
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.3;
        JLidCard.setFont(LABEL_FONT);
        formPanel.add(JLidCard, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        JTidCard.setFont(FIELD_FONT);
        JTidCard.setBorder(fieldBorder);
        formPanel.add(JTidCard, gbc);
        
        // 第五行：驾龄
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.3;
        JLdriving.setFont(LABEL_FONT);
        formPanel.add(JLdriving, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        JTdriving.setFont(FIELD_FONT);
        JTdriving.setBorder(fieldBorder);
        formPanel.add(JTdriving, gbc);
        
        // 第六行：权限
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0.3;
        JLstatus.setFont(LABEL_FONT);
        formPanel.add(JLstatus, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        formPanel.add(statusBox, gbc);
        
        // 创建按钮面板
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(BG_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        
        // 创建按钮并添加到面板
        JB1 = createButton("添加", BUTTON_COLOR);
        buttonPanel.add(JB1);
        
        // 添加事件监听
        JB1.addActionListener(this);
        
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
        button.setPreferredSize(new Dimension(200, 45));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createRaisedBevelBorder(),
            BorderFactory.createEmptyBorder(5, 25, 5, 25)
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
            users users = new users();//实例化对象
            String idcode = JTidcode.getText().trim();
            String name = JTname.getText().trim();
            String phone = JTphone.getText().trim();
            String idCard = JTidCard.getText().trim();
            String drivingText = JTdriving.getText().trim();
            
            // 输入验证
            if (idcode.isEmpty() || name.isEmpty() || phone.isEmpty() || 
                idCard.isEmpty() || drivingText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "所有字段都必须填写", "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // 电话号码长度验证
            if (phone.length() != 11) {
                JOptionPane.showMessageDialog(this, "电话号码必须为11位", "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // 身份证号码长度验证
            if (idCard.length() != 18) {
                JOptionPane.showMessageDialog(this, "身份证号码必须为18位", "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            try {
                int driving = Integer.parseInt(drivingText);
                if (driving < 0) {
                    JOptionPane.showMessageDialog(this, "驾龄不能为负数", "输入错误", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                users.setIdcode(idcode);
                users.setName(name);
                users.setPhone(phone);
                users.setIdCard(idCard);
                users.setDriving(driving);
                users.setStatus((String) statusBox.getSelectedItem());

                // 检查ID号是否已存在
                sql = "select * from user where idcode='" + users.getIdcode() + "'";
                DBconnector conn = new DBconnector();
                Connection con = conn.getConnection();
                Statement stmt = null;
                ResultSet rs = null;
                try {
                    stmt = con.createStatement();
                    rs = stmt.executeQuery(sql);
                    if (rs.next()) {
                        JOptionPane.showMessageDialog(this, "该工号已经存在", "添加失败", JOptionPane.WARNING_MESSAGE);
                        return; // 工号已存在，直接返回
                    }
                    
                    // 检查身份证号是否已存在
                    sql = "select * from user where idCard='" + users.getIdCard() + "'";
                    rs = stmt.executeQuery(sql);
                    if (rs.next()) {
                        JOptionPane.showMessageDialog(this, "该身份证号已经存在", "添加失败", JOptionPane.WARNING_MESSAGE);
                        return; // 身份证号已存在，直接返回
                    }
                    
                    // 执行插入操作
                    sql = "insert into user(idcode, name, phone, idCard, driving, status) "
                            + "values('" + users.getIdcode() + "','" + users.getName() + "','" 
                            + users.getPhone() + "','" + users.getIdCard() + "'," +
                            users.getDriving() + ",'" + users.getStatus() + "')";
                            
                    int i = stmt.executeUpdate(sql);
                    if (i > 0) {
                        JOptionPane.showMessageDialog(this, "员工添加成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                        // 清空表单
                        JTidcode.setText("");
                        JTname.setText("");
                        JTphone.setText("");
                        JTidCard.setText("");
                        JTdriving.setText("");
                        statusBox.setSelectedIndex(0);
                    } else {
                        JOptionPane.showMessageDialog(this, "添加失败，请重试", "错误", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (SQLException e1) {
                    JOptionPane.showMessageDialog(this, 
                        "数据库错误: " + e1.getMessage(), 
                        "错误", 
                        JOptionPane.ERROR_MESSAGE);
                    e1.printStackTrace();
                } finally {
                    //关闭资源
                    DBconnector.closeResource(con, stmt, rs);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, 
                    "驾龄必须是有效的整数", 
                    "输入错误", 
                    JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new Add_users();
        });
    }
}
