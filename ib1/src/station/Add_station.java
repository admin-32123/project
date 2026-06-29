package station;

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

public class Add_station extends JDialog implements ActionListener {
    private static final long SerialVersionUID = 1L;

    // 使用更现代的字体和颜色
    private final Font LABEL_FONT = new Font("微软雅黑", Font.BOLD, 18);
    private final Font FIELD_FONT = new Font("微软雅黑", Font.PLAIN, 16);
    private final Font BUTTON_FONT = new Font("微软雅黑", Font.BOLD, 16);
    private final Color BG_COLOR = new Color(240, 245, 249);
    private final Color FIELD_COLOR = Color.WHITE;
    private final Color BUTTON_COLOR = new Color(70, 130, 180);
    private final Color BUTTON_HOVER_COLOR = new Color(100, 149, 237);

    private JPanel formPanel;
    private JPanel buttonPanel;

    // 组件声明
    private JLabel JLstationCode = new JLabel("站点编号:");
    private JTextField JTstationCode = new JTextField();

    private JLabel JLstationName = new JLabel("站点名称:");
    private JTextField JTstationName = new JTextField();

    private JLabel JLlongitude = new JLabel("经       度:");
    private JTextField JTlongitude = new JTextField();

    private JLabel JLlatitude = new JLabel("纬      度:");
    private JTextField JTlatitude = new JTextField();

    private JLabel JLregion = new JLabel("地      区:");
    private JTextField JTregion = new JTextField();

    private JLabel JLstreet = new JLabel("街      道:");
    private JTextField JTstreet = new JTextField();

    private JButton JB1 = new JButton("添加");
    private JButton JB2 = new JButton("重置");
    private JButton JB3 = new JButton("退出");

    private String sql = "";

    public Add_station() {
        // 窗口设置
        setTitle("添加站点信息");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(BG_COLOR);
        setLayout(new BorderLayout(10, 20));
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        // 主面板
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 表单面板
        formPanel = new JPanel(new GridLayout(6, 2, 15, 15));
        formPanel.setBackground(BG_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 20, 30));

        // 配置组件样式
        configureComponents();

        // 添加组件到表单
        addFormField(JLstationCode, JTstationCode);
        addFormField(JLstationName, JTstationName);
        addFormField(JLlongitude, JTlongitude);
        addFormField(JLlatitude, JTlatitude);
        addFormField(JLregion, JTregion);
        addFormField(JLstreet, JTstreet);

        // 按钮面板
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        buttonPanel.setBackground(BG_COLOR);
        
        JB1.setPreferredSize(new Dimension(100, 35));
        JB2.setPreferredSize(new Dimension(100, 35));
        JB3.setPreferredSize(new Dimension(100, 35));
        
        buttonPanel.add(JB1);
        buttonPanel.add(JB2);
        buttonPanel.add(JB3);

        // 添加面板到主窗口
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);

        // 事件监听
        JB1.addActionListener(this);
        JB2.addActionListener(this);
        JB3.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    private void configureComponents() {
        // 设置标签样式
        JLstationCode.setFont(LABEL_FONT);
        JLstationCode.setForeground(new Color(50, 50, 50));
        JLstationName.setFont(LABEL_FONT);
        JLstationName.setForeground(new Color(50, 50, 50));
        JLlongitude.setFont(LABEL_FONT);
        JLlongitude.setForeground(new Color(50, 50, 50));
        JLlatitude.setFont(LABEL_FONT);
        JLlatitude.setForeground(new Color(50, 50, 50));
        JLregion.setFont(LABEL_FONT);
        JLregion.setForeground(new Color(50, 50, 50));
        JLstreet.setFont(LABEL_FONT);
        JLstreet.setForeground(new Color(50, 50, 50));

        // 设置文本框样式
        configureTextField(JTstationCode);
        configureTextField(JTstationName);
        configureTextField(JTlongitude);
        configureTextField(JTlatitude);
        configureTextField(JTregion);
        configureTextField(JTstreet);

        // 设置按钮样式
        configureButton(JB1);
        configureButton(JB2);
        configureButton(JB3);
    }

    private void addFormField(JLabel label, JTextField field) {
        JPanel fieldPanel = new JPanel(new BorderLayout());
        fieldPanel.setBackground(BG_COLOR);
        fieldPanel.add(label, BorderLayout.WEST);
        fieldPanel.add(field, BorderLayout.CENTER);
        formPanel.add(fieldPanel);
    }

    private void configureTextField(JTextField field) {
        field.setFont(FIELD_FONT);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        field.setBackground(FIELD_COLOR);
    }

    private void configureButton(JButton button) {
        button.setFont(BUTTON_FONT);
        button.setForeground(Color.WHITE);
        button.setBackground(BUTTON_COLOR);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // 添加悬停效果
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(BUTTON_HOVER_COLOR);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(BUTTON_COLOR);
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        // 原有功能保持不变
        if (e.getSource() == JB1) {
            station station = new station();
            station.setStationCode(JTstationCode.getText());
            station.setStationName(JTstationName.getText());
            
            try {
                station.setLongitude(Float.parseFloat(JTlongitude.getText()));
                station.setLatitude(Float.parseFloat(JTlatitude.getText()));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "请输入有效的经纬度数值", "输入错误", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            station.setRegion(JTregion.getText());
            station.setStreet(JTstreet.getText());

            sql = "select * from station where stationCode='" + station.getStationCode() + "'";
            
            DBconnector conn = new DBconnector();
            Connection con = conn.getConnection();
            Statement stmt = null;
            ResultSet rs = null;
            
            try {
                stmt = con.createStatement();
                rs = stmt.executeQuery(sql);
                
                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "该编号已经存在", "警告", JOptionPane.WARNING_MESSAGE);
                } else {
                    sql = "insert into station(stationCode,stationName,longitude,latitude,region,street) " +
                          "values('" + station.getStationCode() + "','" + station.getStationName() + "','" + 
                          station.getLongitude() + "','" + station.getLatitude() + "','" + 
                          station.getRegion() + "','" + station.getStreet() + "');";
                    
                    int i = stmt.executeUpdate(sql);
                    if (i > 0) {
                        JOptionPane.showMessageDialog(this, "添加成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                        clearFields();
                    } else {
                        JOptionPane.showMessageDialog(this, "添加失败", "错误", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (SQLException e1) {
                JOptionPane.showMessageDialog(this, "数据库错误: " + e1.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
                e1.printStackTrace();
            } finally {
                DBconnector.closeResource(con, stmt, rs);
            }
        } else if (e.getSource() == JB2) {
            clearFields();
        } else if (e.getSource() == JB3) {
            dispose();
        }
    }

    private void clearFields() {
        JTstationCode.setText("");
        JTstationName.setText("");
        JTlongitude.setText("");
        JTlatitude.setText("");
        JTregion.setText("");
        JTstreet.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new Add_station();
        });
    }
}