import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Iterator;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JComboBox;

public class RequestPanel extends JPanel {
	
	public RequestPanel()
	{
		Dimension size = getPreferredSize();
		size.width = 300;
		setPreferredSize(size);
		
		setBorder(BorderFactory.createTitledBorder("Restaurants"));
		
		JLabel typeLabel = new JLabel("Type: ");
		
		
		ArrayList<String> restaurantTypes = new ArrayList<String>();
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://sql3.freesqldatabase.com/sql3195707","sql3195707","sd4IRMyPZV");
			Statement stmt = con.createStatement();
			ResultSet typesSet = stmt.executeQuery("SELECT DISTINCT style1 FROM restaurants ORDER BY style1 ASC;");
			
		
			while(typesSet.next())
				restaurantTypes.add(typesSet.getString(1));
			
			
		}
		catch(Exception e)
		{
			
		}
		
		String[] typesOfRestaurants = new String[restaurantTypes.size()];
		for (int i = 0; i < restaurantTypes.size(); i++ )
			typesOfRestaurants[i] = restaurantTypes.get(i);
		
		JComboBox<String> typeField = new JComboBox<String>(typesOfRestaurants); 
				
		JButton addBtn = new JButton("Search");
		
		addBtn.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				String type = (String) typeField.getSelectedItem();
								
				fireDetailEvent(new RequestEvent(this, type));
			}
		});
		
		setLayout(new GridBagLayout());
		GridBagConstraints gc = new GridBagConstraints();
		
		gc.weightx = 0.5;
		gc.weighty = 0.5;
		
		gc.anchor = GridBagConstraints.LINE_END;
		gc.gridx = 0;
		gc.gridy = 0;
		add(typeLabel, gc);
		
		gc.anchor = GridBagConstraints.LINE_START;
		gc.gridx = 1;
		gc.gridy = 0;
		add(typeField, gc);
		
		gc.weighty = 10;
		gc.anchor = GridBagConstraints.FIRST_LINE_END;
		gc.gridx = 1;
		gc.gridy = 2;
		add(addBtn, gc);
	}
	
	public void fireDetailEvent(RequestEvent event) {
		Object[] listeners = listenerList.getListenerList();
		for ( int i = 0; i < listeners.length; i += 2 ) {
			if (listeners[i] == RequestListener.class ) {
				((RequestListener)(listeners[i+1])).requestEventOccured(event);
			}
		}
	}
	
	public void addRequestListener(RequestListener listener) {
		listenerList.add(RequestListener.class, listener);
	}
	
	public void removeRequestListener(RequestListener listener) {
		listenerList.remove(RequestListener.class, listener);
	}

}
