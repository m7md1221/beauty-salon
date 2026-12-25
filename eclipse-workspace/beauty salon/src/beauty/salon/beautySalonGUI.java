package beauty.salon;
import javax.swing.*;

import java.awt.event.ActionListener;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.awt.event.ActionEvent;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.DataFormatException;
import java.util.List;
import java.util.ArrayList;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
//import java.time.temporal.ChronoUnit;
import java.util.Date;


public class beautySalonGUI extends JFrame implements ActionListener{
		       List <customer> customers=new ArrayList<>(); 
	           List <service> services=new ArrayList<>(); 
	           List <Appointment> Appointments=new ArrayList<>(); 
		      double totalprice;
		      Map <String,Double> membership_disCount= new HashMap<>();
		       SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		       ///////////////////////////////////////////////////////////////////////////////
		       ///////////////////////////////////////////////////////////////////////////////
		       String[] buttonLabels = {"Add Customer", "Edit Customer", "Delete Customer", "Add Service", 
                       "Edit Service", "Delete Service", "View Appointments", "View Customers","editAppointment","deleteAppointment"};
		     String[] times = {"9:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00", "16:00"};
		     String[] timedat =new String[80];
		     int timdat;
		     int[] time = {9, 10, 11, 12, 13, 14, 15, 16};
		     String[] columnNames = { "", "", "", "", ""};
		     JButton[] buttons = new JButton[10];
		     GridLayout gridlayout;
		     JButton[][] button=new JButton[8][8];
		     JTextField  tex1,tex2,tex3,tex4,tex5,tex6,tex7,tex8;
		     JComboBox com1,com2,com3,com4,com5,com6,com7,com8,com9,com10,com11,com12,com13,com14,com15,com16,com17;
		     String[] arr= {"silver","Gold","Platinum"};
		     double [] arrr= {0.10,0.20,0.40};
		     String[] ar1= {"15 Minutes","30 Minutes","1 Hour"};
		     String tim= "time";
		     String[] s;
		     int com177;
 	        Date[] dates = new Date[8];
 	       ObjectOutputStream output,output1,output2,output3,output4;
 	       ObjectInputStream Input,Input1,Input2,Input3,Input4;
 	        int[] dltindsx;
 	       int j=0;
		     
				public beautySalonGUI() {
		        	  
					membership_disCount.put(arr[0],arrr[0]);
					membership_disCount.put(arr[1],arrr[1]);
					membership_disCount.put(arr[2],arrr[2]);
					
					
					
					
					
		        	          setTitle("Beauty Salon Management System");
		        	          setSize(1000, 800);
		        	          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		        	          
		        	          setLayout(new BorderLayout());
                             
		        	          loadFile();
		        	          loadFileser();
		        	          loadFileapp();
		        	         if(Appointments.size()!=0)loadFilebut();
		        	          
		        	          JPanel leftPanel = new JPanel();
		        	          leftPanel.setLayout(new GridLayout(5, 2));

		        	         
                               int k=0;
		        	          for (String label : buttonLabels) {
		        	        	  
		        	        	  buttons[k] = new JButton(label);
		        	        	  //buttons[k].setForeground(Color.);
		        	               buttons[k].addActionListener(this); 
		        	               //buttons[k].setBackground(Color.magenta);
		        	              leftPanel.add(buttons[k]);k++;
		        	              
		        	          }
		        	          JPanel centerPane2l = new JPanel();
			        	         centerPane2l.setLayout(new BorderLayout());

		        	          add(leftPanel, BorderLayout.WEST);
		        	          JPanel centerPanel = new JPanel();
		        	         centerPanel.setLayout(new GridLayout(9,5));

		        	         JPanel centerPanell = new JPanel();
		        	         centerPanell.setLayout(new GridLayout(0,1));
		        	         
		        	        	 JLabel label11 = new JLabel("______________________"
		        	        	 		+ "_____{Times}____________________________");
		        	        	 
		        	        	 label11.setForeground(Color.DARK_GRAY);
		        	          label11.setHorizontalAlignment(JLabel.CENTER);
		        	           Font f= new Font("Monospaced",Font.BOLD,19); 
		        	           label11.setFont(f);
		        	          centerPanell.add(label11);
		        	         
		        	        centerPanell.setBackground(Color.LIGHT_GRAY);
		        	          
		        	        centerPane2l.add(centerPanell, BorderLayout.NORTH);
                            
		        	        Date date = new Date();
		        	        for(int i=0;i<8;i++) {
		        	        
		        	      dates[i]=new Date(date.getTime()+(i*24*60*60*1000));
		        	        }
		        	        LocalDate initialDate =LocalDate.now();
		        	        
		        	       
		        	       for( int r=0;r<5;r++){
		        	    	  
		        	        columnNames[r]= dateFormat.format(dates[r]);
		        	    	   
		        	    	   
		        	        }
		        	        for (String label : columnNames) {
		        	        	
                            	 
                            	 JLabel label1 = new JLabel(label);
                            	 label1.setHorizontalAlignment(label1.CENTER);
		        	              centerPanel.add(label1);
		        	           centerPanel.setBackground(Color.lightGray);
		        	         	
		        	           }
                           
		        	         
                             int j=0;
                             	 	  ///////////////////////////////////////////////////////////////////////////////////////////////////////////////
		        	          for (String label : times) {
		        	        	
		        	        	
		        	         for(int i=0;i<5;i++) {
		        	        	 
		        	        	 button[j][i] = new JButton(label);
		        	        	 for(int o=0;o<40;o++) {
		        	        		 
		        	        	 
		        	            int k1 =o+1;
		        	        	 if(times[j].equals(timedat[o])) {
		        	        	  
		        	        		 if(dateFormat.format(dates[i]).equals(timedat[k1])){
		        	        	      
		        	        	      timdat+=2;
		        	        	      
		        	        		 button[j][i].setBackground(Color.red); 
		        	        		
		        	        		
		        	        	 }}
		        	        	}
		        	        	 
		        	        	 if(!button[j][i].getBackground().equals(Color.red)) button[j][i].setBackground(Color.green);
		        	              
		        	              centerPanel.add(button[j][i]);
		        	              button[j][i].addActionListener(this);
		        	        	 }j++;}
                               // System.out.println(timdat);
		        	          centerPane2l.add(centerPanel, BorderLayout.CENTER);
		        	          add(centerPane2l, BorderLayout.CENTER);
		        	          
		      
		          
		          }

