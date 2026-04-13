package cahilog12;
import javax.swing.JOptionPane;
     
      public class GUI_2D {
    	  public static void main(String [] args) {
    		  
    		  int hotel[][] = new int[7][5];
  	          int choice;

  	        do {
  	        	String menu = "\n=== HOTEL RESERVATION SYSTEM ==="
  	             + "\n 1. View Rooms"
  	             + "\n 2. Check In"
  	             + "\n 3. Check Out"
  	             + "\n 4. Exit"
  	             + "\n Enter choice: ";
  	        	
  	            choice = Integer.parseInt(JOptionPane.showInputDialog(menu));
  	            
  	            switch (choice) {

  	                case 1: // View rooms
  	                	String display = "";
  	                	
  	                	for (int x = 6; x >= 0; x--) {
  	                        display += "Floor " + (x+1)+ ": ";
  	                        
  	                        for (int y = 0; y < hotel[x].length; y++) {
  	                            display += "[" + hotel[x][y] + "]";
  	                        }
  	                        display += "\n";
  	                    }
  	                    JOptionPane.showMessageDialog(null, display);
  	                    break;

  	                case 2: // Check in
  	                    int floorin = Integer.parseInt(JOptionPane.showInputDialog( "Enter floor number (1-7): "));
  	                    int roomin = Integer.parseInt(JOptionPane.showInputDialog("Enter room number (1-5): "));
  	                   
  	                    if (floorin >= 1 && floorin <= 7 && roomin >= 1 && roomin <= 5) {
  	                        if (hotel[floorin - 1][roomin - 1] == 0) {
  	                          int confirm = JOptionPane.showConfirmDialog(
                                      null,
                                      "Confirm check-in?",
                                      "Check In",
                                      JOptionPane.YES_NO_OPTION
                              );
  	                          if (confirm == JOptionPane.YES_OPTION) {
  	                            hotel[floorin - 1][roomin - 1] = 1;
  	                            
  	                            JOptionPane.showMessageDialog(null, "Check-in successful!");
  	                          }
  	                        } else {
  	                            JOptionPane.showMessageDialog(null, "Room already occupied.");
  	                        }
  	                    }
  	                    break;

  	                case 3: // Check out
  	                	int floorout = Integer.parseInt(JOptionPane.showInputDialog("Enter floor (1-7): "));
  	                	int roomout = Integer.parseInt(JOptionPane.showInputDialog("Enter room number (1-5): "));
  	                  
  	                    if (floorout >= 1 && floorout <= 7 && roomout >= 1 && roomout <= 5) {
  	                        if (hotel[floorout - 1][roomout - 1] == 1) {
  	                        	int confirm = JOptionPane.showConfirmDialog (
  	                        			null,
  	                        			"Confirm check-out?",
  	                        			"Check Out",
  	                        			JOptionPane.YES_NO_OPTION);
  	                        			
  	                  
  	                        			
  	                        if (confirm == JOptionPane.YES_OPTION)	{	
  	                            hotel[floorout - 1][roomout - 1] = 0;
  	                            JOptionPane.showMessageDialog(null, "Check-out successful!");
  	                        }
  	                        } else {
  	                            JOptionPane.showMessageDialog(null, "Room already empty");
  	                        }
  	                    } 
  	                    break;

  	                case 4:
  	                    JOptionPane.showMessageDialog(null, "THANK YOU FOR COMING!");
  	                    break;

  	            }

  	        } while (choice != 4);
    		
    		  
    		      	  
    	  }

}
