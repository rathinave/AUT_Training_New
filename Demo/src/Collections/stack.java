package Collections;

import java.util.Stack;



public class stack {
	
	public void push(Stack<Integer> st,int num)
	{
		st.push(num);
	}
	public  void pop(Stack<Integer> st) 
	{
		st.pop();
	}
	public  boolean isempty(Stack<Integer> st)
	{
		return st.empty();
	}
	public  int Peek(Stack<Integer> st)
	{
		return st.peek();
	}
	public int Search(Stack<Integer> st)
	{
	    
		return st.search(14);
	}
	

}
