package org.itsup.modul;

import org.itsup.Brand;
import org.itsup.Category;
import org.itsup.Client;
import org.itsup.Product;
import org.itsup.Provider;

public class Main {
	public static void main(String[] args) {
		Product p = new Product("pc", 8000, 1, "13-ak0001na");
		System.out.println(p);
		
		Client c = new Client("uchiha","abdo","0666366666","abdelmounim@gmsil.com",19,"cl-1");
		System.out.println(c);
		
		Category ct = new Category("PC gaming","pc pour  optimises pour les jeux video","CT-1");
		System.out.println(ct);
		
		Brand b = new Brand("MSI","c'est une marque des ordinateur dans le secteur du gaming","BR-1");
		System.out.println(b);
		
		Provider pv = new Provider("Micro-Star International","www.msi.com","msi@gmail.com","0636363636","casablanca","PV-1");
		System.out.println(pv);
	}

}
