package org.itsup;

public class Category {
	private String name;
	private String description;
	private final String reference;
	
	public Category(String name, String description,String reference){
		this.name =name;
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
	public String getreference() {
		return reference;
	}
	
	public String toString() {
		return "Category :" +
                "\n name = " + name +
                "\n description = " + description +
                "\n reference = " + reference;
	}
}
