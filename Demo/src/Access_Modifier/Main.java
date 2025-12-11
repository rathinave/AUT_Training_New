package Access_Modifier;

import java.util.Arrays;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo d = new Demo();
		
		int[] arr = {10,5,3,8,7};
		d.setArr(arr);
		
		int getarr[] = d.getArr();
		
		Arrays.sort(getarr);
	    System.out.print(Arrays.toString(getarr));
	}

}
