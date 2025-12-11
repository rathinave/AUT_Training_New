package Collections;

import java.util.ArrayList;
import java.util.Iterator;

public class Arraylist {
	
	  public static void display(ArrayList<Integer> al)
	  {
		  al.add(77);
		  al.add(88);
		  System.out.println(al);
		  System.out.println("-------------------------------------");
		  for(int i:al)
		  {
			  System.out.println(i);
		  }
		  System.out.println("--------------------------------------");
		  Iterator<Integer> it = al.iterator();
		  while(it.hasNext())
		  {
			  System.out.println(it.next());
		  }
	  }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(11);
		al.add(22);
		al.add(33);
		al.add(44);
		al.add(55);
		al.add(66);
		display(al);
		

	}

}
