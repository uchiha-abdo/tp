package org.itsup;

public class Client {
	private String firstName;
	private String lastName;
	private String phone;
	private String email;
	private int age;
	private final String reference;
	
	public Client(String firstName,String lastName,String phone,String email,int age,String reference) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.phone = phone;
		this.email = email;
		this.age = age;
		this.reference = reference;
	}
	
	public String getFirstName() {
        return firstName;
    }
	public void setFirstName(String firstName) {
		this.firstName = firstName;
    }
	public String getLastName() {
        return lastName;
    }
	public void setLastName(String lastName) {
		this.lastName = lastName;
    }
	public String getPhone() {
        return phone;
    }
	public void setPhone(String phone) {
		this.phone = phone;
    }
	public String getEmail() {
        return email;
    }
	public void setEmail(String email) {
		this.email = email;
    }
	public int getAge() {
        return age;
    }
	public void setAge(int age) {
		this.age = age;
    }
	public String getReference() {
        return reference;
    }
	public String toString() {
    	
        return "Client :" +
                "\n firstname = " + firstName +
                "\n lastname = " + lastName +
                "\n phone = " + phone +
                "\n email = " + email +
                "\n age = " + age +
                "\n reference = " + reference;
    }

}
