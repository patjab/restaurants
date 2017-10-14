import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Font;
import java.awt.Insets;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class MainFrame extends JFrame {
	
	public MainFrame(String title)
	{
		super(title);
		
		setLayout(new BorderLayout());
		
		RequestPanel requestPanel = new RequestPanel();
		JTextArea textArea = new JTextArea();
		textArea.setEditable(false);
		textArea.setMargin(new Insets(12,12,12,12));
		textArea.setFont(new Font("Futura", 14, 14));		
		
		Container c = getContentPane();
		
		c.add(textArea, BorderLayout.CENTER);
		c.add(requestPanel, BorderLayout.WEST);
		
		requestPanel.addRequestListener(new RequestListener() {

			public void requestEventOccured(RequestEvent event) {
				try {
					Class.forName("com.mysql.jdbc.Driver");
					Connection con = DriverManager.getConnection("jdbc:mysql://sql3.freesqldatabase.com/sql3195707","sql3195707","sd4IRMyPZV");
					Statement stmt = con.createStatement();
					String restaurantType = event.getText();
		            ResultSet restaurantSet = stmt.executeQuery("SELECT restaurant, location, ID FROM restaurants WHERE style1='" + restaurantType + "' OR style2='" + restaurantType + "' OR style3='" + restaurantType + "';");
					
		            textArea.setText("");
		            
		            while (restaurantSet.next())
	                    textArea.append(restaurantSet.getString(1) + "\n");	
		            
					con.close();
				}
				catch(Exception e) {
					System.out.println(e);
				}
			}
			
		});
				
		
		

	}

}
