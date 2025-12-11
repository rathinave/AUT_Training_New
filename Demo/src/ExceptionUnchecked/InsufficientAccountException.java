package ExceptionUnchecked;

public class InsufficientAccountException extends Exception{
	
	public InsufficientAccountException(String msg)
	{
		super(msg);
	}

}
