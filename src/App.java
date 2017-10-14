import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class App {
	
	public static void main(String[] args)
	{
		SwingUtilities.invokeLater( new Runnable() {
			
			public void run() {
				JFrame frame = new MainFrame("Restaurants");
				
				frame.setVisible(true);
				frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				frame.setSize(800, 600);
			}
		
		});
	}

}
