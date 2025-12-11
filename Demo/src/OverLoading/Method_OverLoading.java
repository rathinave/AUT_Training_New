package OverLoading;



public class Method_OverLoading {
	
	public static void BookDetails(String BookName) {
		System.out.println("BookName: "+BookName);
	}
	
	public static void BookDetails(String BookName, double BookPrice) {
		System.out.println("BookName: "+BookName+" | "+"BookPrice: "+BookPrice);
	}
	public static void BookDetails(String BookName, double BookPrice,int Pages) {
		System.out.println("BookName: "+BookName+" | "+"BookPrice: "+BookPrice+" | "+"Pages: "+Pages);
	}

}
