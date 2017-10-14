import java.util.EventListener;

public interface RequestListener extends EventListener {
	
	public void requestEventOccured(RequestEvent event);

}
