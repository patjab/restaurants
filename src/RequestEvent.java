import java.util.EventObject;

public class RequestEvent extends EventObject {
	
	private String type;
	
	public RequestEvent(Object source, String type) {
		super(source);
		
		this.type = type;
	}
	
	public String getText() 
	{
		return type;
	}
}
