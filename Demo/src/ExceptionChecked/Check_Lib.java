package ExceptionChecked;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Check_Lib {
	  
		

		public static int NumberFormat_Exception(String s)
		{
			int n = Integer.parseInt(s);
			return 1;
			
		}
		
		public static int NullPoiter_Exception(String s)
		{
			return s.length();
		
		}
		
		public static double InputMismatch_Exception(double d)
		{
			
			  return d;
		}
		public static int Arithmentic_Exception(int a, int b)
		{
			try {
			return a/b;
			}
			catch(ArithmeticException ae){
				System.out.println("ArithmeticException Occured");
			}
			return 4;
		}
		public static int ArrayIndexOutOfBounds_Exception(int arr[])
		{
		    try {
			return arr[10];
		    }
		    catch(ArrayIndexOutOfBoundsException aie) {
		    	System.out.println("ArrayIndexOutOfBoundsEception Occured");
		    }
		    return 5;
		}

	public static void main(String[] args) {
		
		       Scanner sc = new Scanner(System.in);         
		       String s1 = "123ABC";
		       String s2 = null;
		       int[] arr = {1,2,3,4,5};
		       
		       try{
					
					 System.out.println(NumberFormat_Exception(s1));
				}
				catch(Exception e){
					 System.out.println("NumberFormatException Occured");
				}
		      
				try {
					  System.out.println(NullPoiter_Exception(s2));
			    }
			    catch(NullPointerException ne) {
						System.out.println("NullpointerException Occured");
				}
               
	            try {
		              System.out.println(InputMismatch_Exception(sc.nextDouble()));
	            }
	            catch(InputMismatchException ie) {
	            	   System.out.println("InputMismatchException Occured");
	            	   
	             }
               
	           System.out.println(Arithmentic_Exception(7,0));
	           System.out.println(ArrayIndexOutOfBounds_Exception(arr));
		
		
		

	}


}
