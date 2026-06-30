package model;

public class Contact {
    private String address;
    private String dateOfBirth;
    private String email;
    private String group;
    private String fullName;
    private String phoneNumber;
    private String gender;

    public Contact() {
    }

    public Contact(String address, String dateOfBirth, String email, String group, String fullName, String phoneNumber, String gender) {
        this.address = address;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.group = group;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public String getEmail() {
        return email;
    }

    public String getGroup() {
        return group;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getGender() {
        return gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
    @Override
    public String toString() {
        return String.format("SĐT: %-12s | Nhóm: %-10s | Họ tên: %-20s | Giới tính: %-5s | Địa chỉ: %-15s | Ngày sinh: %-12s | Email: %s",
                phoneNumber, group, fullName, gender, address, dateOfBirth, email);
    }
    public String toCSVFormat() {
        return phoneNumber + "," + group + "," + fullName + "," + gender + "," + address + "," + dateOfBirth + "," + email;
    }
}
