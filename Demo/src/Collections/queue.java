package Collections;

import java.util.LinkedList;
import java.util.Queue;



public class queue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue<String> q = new  LinkedList<>();
		
		q.add("Daniel");
		q.add("Gun");
		q.add("Goo Kim");
		q.add("Vasco");
		q.add("Jake");
		q.add("Samuel");
		
		for(String s:q)
		{
			System.out.print(s+" | ");
		}
		
		System.out.println();
		System.out.println("Peek Name: "+q.peek());
		
		
		

	}

}
