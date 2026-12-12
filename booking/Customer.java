package booking;

public class Customer {
    private String name;
    private String email;
    private int phone;

    public Customer(String name, String email, int phone) {
        setName(name);
        setEmail(email);
        setPhone(phone);
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }

    public int getPhone() {
        return phone;
    }
}