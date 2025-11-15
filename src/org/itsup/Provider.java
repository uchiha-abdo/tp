package org.itsup;

public class Provider {
	private String companyName;
	private String website;
	private String email;
	private String phone;
	private String address;
	private final String reference;

	
	public Provider(String companyName,String website,String email,String phone,String address,String reference) {
		this.companyName = companyName;
		this.website = website;
		this.email = email;
		this.phone = phone;
		this.address = address;
		this.reference = reference;
	}
	
	public String getCompanyName(){
		return companyName;
	}
	public void setCompanyName(String companyName){
		this.companyName = companyName;
	}
	public String getWebsite(){
		return website;
	}
	public void setWebsite(String website){
		this.website = website;
	}
	public String getEmail(){
		return email;
	}
	public void setEmail(String email){
		this.email = email;
	}
	public String getPhone(){
		return phone;
	}
	public void setPhone(String phone){
		this.phone = phone;
	}
	public String getAddress(){
		return address;
	}
	public void setAddress(String address){
		this.address = address;
	}
	public String getRefernce(){
		return reference;
	}
	public String toString() {
		return "Provider :" +
                "\n companyName = " + companyName +
                "\n website = " + website +
                "\n email = " + email +
                "\n phone = " + phone +
                "\n address = " + address +
                "\n reference = " + reference;
	}
}
