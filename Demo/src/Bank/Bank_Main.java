package Bank;

public class Bank_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankDetails bd1 = new BankDetails("SBI", "SBIN000821", 100045.567, "Rathinavel");
		BankDetails bd2 = new BankDetails("HDFC", "HDFC00034", 450076.567, "Ram");
		System.out.println(bd1.toString());
		System.out.println(bd2.toString());
		
		
		String str1[] = {"SBI","HDFC","ICC"};
		String str2[] = {"SBIN00082","HDFC00052","ICC00072"};
		double d[] = {1234567433.897,45678654.987,9876544.324};
		String str3[] = {"Rathinavel","Harini","Priya"};
		BankDetails_Arr bda = new BankDetails_Arr(str1, str2, d, str3);
		
		System.out.println(bda.toString());

	}

}
