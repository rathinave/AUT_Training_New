package OverLoading;

public class Construtor_OverLoading {
	
	String BookNmae;
	double Price;
	int Pages;
	
	public Construtor_OverLoading(String bookNmae) {
		BookNmae = bookNmae;
	}
	public Construtor_OverLoading(String bookNmae, double price) {
		BookNmae = bookNmae;
		Price = price;
	}
	public Construtor_OverLoading(String bookNmae, double price, int pages) {
		BookNmae = bookNmae;
		Price = price;
		Pages = pages;
	}

	
	

}
