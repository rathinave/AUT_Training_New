package Bank;

import java.util.Arrays;

public class BankDetails_Arr {
	
	String BankName[] = new String[3];
	String BankIFSC[] = new String[3];
	double BankTurnover[] = new double[3];
	String BankManager[] = new String[3];
	
	
	public BankDetails_Arr(String[] bankName, String[] bankIFSC, double[] bankTurnover, String[] bankManager) {
		super();
		BankName = bankName;
		BankIFSC = bankIFSC;
		BankTurnover = bankTurnover;
		BankManager = bankManager;
	}


	@Override
	public String toString() {
		return "BankDetails_Arr [BankName=" + Arrays.toString(BankName) + "\n"+"BankIFSC=" + Arrays.toString(BankIFSC)
				+ "]";
	}
	
	
	
}
