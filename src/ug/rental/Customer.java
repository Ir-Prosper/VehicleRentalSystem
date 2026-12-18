package ug.rental;

public class Customer {
    private final String name;
    private final String address;
    private final int age;

    public Customer(String name, String address, int age) {
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Customer name must not be blank");
        }
        if (address == null || address.isBlank()){
            throw new IllegalArgumentException("Customer address must not be blank");
        }
        if(age < 18){
            throw new IllegalArgumentException("Customer must be at least 18");
        }
        this.name = name;
        this.address = address;
        this.age = age;
    }
    public String getName(){
        return name;
    }
    public String getAddress(){
        return address;
    }
    public int getAge(){
        return age;
    }
    @Override
    public String toString(){
        return name + " (" + age + ") - " + address;
    }
}
