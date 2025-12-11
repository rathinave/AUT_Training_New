package Collections;

import java.util.Collections;
import java.util.Iterator;
import java.util.Stack;


public class Stack_Runner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		stack s = new stack();
		Stack<Integer> st = new Stack<Integer>();
		s.push(st, 50);
		s.push(st, 40);
		s.push(st, 30);
		s.push(st, 20);
		s.push(st, 10);
		
		System.out.println("Stack Elements: "+st);
		
		s.pop(st);
		System.out.println("After Pop:"+st);
		
		System.err.println("Boolean: "+s.isempty(st));
		
		System.out.println("Peek  Element: "+s.Peek(st));

		
		Collections.sort(st);
		System.out.println("Sorted Stack: "+st);
		
		System.out.println("Position Of 14: "+s.Search(st));
		
		Iterator<Integer> it = st.iterator();
		System.out.print("Using Iterator: ");
		while(it.hasNext())
		{
			System.out.print(" "+it.next());
		}
		
		System.out.println();
		System.out.println("ElementAt: "+st.elementAt(0));

		Stack<Integer> s1 = new Stack<>();
		s1.addAll(st.subList(0, 2));
	    System.out.println(s1);

	}

}
