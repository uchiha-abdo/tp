package org.itsup;

public class Brand {
	private String name;
	private String description;
	private final String reference;
	
	public Brand(String name,String description,String reference) {
		this.name = name;
		this.description = description;
		this.reference = reference;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name){
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description){
		this.description = description;
	}
	public String getReference(){
		return reference;
	}
	public String toString() {
		return "Brand :" +
                "\n name = " + name +
                "\n description = " + description +
                "\n reference = " + reference;
	}
}
