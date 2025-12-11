
public class Runner_Class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1 = "Harini";
		String s2 = "Priya";
		
		char ch[] = {'R','a','t','h','i','n','a','v','e','l'};
		
		String str = "Hello we are using Whatsapp";
		
		//String st2 = "192.168.56.17";
	
		String_Method.Liberary_Method(s1,s2,ch);
		
		System.out.println(String_Method.Wrapper_Class());
		
		System.out.println(String_Method.rev(str));
		
		System.out.println(String_Method.rep(str));
//
//		
		String st2 = "192.168.56.17";
		String st[] = st2.split("\\.");
		for(String ss:st)
		{
			System.out.println(ss);
		}
		System.out.println(String_Method.count(st2));
	}

}

