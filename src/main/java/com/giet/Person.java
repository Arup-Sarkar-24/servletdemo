package com.giet;

public class Person {
    private int sl;
    private String name;
    private int age;
    private String address;
    private String gender;
    private String email;
    private String phone;

    public Person() {}

    public Person(String name, int age, String address, String gender, String email, String phone) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.gender = gender;
        this.email = email;
        this.phone = phone;
    }

    public Person(int sl, String name, int age, String address, String gender, String email, String phone) {
        this.sl = sl;
        this.name = name;
        this.age = age;
        this.address = address;
        this.gender = gender;
        this.email = email;
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Person [sl=" + sl + ", name=" + name + ", age=" + age + ", address=" + address +
                ", gender=" + gender + ", email=" + email + ", phone=" + phone + "]";
    }

    // Getters & setters
    public int getSl() { return sl; }
    public void setSl(int sl) { this.sl = sl; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
