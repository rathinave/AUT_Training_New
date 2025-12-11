package Bank;

public class BankDetails {
	
	String BankName;
	String BankIFSC;
	double BankTurnover;
	String BankManager;
	public BankDetails(String bankName, String bankIFSC, double bankTurnover, String bankManager) {
		super();
		BankName = bankName;
		BankIFSC = bankIFSC;
		BankTurnover = bankTurnover;
		BankManager = bankManager;
	}
	public BankDetails() {
		// TODO Auto-generated constructor stub
	}
	public  String toString() {
		return "BankDetails [BankName=" + BankName + ", BankIFSC=" + BankIFSC + ", BankTurnover=" + BankTurnover
				+ ", BankManager=" + BankManager + "]";
	}
	
	
	

}
