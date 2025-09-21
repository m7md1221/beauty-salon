package beauty.salon;

import java.io.Serializable;

public class customer implements Serializable{
	
	private String name; 
	private String phoneNumber; 
	private String membership_type;
	
	public customer() {};
	public customer(String Name, String PhoneNumber, String Membership_type) {
		name=Name;
		phoneNumber=PhoneNumber;
		membership_type=Membership_type;
	}
	
	
	public String getname() {
		return name;
	}
	public String getphoneNumber() {
		return phoneNumber;
	}
	public String getmembership_type() {
		return membership_type;
	}
	public void setname(String Name) {
		name=Name;
		
	}
	public void setmembership_type(String Membership_type) {
		membership_type=Membership_type;
	}
	public void setphoneNumber(String PhoneNumber) {
		phoneNumber= PhoneNumber;
		
	}
	@Override
	public String toString() {
		
		return "\nname:"+name+"\nphoneNumber:"+phoneNumber
				+"\nmembership type:"+membership_type+"\n";}
	}
	