		        	      @Override////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		        	      //////////////////////////*********************************-******************************************************************************************************
		        	     //******************************************************************************************************************************************************************
				public void actionPerformed(ActionEvent e) {
		        	    	 
		        	    	  
		        	    	  
		        	    	  if(buttons[0]==e.getSource()) {
                	  
                	 JLabel label1 = new JLabel("NAME:");
                	 JLabel label2 = new JLabel("phone Number:");
                	 JLabel label3 = new JLabel("Membership Type:");
                       tex1=new JTextField(10);
                       tex2=new JTextField(10);
                	  com1=new JComboBox(arr);
                	 com1.setMaximumRowCount(3);
                	 JPanel pan=new JPanel ();
                	pan.setLayout(new GridLayout(4,2));
                	 pan.add(label1);
                	 pan.add(tex1);
                	 pan.add(label2);
                	 pan.add(tex2);
                	 pan.add(label3);
                	 pan.add(com1);
                	 pan.setSize(300,130);
                	 int result = JOptionPane.showConfirmDialog(this, pan, "Add Customer", JOptionPane.OK_CANCEL_OPTION);
                	 if(result==JOptionPane.OK_OPTION)
                			 addCustomerDialog();
   	    		  

                	 
                	 
                	 
                	 
                	   
                   }
                    if(buttons[1]==e.getSource()) {
                    	if(customers.size()!=0) {  
                     s=new String[customers.size()];;
                   	  
                   	
                   	 JPanel pan1=new JPanel ();
                   	 int i=0;
                   	 for(customer r:customers) {
                   		 s[i]=r.toString();
                   		 i++;	
                   		
                   	 } 
                   	 com2=new JComboBox(s);
                   	 com2.setMaximumRowCount(3);
                   	 pan1.add(com2);
                   	 pan1.setSize(300,130);
                   	int result = JOptionPane.showConfirmDialog(this, pan1, "select Customer", JOptionPane.OK_CANCEL_OPTION);
                   	if(result==JOptionPane.OK_OPTION)
                   		{
                   	if(customers.size()!=0) {
                   	}
                   	 JLabel label1 = new JLabel("NAME:");
                	 JLabel label2 = new JLabel("phone Number:");
                	 JLabel label3 = new JLabel("Membership Type:");
                	
                       tex3=new JTextField(customers.get(com2.getSelectedIndex()).getname());
                       tex4=new JTextField(customers.get(com2.getSelectedIndex()).getphoneNumber());
                	  com3=new JComboBox(arr);
                	 com3.setMaximumRowCount(3);
                	 JPanel pan=new JPanel ();
                	pan.setLayout(new GridLayout(4,2));
                	 pan.add(label1);
                	 pan.add(tex3);
                	 pan.add(label2);
                	 pan.add(tex4);
                	 pan.add(label3);
                	 pan.add(com3);
                	 pan.setSize(300,130);
                	 int result1 =JOptionPane.showConfirmDialog(this, pan, "Edit Customer", JOptionPane.OK_CANCEL_OPTION);
                	 if(result1==JOptionPane.OK_OPTION){
                		{String name = tex3.getText();
	        	      String phone= tex4.getText();
	        	      String Membership_type = arr[com3.getSelectedIndex()];
	        	      customer cust=new customer(name,phone,Membership_type);
                	  
                	  for(int t=0;t<Appointments.size();t++) {
                 			Appointment a=Appointments.get(t);
                			if(a.Customer.toString().equals(customers.get(com2.getSelectedIndex()).toString())) {
                				totalprice=a.getService().getprice()-(membership_disCount.get(cust.getmembership_type())*a.getService().getprice());
                				a.settotalprice(totalprice);
                				a.setCustomer(cust);
                			}}
	        	      saveToFileapp();
	        	      
	        	      editCustomerDialog(cust);
	        	      
                	}
                   }}}else JOptionPane.showMessageDialog(this, "No Customer exist!", "ERROR!", JOptionPane.OK_OPTION);}
                    if(buttons[2]==e.getSource()) {
                    	if(customers.size()!=0) {
                    	s=new String[customers.size()];;
                     	  
                       	
                      	 JPanel pan1=new JPanel ();
                      	 int i=0;
                      	 for(customer r:customers) {
                      		 s[i]=r.toString();
                      		 i++;	
                      		
                      	 } 
                      	 com4=new JComboBox(s);
                      	 com4.setMaximumRowCount(3);
                      	 pan1.add(com4);
                      	 pan1.setSize(300,130);
                      	int result1 =JOptionPane.showConfirmDialog(this, pan1, "select Customer", JOptionPane.OK_CANCEL_OPTION);
                      	if(result1==JOptionPane.OK_OPTION){
                      	if(customers.size()!=0) {int result = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this customer?", 
                      			"delete customer", JOptionPane.YES_NO_OPTION);
                      	if(result==JOptionPane.YES_OPTION) {
                      	 int e1=0;
                      	dltindsx=new int[40];
                      		for(Appointment a:Appointments) {
                      			if(a.Customer.toString().equals(customers.get(com4.getSelectedIndex()).toString())) {
                      				dltindsx[e1]=Appointments.indexOf(a);
                      				
                      				
                      				//System.out.println(dltindsx[e1]);
                      				e1++;
                      			}
                      		}
                      		j=0;
                      		for(int l=0;l<e1;l++) {
                      			//System.out.println(dltindsx[l]);
                      			com177=dltindsx[l]-j;
                      		deleteAppointment();j++;
                      		}
                      		
                      		
                      		DeleteCustomerDialog();
                      		JOptionPane.showMessageDialog(this, "Done delete customer","delete ", JOptionPane.CLOSED_OPTION);
                      	}}}}else JOptionPane.showMessageDialog(this, "this customer is not exist!","ERROR", JOptionPane.ERROR_MESSAGE);
                      	 
                    }
                    if(buttons[3]==e.getSource()) {
                    	 JLabel label1 = new JLabel("NAME:");
                    	 JLabel label2 = new JLabel("Duration:");
                    	 JLabel label3 = new JLabel("Price:");
                           tex5=new JTextField(10);
                           tex6=new JTextField(10);
                    	  com5=new JComboBox(ar1);
                    	 com5.setMaximumRowCount(5);
                    	 JPanel pan=new JPanel ();
                    	pan.setLayout(new GridLayout(4,2));
                    	 pan.add(label1);
                    	 pan.add(tex5);
                    	 pan.add(label2);
                    	 pan.add(com5);
                    	 pan.add(label3);
                    	 pan.add(tex6);
                    	 pan.setSize(300,130);
                    	 int result = JOptionPane.showConfirmDialog(this, pan, "Add Source", JOptionPane.OK_CANCEL_OPTION);
                    	 if(result==JOptionPane.YES_OPTION) addServiceDialog();
                    }
                    if(buttons[4]==e.getSource()) {
                    	if(services.size()!=0) {
                    		s=new String[services.size()];
                    	
                      	  
                        	
                       	 JPanel pan1=new JPanel ();
                       	 int i=0;
                       	 for(service r:services) {
                       		 s[i]=r.toString();
                       		 i++;	
                       		
                       	 } 
                       	 com6=new JComboBox(s);
                       	 com6.setMaximumRowCount(5);
                       	 pan1.add(com6);
                       	 pan1.setSize(300,130);
                       	int result =JOptionPane.showConfirmDialog(this, pan1, "select service", JOptionPane.OK_CANCEL_OPTION);
                        if(result==JOptionPane.YES_OPTION) {
                        	if(services.size()!=0) {
                        
                       	 JLabel label1 = new JLabel("NAME:");
                    	 JLabel label2 = new JLabel("Duration:");
                    	 JLabel label3 = new JLabel("Price:");
                           tex7=new JTextField(services.get(com6.getSelectedIndex()).getname());
                           tex8=new JTextField(Double.toString(services.get(com6.getSelectedIndex()).getprice()));
                    	  com7=new JComboBox(ar1);
                    	 com7.setMaximumRowCount(5);
                    	 JPanel pan=new JPanel ();
                    	pan.setLayout(new GridLayout(4,2));
                    	 pan.add(label1);
                    	 pan.add(tex7);
                    	 pan.add(label2);
                    	 pan.add(com7);
                    	 pan.add(label3);
                    	 pan.add(tex8);
                    	 pan.setSize(300,130);
                    	 int result1 =JOptionPane.showConfirmDialog(this, pan, "Edit service", JOptionPane.OK_CANCEL_OPTION);
                         if(result1==JOptionPane.YES_OPTION) {                  
                        	 String name = tex7.getText();
                         
	        	    	 String Duration=ar1[com7.getSelectedIndex()];
	        	    	 double Price =Double.parseDouble(tex8.getText());
	        	    	 service ser=new service(name,Duration,Price);
	        	    	
	        	    	 
                       	int edindsx= 0;
                       		for(int t=0;t<Appointments.size();t++) {
                       			Appointment a=Appointments.get(t);
                       			if(a.Service.toString().equals(services.get(com6.getSelectedIndex()).toString())) {
                       				/*edindsx=Appointments.indexOf(a);
                       				customer c = a.Customer;
                       				Date d = a.date;
                       				double p = (a.totralprice-services.get(com6.getSelectedIndex()).getprice())+ser.getprice();
                       				Appointment ap = new Appointment(c,ser,d,p);
                       				Appointments.remove(edindsx);
                       				Appointments.add(edindsx, ap);*/
                       				totalprice=ser.getprice()-(membership_disCount.get(a.getCustomer().getmembership_type())*ser.getprice());
                       				a.settotalprice(totalprice);
                       				a.setService(ser);
                       				
                       				
                       				
                       			}
                       		}
                       	 
                       		
	        	    	 saveToFileapp();
	        	    	 
	        	    	 editServiceDialog(ser);
                    	
                       	}}}}else JOptionPane.showMessageDialog(this, "No services exist!","ERROR", JOptionPane.ERROR_MESSAGE);
                    }
                    if(buttons[5]==e.getSource()) {
                    	if(services.size()!=0) {
                        	s=new String[services.size()];;
                         	  
                           	
                          	 JPanel pan1=new JPanel ();
                          	 int i=0;
                          	 for(service r:services) {
                          		 s[i]=r.toString();
                          		 i++;	
                          		
                          	 } 
                          	 com8=new JComboBox(s);
                          	 com8.setMaximumRowCount(3);
                          	 pan1.add(com8);
                          	 pan1.setSize(300,130);
                          	int result1 =JOptionPane.showConfirmDialog(this, pan1, "select service", JOptionPane.OK_CANCEL_OPTION);
                          	if(result1==JOptionPane.OK_OPTION){
                          	int result = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this service?", 
                          			"delete service", JOptionPane.YES_NO_OPTION);
                          	if(result==JOptionPane.YES_OPTION) {
                          		int e1=0;
                              	dltindsx=new int[40];
                              		for(Appointment a:Appointments) {
                              			if(a.Service.toString().equals(services.get(com8.getSelectedIndex()).toString())) {
                              				dltindsx[e1]=Appointments.indexOf(a);
                              				
                              				
                              				//System.out.println(dltindsx[e1]);
                              				e1++;
                              			}
                              		}
                              		j=0;
                              		for(int l=0;l<e1;l++) {
                              			//System.out.println(dltindsx[l]);
                              			com177=dltindsx[l]-j;
                              		deleteAppointment();j++;
                              		}
                          		
                          		deleteServiceDialog();JOptionPane.showMessageDialog(this, "Done delete service","delete ", JOptionPane.CLOSED_OPTION);
                          	}}}else JOptionPane.showMessageDialog(this, "No services exist!","ERROR", JOptionPane.ERROR_MESSAGE);}
                    
                    
                    if(buttons[6]==e.getSource()) {
                    	if(Appointments.size()!=0) {
                    	Box box=Box.createHorizontalBox();
                   	  JTextArea area1 =new JTextArea(10,30);
                   	     
                    	 area1.setText(Appointments.toString());
                    	 area1.setEditable(false);
                    	box.add(new JScrollPane(area1));
                    	

                    
                   	JOptionPane.showMessageDialog(this, box, "Appointments", JOptionPane.QUESTION_MESSAGE);
                      	
                      
                    	
                    }else JOptionPane.showMessageDialog(this, "No Appointment exist!", "ERROR!", JOptionPane.OK_OPTION);}
                    if(buttons[7]==e.getSource()) {
                    	if(customers.size()!=0) {
                    	Box box=Box.createHorizontalBox();
                 	  JTextArea area1 =new JTextArea(10,15);
                 	
                  	 area1.setText(customers.toString());
                  	 area1.setEditable(false);
                  	box.add(new JScrollPane(area1));
                  	

                  
                 	JOptionPane.showMessageDialog(this, box, "customers", JOptionPane.QUESTION_MESSAGE);
                    	
                    	
                    	
                    }else JOptionPane.showMessageDialog(this, "No Customer exist!", "ERROR!", JOptionPane.OK_OPTION);}
                    if(buttons[8]==e.getSource()) {
                    	if(Appointments.size()!=0) {		
                    	s=new String[Appointments.size()];
                    	  
                    	
                      	 JPanel pan1=new JPanel ();
                      	 int i=0;
                      	 for(Appointment r:Appointments) {
                      		 s[i]=r.toString();
                      		 i++;	
                      		
                      	 } 
                      	 com12=new JComboBox(s);
                      	 com12.setMaximumRowCount(5);
                      	 pan1.add(com12);
                      	 pan1.setSize(300,130);
                      	int result = JOptionPane.showConfirmDialog(this, pan1, "select Appointment", JOptionPane.OK_CANCEL_OPTION);
                      	if(result ==JOptionPane.OK_OPTION) {
                      	if(Appointments.size()!=0) {
                      		JLabel label1 = new JLabel("customer:");
                          	 JLabel label2 = new JLabel("service:");
                          	JLabel label3 = new JLabel("Date:");
                          	 JLabel label4 = new JLabel("time:");
                          	JLabel label5 = new JLabel(dateFormat.format(Appointments.get(com12.getSelectedIndex()).date));
                          	
                          	int x =(com12.getSelectedIndex()*2)+1;
                          	
                          	
                          	
                          	JLabel label6 = new JLabel(timedat[x]);
                              s=new String[customers.size()];;
                          	   JPanel pan9=new JPanel ();
                           	pan9.setLayout(new GridLayout(4,2));
                                 	
                                	 int i1=0;
                                	 for(customer r:customers) {
                                		 s[i1]=r.toString();
                                		 i1++;	
                                		
                                	 }
                                	 com13=new JComboBox(s);
                                	 com13.setMaximumRowCount(3);
                                	 pan9.add(label1);
                                	 pan9.add(com13);
                                	 pan9.setSize(300,130);
                                	 s=new String[services.size()];
                              	  
                              	
                                	 int i11=0;
                                	 for(service r:services) {
                                		 s[i11]=r.toString();
                                		 i11++;	
                                		
                                	 } 
                                	 com14=new JComboBox(s);
                                	 com14.setMaximumRowCount(5);
                                	 pan9.add(label2);
                                    pan9.add(com14);
                                    
                             	   pan9.add(label3);
                                  pan9.add(label5);
                                 
                             	 pan9.add(label4);
                                pan9.add(label6);
                                	 pan9.setSize(300,130); 
                                	 int result1 = JOptionPane.showConfirmDialog(this, pan9, "edit Appointment", JOptionPane.OK_CANCEL_OPTION);
                                	 if(result1 ==JOptionPane.OK_OPTION) {
                                	 customer cus = customers.get(com13.getSelectedIndex());
        		        	    	 service ser = services.get(com14.getSelectedIndex()); 
        		        	    	 Date date=Appointments.get(com12.getSelectedIndex()).date;
        		        	    	 String hour=timedat[x];
        		        	    	 totalprice=ser.getprice()-(membership_disCount.get(cus.getmembership_type())*ser.getprice());
        		        	    	 Appointment app= new Appointment(cus,ser,date,totalprice);
        		        	    	editAppointmentDialog(app);
                          			 
                          	
	        	                	
                    }}}}else JOptionPane.showMessageDialog(this, "No Appointment exist!", "ERROR!", JOptionPane.OK_OPTION);
                    	}
                    if(buttons[9]==e.getSource()) {
                    	if(Appointments.size()!=0) {	
                    	s=new String[Appointments.size()];
                  	  
                    	
                     	 JPanel pan1=new JPanel ();
                     	 int i=0;
                     	 for(Appointment r:Appointments) {
                     		 s[i]=r.toString();
                     		 i++;	
                     		
                     	 } 
                     	 com17=new JComboBox(s);
                     	 com17.setMaximumRowCount(5);
                     	 pan1.add(com17);
                     	 pan1.setSize(300,130);
                     	int result1= JOptionPane.showConfirmDialog(this, pan1, "select Appointment", JOptionPane.OK_CANCEL_OPTION);
                     	 if(result1 ==JOptionPane.OK_OPTION) {
                     	if(Appointments.size()!=0) {int result = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this Appointment?"
                      			, "delete Appointment" , JOptionPane.YES_NO_OPTION);
                      	if(result==JOptionPane.YES_OPTION) {
                      		
                      		
		        	    	 
                           com177=com17.getSelectedIndex();
                           
                           
                          	deleteAppointment();
                          	
                      		
                      		
                      		
                      		
                    }}}}
                    	
                    
                    	else JOptionPane.showMessageDialog(this, "No Appointment exist!", "ERROR!", JOptionPane.OK_OPTION);
                    
                    }
                    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
                    for(int j=0;j<8;j++) {
                    for(int i=0;i<6;i++) {
                    if(button[j][i]==e.getSource()) {
                    	if(services.size()!=0&&customers.size()!=0) {
                    	
                    	JLabel label1 = new JLabel("customer:");
                   	 JLabel label2 = new JLabel("service:");
                   	 JLabel label3 = new JLabel("Date:");
                   	 JLabel label4 = new JLabel("time:");
                   	 JLabel label5 = new JLabel(dateFormat.format(dates[i]));
                   	 JLabel label6 = new JLabel(times[j]);

                    	
                    	s=new String[customers.size()];
                      	   JPanel pan9=new JPanel ();
                    	pan9.setLayout(new GridLayout(4,2));
                        	
                       	 int i1=0;
                       	 for(customer r:customers) {
                       		 s[i1]=r.toString();
                       		 i1++;	
                       		
                       	 }
                       	 com10=new JComboBox(s);
                       	 com10.setMaximumRowCount(3);
                       	 pan9.add(label1);
                       	 pan9.add(com10);
                       	 pan9.setSize(300,130);
                       	 s=new String[services.size()];
                     	  
                     	
                       	 int i11=0;
                       	 for(service r:services) {
                       		 s[i11]=r.toString();
                       		 i11++;	
                       		
                       	 } 
                       	 com11=new JComboBox(s);
                       	 com11.setMaximumRowCount(5);
                       	 pan9.add(label2);
                         pan9.add(com11);
                       	 pan9.setSize(300,130);
                       	 pan9.add(label3);
                       	 pan9.add(label5);
                       	 pan9.add(label4);
                       	 pan9.add(label6);

                       	 
                    	if(button[j][i].getBackground()!=Color.red) {
                    		int result= JOptionPane.showConfirmDialog(this, pan9, "Add Appointmint", JOptionPane.OK_CANCEL_OPTION);
                    	
                    	if(result==JOptionPane.YES_OPTION) {
                    		button[j][i].setBackground(Color.red);
                    	if(timdat<40) {
      	        	         timdat++;
                    		timedat[timdat]=times[j];
                    		timdat++;
                    		timedat[timdat]=dateFormat.format(dates[i]);
                    
                    	}
                    	totalprice+=services.get(com11.getSelectedIndex()).getprice();
                    	
                    		Date date= dates[i];
                    	
	        	    	 String hour =times[j];
	        	    	 ////////////////////*****************************************************************
	        	    	 addAppointmentDialog(date, hour);
                    	}
                    	
                    	
                    	}else JOptionPane.showMessageDialog(this, "this date has been chosen", "booked up!", JOptionPane.OK_OPTION);
                    	}
                    else JOptionPane.showMessageDialog(this, "Add customer and service", "ERROR!", JOptionPane.OK_OPTION);
                    
                    }}}                	 
                    
                   
				}
		        	      
		        	      
		        	      ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		        	      //*****************************************************************************************************************************************************************************
		        	      //**************************************************************************************************************************************************************************
		        	      
		        	      public void addCustomerDialog() {
		        	    	 String name = tex1.getText();
		        	    	 String phone= tex2.getText();
		        	    	 String Membership_type = arr[com1.getSelectedIndex()];
                             customer cust=new customer(name,phone,Membership_type);
                             customers.add(cust);
                             saveToFile();
		        	      
		        	      }
		        	      public void editCustomerDialog(customer customer) {
		        	    	  
			        	      customers.add(customer);
			        	      customers.remove(com2.getSelectedIndex());
	                             saveToFile();

		        	    	  
		        	      }
		        	      public void DeleteCustomerDialog() {
		        	    	  customers.remove(com4.getSelectedIndex());
	                             saveToFile();

		        	      }
		        	      public void addServiceDialog() {
		        	    	  String name = tex5.getText();
			        	    	 String Duration=ar1[com5.getSelectedIndex()];
			        	    	 double Price =Double.parseDouble(tex6.getText());
			        	    	 service ser=new service(name,"Duration",Price);
			        	    	
			        	    	 services.add(ser);
			        	    	 saveToFileser();
			        	    	
		        	      }
		        	      public void editServiceDialog(service service) {
		        	    	  services.add(service);
		        	    	  services.remove(com6.getSelectedIndex());
			        	    	 saveToFileser();

		        	      }
		        	      public void deleteServiceDialog() {
		        	    	 
		        	    	  services.remove(com8.getSelectedIndex());
			        	    	 saveToFileser();

		        	      }
		        	      public void addAppointmentDialog(Date date,String hour) {
		        	    	 customer cus = customers.get(com10.getSelectedIndex());
		        	    	 service ser = services.get(com11.getSelectedIndex()); 
		        	    	 totalprice=ser.getprice()-(membership_disCount.get(cus.getmembership_type())*ser.getprice());
		        	    	 
		        	    	 
		        	    	 Appointment app= new Appointment(cus,ser,date,totalprice);
		        	    	 Appointments.add(app);
		        	    	 //AppointmentMap.put(cus,hour );
		        	    	
		        	    	 saveToFileapp();
		        	    	 saveToFilebut();
		        	    	  
		        	      }
		        	      public void editAppointmentDialog(Appointment a) {
		        	    	 
		        	    	  Appointments.remove(com12.getSelectedIndex());
		        	    	  Appointments.add(a);
			        	    	 saveToFileapp();

		        	      }
		        	      public void deleteAppointment() {
		        	    	  int r=0;
	                      		 int l=0;  
	                      		 
	                      		for(int i1=0;i1<5;i1++) {
	                      			if	(dateFormat.format(dates[i1]).equals(dateFormat.format(Appointments.get(com177).date))) {
	                      			l=i1;	
	                      		    //System.out.println(l+":l");
	                      			}}
	                      		int x =((com177)*2)+1;
	                      		//System.out.println(com177+j);
	                          	for(int i1=0;i1<8;i1++) {//System.out.println(times[i1]+"]]]]]]]]]]]]"+timedat[x]+"x:"+x);
	                          	if(times[i1].equals(timedat[x])) {
	                          	r=i1; 
	                          	//System.out.println(r+":r");
		
	                          	}
	                          	}
	                          	button[r][l].setBackground(Color.green);
	                          	
	                          	ArrayList<String> arrayList = new ArrayList<>();
	                            for (String element : timedat) {
	                                arrayList.add(element);
	                            }
	                            
	                                //System.out.println(arrayList+"befoor");
	                           
	                            // Remove the element
	                            arrayList.remove(x);
	                            arrayList.remove(x);
	                            timdat-=2;
	                                //System.out.println(arrayList+"aftrrr");
	                            
	                        
	                            for (int i1 = 0; i1 < arrayList.size(); i1++) {
	                                timedat[i1] = arrayList.get(i1);
	                            }
		        	    	  
		        	    	  Appointments.remove(com177);
			        	    	 saveToFileapp();
			        	    	 saveToFilebut();

		        	      }
		        	      //////////////////////////////////////////////////////////////////*******************************************************************************************************
		        	      /**************************************************************////////////////////////////////////////////////////////////////////////////////////////////////////////////*//**
		        	      /************************************************************************************************************/
		        	      public void openFile()
		        	      {
		        	    	
		        	      try 
		        	      {
		        	      output = new ObjectOutputStream(new FileOutputStream("customer"));
		        	      
		        	      }
		        	      catch ( IOException ioException )
		        	      {
		        	      System.err.println( "Error opening file." );
		        	      } 
		        	      }
		        	      private void saveToFile()
		        	      {
		        	    	  customer cust;
		        	    	 
		        	      openFile();
		        	      try { 
		        	    	  for(int i=0;i<customers.size();i++)
		        	      {
		        	    	  cust = (customer) customers.get(i);
		        	         output.writeObject( cust ); 
		        	      }  
		        	    	}
		        	      catch ( IOException ioException )
		        	      {
		        	      System.err.println( "Error writing to file." );
		        	      return;
		        	      } // end catch
		        	      closeFile1() ;
		        	      }
		        	    
		        	      public void closeFile1()
		        	      {
		        	      try {
		        	      {
		        	      if ( output != null )
		        	      output.close();
		        	      
		        	       if ( Input != null )
		        	    	  Input.close();
		        	    	  
		        	      
			        	      if ( output1 != null )
			        	      output1.close();
			        	       
			        	       if ( Input1 != null )
			        	    	  Input1.close();
			        	    	  
			        	      
				        	      if ( output2 != null )
				        	      output2.close();
				        	       
				        	       if ( Input2 != null )
				        	    	  Input2.close();
				        	    	  
				        	      
					        	      if ( output3 != null )
					        	      output3.close();
					        	       
					        	       if ( Input3 != null )
					        	    	  Input3.close();
					        	       if ( output4 != null )
							        	      output4.close();
							        	       
							        	       if ( Input4 != null )
							        	    	  Input4.close();
		        	      }}
		        	      catch ( IOException ioException )
		        	      {
		        	      System.err.println( "Error closing file." );
		        	      System.exit( 1 );
		        	      } 
		        	      } 
		        	      private void loadFile()
		        	      {
		        	    	  openFile1();
		        	    	  if (Input == null) return; // first start: nothing saved yet
		        	    	  customer aa; 
		        	    	  try
		        	    	  { 
		        	    	   while(true)
		        	    	  { 
		        	    		  aa = (customer) Input.readObject();
		        	    		  customers.add(aa);
		        	    		  
		        	    	  }
		        	    	  } 
		        	    	  catch ( ClassNotFoundException classNotFoundException )
		        	    	  {
		        	    	  System.err.println( "Unable to create object." );
		        	    	  } // end catch
		        	    	  catch ( IOException ioException )
		        	    	  {
		        	    	  //System.err.println( "Error reading from file." );
		        	    	  return;
		        	    	  } // end catch
		        	    	 
		        	    	  closeFile1() ;
		        	    	  } 
		        	      public void openFile1()
		        	      {
		        	    	
		        	      try 
		        	      {
		        	      Input = new ObjectInputStream(new FileInputStream("customer"));
		        	      }
		        	      catch ( IOException ioException )
		        	      {
		        	      System.err.println( "Error opening file." );
		        	      } 
		        	      }
		        	      
		        	      public void openFileser()
		        	      {
		        	    	
		        	      try 
		        	      {
		        	      output = new ObjectOutputStream(new FileOutputStream("service"));
		        	      
		        	      }
		        	      catch ( IOException ioException )
		        	      {
		        	      System.err.println( "Error opening file." );
		        	      } 
		        	      }
		        	      private void saveToFileser()
		        	      {
		        	    	  
		        	    	  service ser;
		        	    	 
		        	      openFileser();
		        	      try { 
		        	    	   for(int i=0;i<services.size();i++)
		        	      {
		        	    	  ser = (service) services.get(i);
		        	         output.writeObject( ser ); 
		        	      }
		        	    	 }
		        	      catch ( IOException ioException )
		        	      {
		        	      System.err.println( "Error writing to file." );
		        	      return;
		        	      } // end catch
		        	      closeFile1() ;
		        	      }
		        	    
		        	      private void loadFileser()
		        	      {
		        	    	  openFile1ser();
		        	    	  if (Input == null) return; // first start: nothing saved yet
		        	    	  service aa; 
		        	    	  try
		        	    	  { 
		        	    	   while(true)
		        	    	  { 
		        	    		  aa = (service) Input.readObject();
		        	    		  services.add(aa);
		        	    		  
		        	    	  }
		        	    	  } 
		        	    	  catch ( ClassNotFoundException classNotFoundException )
		        	    	  {
		        	    	  System.err.println( "Unable to create object." );
		        	    	  } // end catch
		        	    	  catch ( IOException ioException )
		        	    	  {
		        	    	  //System.err.println( "Error reading from file11." );
		        	    	  return;
		        	    	  } // end catch
		        	    	  
		        	    	  closeFile1() ;
		        	    	  } 
		        	      public void openFile1ser()
		        	      {
		        	    	
		        	      try 
		        	      {
		        	      Input = new ObjectInputStream(new FileInputStream("service"));
		        	      }
		        	      catch ( IOException ioException )
		        	      {
		        	      System.err.println( "Error opening file." );
		        	      } 
		        	      }
		        	      ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		        	      public void openFileapp()
		        	      {
		        	    	
		        	      try 
		        	      {
		        	      output = new ObjectOutputStream(new FileOutputStream("Appointment"));
		        	      output1 = new ObjectOutputStream(new FileOutputStream("Appointment1"));
		        	      output2 = new ObjectOutputStream(new FileOutputStream("Appointment2"));
		        	      output3 = new ObjectOutputStream(new FileOutputStream("Appointment3"));
		        	     
		        	      
		        	      }
		        	      catch ( IOException ioException )
		        	      {
		        	      System.err.println( "Error opening file." );
		        	      } 
		        	      }
		        	      private void saveToFileapp()
		        	      {
		        	    	  
		        	    	  customer cust;
		        	    	  service ser;
		        	    	  Date dat;
		        	    	  double pri;
		        	    	  String tim;
		        	    	 
		        	      openFileapp();
		        	      try { 
		        	    	 
		        	    	  
		        	    	  for(int i=0;i<Appointments.size();i++)
		        	      {
		        	    	  cust = (customer) Appointments.get(i).Customer;
		        	         output.writeObject( cust );
		        	         ser = (service) Appointments.get(i).Service;
		        	         output1.writeObject( ser );
		        	         dat = (Date) Appointments.get(i).date;
		        	         output2.writeObject( dat );
		        	         pri = (double) Appointments.get(i).totralprice;
		        	         output3.writeDouble(pri);
		        	         
		        	         
		        	      }
		        	    	 
		        	    	  
		        	      }
		        	      catch ( IOException ioException )
		        	      {
		        	      System.err.println( "Error writing to file." );
		        	      return;
		        	      } // end catch
		        	      closeFile1() ;
		        	      }
		        	    
		        	      private void loadFileapp()
		        	      {
		        	    	  
		        	    	  openFile1app();
		        	    	  if (Input == null || Input1 == null || Input2 == null || Input3 == null) return; // first start: nothing saved yet
		        	    	  Appointment aa; 
		        	    	  customer cust;
		        	    	  service ser;
		        	    	  Date dat;
		        	    	  double pri;
		        	    	  String tim;
		        	    	  int i;
		        	    	  
		        	    	  try
		        	    	  { 
		        	    	while(true) {
		        	    		cust = (customer) Input.readObject();
		        	    		   ser = (service) Input1.readObject();
		        	    		   dat = (Date) Input2.readObject();
		        	    		   totalprice = pri = (double)Input3.readDouble();
		        	    		   aa = new Appointment(cust,ser,dat,pri);
		        	    		  Appointments.add(aa);
                                      }
		        	    	 }
		        	    	
		        	    	   
		        	    	  
		        	    	  
		        	    	   
		        	    	  catch ( ClassNotFoundException classNotFoundException )
		        	    	  {
		        	    	  System.err.println( "Unable to create object." );
		        	    	  } // end catch
		        	    	  catch ( IOException ioException )
		        	    	  {
		        	    	  
		        	    	  return;
		        	    	  } // end catch
		        	    	  
		        	    	  closeFile1() ;
		        	    	  } 
		        	      public void openFile1app()
		        	      {
		        	    	
		        	      try 
		        	      {
		        	      Input = new ObjectInputStream(new FileInputStream("Appointment"));
		        	      Input1 = new ObjectInputStream(new FileInputStream("Appointment1"));
		        	      Input2 = new ObjectInputStream(new FileInputStream("Appointment2"));
		        	      Input3 = new ObjectInputStream(new FileInputStream("Appointment3"));
		        	     
		        	     
		        	      }
		        	      catch ( IOException ioException )
		        	      {
		        	      System.err.println( "Error opening file." );
		        	      } 
		        	      }
		        	      /////////////////////////////////////////////
		        	      public void openFilebut()
		        	      {
		        	    	
		        	      try 
		        	      {
		        	      
		        	     output4 = new ObjectOutputStream(new FileOutputStream("Appointment4"));
		        	      
		        	      }
		        	      catch ( IOException ioException )
		        	      {
		        	      System.err.println( "Error opening file." );
		        	      } 
		        	      }
		        	      private void saveToFilebut()
		        	      {
		        	    	  
		        	    	  
		        	    	 
		        	      openFilebut();
		        	      try { 
		        	    	 
		        	    	  for(int i=0;i<=timdat;i++) {
		        	    		  tim = (String) timedat[i];
		        	    		  //System.out.println(timedat[i]);
		        	    		  output4.writeObject(tim);
		        	    		 
		        	    	  }
		        	    	  
		        	      }
		        	      catch ( IOException ioException )
		        	      {
		        	      System.err.println( "Error writing to file." );
		        	      return;
		        	      } // end catch
		        	      closeFile1() ;
		        	      }
		        	    
		        	      private void loadFilebut()
		        	      {
		        	    	  
		        	    	  openFile1but();
		        	    	  if (Input4 == null) return; // first start: nothing saved yet
		        	    	  
		        	    	  int i;
		        	    	  
		        	    	  try
		        	    	  {
		        	    	for(i =0;i<40;i++) {
		        	    		
                                    	  tim = (String) Input4.readObject();

                                          timedat[i]=tim;
                                    	   
		        	    	} }
		        	    	
		        	    	   
		        	    	  
		        	    	  
		        	    	   
		        	    	  catch ( ClassNotFoundException classNotFoundException )
		        	    	  {
		        	    	  System.err.println( "Unable to create object." );
		        	    	  } // end catch
		        	    	  catch ( IOException ioException )
		        	    	  {
		        	    	  
		        	    	  return;
		        	    	  } // end catch
		        	    	  
		        	    	  closeFile1() ;
		        	    	  } 
		        	      public void openFile1but()
		        	      {
		        	    	
		        	      try 
		        	      {
		        	     
		        	      Input4 = new ObjectInputStream(new FileInputStream("Appointment4"));
		        	     
		        	      }
		        	      catch ( IOException ioException )
		        	      {
		        	      System.err.println( "Error opening file." );
		        	      } 
		        	      }
		        	     
						public static void main(String[] args) {
							
		        	        	  beautySalonGUI frame = new beautySalonGUI();
		        	              frame.setVisible(true);
		        	         
		        	      }}

