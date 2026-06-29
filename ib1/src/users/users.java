package users;

public class users {

    // 学号
    private String idcode;
    // 姓名
    private String name;

    private String password;
    // 电话
    private String phone;
    // 身份证
    private String idCard;
    // 驾驶年龄
    private int driving;
    // 状态
    private String status;

    // private String userName;


    public users(String idcode, String name, String password, String phone, String idCard, int driving, String status) {
        this.idcode = idcode;
        this.name = name;
        this.password = password;
        this.phone = phone;
        this.idCard = idCard;
        this.driving = driving;
        this.status = status;
    }

    public String getIdcode() {
        return idcode;
    }

    public void setIdcode(String idcode) {
        this.idcode = idcode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public int getDriving() {
        return driving;
    }

    public void setDriving(int driving) {
        this.driving = driving;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public users() {
    }
}
