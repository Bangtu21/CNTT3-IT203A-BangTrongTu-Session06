package BTVN;

class User{
    private int id;
    private String userName;
    private String password;
    private String email;

    public User(int id, String userName, String password, String email) {
        this.id = id;
        this.userName = userName;
        setPassword(password);
        setEmail(email);
    };

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        if(password != null && password.length() > 0){
            this.password = password;
        }else{
            System.out.println("Mật khẩu không được để trống");
        }
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email){
        String regex = "^[a-zA-Z0-9.]+@gmail\\.com$";
        if (email != null && email.matches(regex)) {
            this.email = email;
        } else {
            System.out.println("Email không hợp lệ");
        }
    }

    public void displayInfo() {
        if (email == null || password == null) {
            System.out.println("Không thể hiển thị: dữ liệu không hợp lệ");
            return;
        }
        System.out.println("ID: " + id);
        System.out.println("Username: " + userName);
        System.out.println("Email: " + email);
        System.out.println("Password: ********");
        System.out.println("--------------------");
    }
}

public class Ex06 {
    public static void main(String[] args) {
        // Hợp lệ
        User u1 = new User(1, "Bàng Trọng Tú", "tu123", "tu@gmail.com");
        u1.displayInfo();

        // Email sai
        User u2 = new User(2, "Hoàng Hải Nam", "nam123", "nam-hoang@gmail.com");
        u2.displayInfo();

        // Password rỗng
        User u3 = new User(3, "Nông Trung Anh", "", "anh@gmail.com");
        u3.displayInfo();
    }
}
