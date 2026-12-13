package booking;

public class Customer {
    private final String name;
    private final String email;
    private final String phone;

    public Customer(String name, String email, String phone) {
        if (name == null || name.trim().isEmpty() || email == null || email.trim().isEmpty() || phone == null
                || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Fields cannot be empty!!");
        }
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}