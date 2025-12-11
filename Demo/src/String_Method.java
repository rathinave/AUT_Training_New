
public class String_Method  {

	public static void Liberary_Method(String s1,String s2,char ch[]) {
		
		char c = s1.charAt(4); System.out.println(c);
		
		int n1 = s1.codePointAt(3); System.out.println(n1);
		
		int  n2 = s1.codePointBefore(3); System.out.println(n2);
		
		int count  = s1.codePointCount(0, 2); System.out.println(count);
		
		int compare = s1.compareTo(s2); System.out.println(compare);
		
		int compareignorecase  = s1.compareToIgnoreCase(s2); System.out.println(compareignorecase);
		
		String s3 =  s1.concat( " "+s2); System.out.println(s3);
		
		boolean b1 = s3.contains(s1); System.out.println(b1);
		
		boolean b2 = s3.contentEquals(s1); System.out.println(b2);
		
	    String New1 = String.copyValueOf(ch); System.out.println(New1);
	    
	    String New2 = String.copyValueOf(ch, 7,1); System.out.println(New2);
		 
	    String ss = String.valueOf(s3); System.out.println(ss);
	   
	}
	
	public static double  Wrapper_Class() {
		String s = "22.477";
		double d = Double.valueOf(s);
		return d;
	}
	
	public static StringBuffer rev(String s)
	{
		StringBuffer sb = new StringBuffer(s);
		return sb.reverse();
	}
	
	public static String rep(String s)
	{
		
		return s.replace("Whatsapp", "Testchat");
		
	}
	
	public static int count(String s)
	{
		
        int ct = 0;
		String str[] = s.split("\\.");
		for(@SuppressWarnings("unused") String ss:str)
		{
			//System.out.println(ss);
			ct++;
		}
	
		return ct;
	}
}
