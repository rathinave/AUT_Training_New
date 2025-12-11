package OverLoading;

public class Main_Class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Method_OverLoading.BookDetails("Java");
		Method_OverLoading.BookDetails("Java",550.77);
		Method_OverLoading.BookDetails("Java",550.77,1500);
		
		Construtor_OverLoading co1 = new Construtor_OverLoading("Python");
		Construtor_OverLoading co2 = new Construtor_OverLoading("Java", 899.9);
		Construtor_OverLoading co3 = new Construtor_OverLoading("Java", 899.9, 1070);
		
		System.out.println(co1.BookNmae);
		System.out.println(co2.BookNmae+" "+co2.Price);
		System.out.println(co3.BookNmae+" "+co3.Price+" "+co3.Pages);
		

	}

}
