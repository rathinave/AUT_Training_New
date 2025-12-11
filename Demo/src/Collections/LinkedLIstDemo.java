package Collections;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedLIstDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedList<Integer> ll = new LinkedList<>();
		ll.add(89);
		ll.add(56);
		ll.add(33);
		ll.add(14);
		//ll.clear();
		System.out.println("LinkedList: "+ll.getFirst());
		Iterator it = ll.descendingIterator();
		while(it.hasNext())
		{
			System.out.print(it.next()+" ");
		}

	}

}
