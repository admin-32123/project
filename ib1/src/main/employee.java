package main;

import scheduling.Get_scheduling;
import scheduling.Get_schedulings;
import users.Get_users;
import users.UpdataPassword;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class employee extends JFrame implements ActionListener {
    private static final long serialVersionUID = 1L;

    // 现代化配色方案
    private static final Color PRIMARY_COLOR = new Color(65, 105, 225);    // 皇家蓝
    private static final Color SECONDARY_COLOR = new Color(100, 149, 237); // 矢车菊蓝
    private static final Color BACKGROUND_COLOR = new Color(240, 248, 255); // 爱丽丝蓝
    private static final Color BUTTON_COLOR = new Color(255, 255, 255);    // 白色
    private static final Color HOVER_COLOR = new Color(173, 216, 230);     // 浅蓝色
    private static final Color EXIT_COLOR = new Color(220, 20, 60);        // 猩红色(退出按钮颜色)

    // 字体设置
    private final Font TITLE_FONT = new Font("Microsoft YaHei", Font.BOLD, 28);
    private final Font BUTTON_FONT = new Font("Microsoft YaHei", Font.PLAIN, 18);

    // 按钮组件
    private JButton profileBtn = new JButton("个人信息查询");
    private JButton scheduleBtn = new JButton("排班信息查询");
    private JButton passwordBtn = new JButton("修改密码");
    private JButton exitBtn = new JButton("退出系统");  // 新增退出按钮
    
    String userCode;

    public employee() {
        // 初始化窗口
        initWindow();
        // 初始化UI组件
        initComponents();
        
        // 显示窗口
        this.setVisible(true);
    }

    private void initWindow() {
        // 设置窗口属性
        this.setTitle("公交管理系统 - 员工控制台");
        this.setSize(800, 600);
        this.setMinimumSize(new Dimension(600, 500));
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        
        // 设置窗口图标
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/images/employee_icon.png"));
            if (icon.getImageLoadStatus() == MediaTracker.COMPLETE) {
                this.setIconImage(icon.getImage());
            }
        } catch (Exception e) {
            System.out.println("图标加载失败: " + e.getMessage());
        }

        // 窗口关闭监听
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    private void initComponents() {
        // 主面板设置
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // 添加欢迎标题
        JPanel titlePanel = createTitlePanel();
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        
        // 添加功能按钮面板
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        
        // 添加状态栏
        JPanel statusPanel = createStatusPanel();
        mainPanel.add(statusPanel, BorderLayout.SOUTH);
        
        this.add(mainPanel);
    }

    private JPanel createTitlePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 0, 40, 0));
        
        JLabel titleLabel = new JLabel("员工自助服务", JLabel.CENTER);
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(PRIMARY_COLOR);
        
        JLabel subTitleLabel = new JLabel("欢迎使用公交管理系统", JLabel.CENTER);
        subTitleLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 18));
        subTitleLabel.setForeground(Color.GRAY);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(subTitleLabel, BorderLayout.CENTER);
        
        return panel;
    }

    private JPanel createButtonPanel() {
        // 改为4行1列的网格布局
        JPanel panel = new JPanel(new GridLayout(4, 1, 20, 20));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(50, 150, 50, 150));
        
        // 设置按钮样式
        styleButton(profileBtn, PRIMARY_COLOR);
        styleButton(scheduleBtn, SECONDARY_COLOR);
        styleButton(passwordBtn, new Color(47, 79, 79));
        styleButton(exitBtn, EXIT_COLOR);  // 设置退出按钮样式
        
        // 添加按钮
        panel.add(profileBtn);
        panel.add(scheduleBtn);
        panel.add(passwordBtn);
        panel.add(exitBtn);  // 添加退出按钮
        
        return panel;
    }

    private void styleButton(JButton button, Color color) {
        button.setFont(BUTTON_FONT);
        button.setBackground(BUTTON_COLOR);
        button.setForeground(color);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 1),
            BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        button.setFocusPainted(false);
        
        // 按钮悬停效果
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(HOVER_COLOR);
                button.setForeground(color.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(BUTTON_COLOR);
                button.setForeground(color);
            }
        });
        
        // 设置按钮动作
        button.addActionListener(this);
    }

    private JPanel createStatusPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(220, 220, 220));
        panel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY));
        
        JLabel statusLabel = new JLabel("就绪 | 登录用户: 员工 ", JLabel.LEFT);
        statusLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        
        panel.add(statusLabel, BorderLayout.WEST);
        return panel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // 查询个人信息
        if (e.getSource() == profileBtn) {
            new Get_users(userCode);
        }
        // 查询排班信息
        else if (e.getSource() == scheduleBtn) {
            new Get_scheduling(userCode);
        }
        // 修改密码
        else if (e.getSource() == passwordBtn) {
            new UpdataPassword();
        }
        // 退出系统
        else if (e.getSource() == exitBtn) {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "确定要退出系统吗?",
                "退出确认",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                new employee();
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, 
                    "界面初始化失败: " + e.getMessage(), 
                    "错误", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}

