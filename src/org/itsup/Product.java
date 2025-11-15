package org.itsup;

public class Product {
	private String name;
	private double price;
	private int qte;
	private final String reference;
	
	public Product(String name, double price, int qte, String reference) {
        this.name = name;
        this.price = price;
        this.qte = qte;
        this.reference = reference;
    }

	public String getName() {
        return name;
    }
	public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public int getQte() {
        return qte;
    }
    public void setQte(int qte) {
        this.qte = qte;
    }

    public String getReference() {
        return reference;
    }
    public String toString() {
    	
        return "Product :" +
                "\n name = " + name +
                "\n price = " + price +
                "\n qte = " + qte +
                "\n reference = " + reference;
    }

}
