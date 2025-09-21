package beauty.salon;

import java.io.Serializable;

public class service implements Serializable {
private String name;
private String duration;
private double price;

public service(String Name, String Duration, double Price) {
	name=Name;
	duration=Duration;
	price=Price;
}


public String getname() {
	return name;
}
public String getduration() {
	return duration;
}
public double getprice() {
	return price;
}
public void setname(String Name) {
	name=Name;
	
}
public void setduration(String Duration) {
	duration=Duration;
	
}
public void setprice(double Price) {
	price= Price;
	}


@Override
public String toString() {
	return "\n|"+name+"("+duration
			+")  $"+price;}
}



