package beauty.salon;

import java.io.Serializable;
import java.util.Date;

public class Appointment implements Serializable{
customer Customer;
service Service;
Date date;
double totralprice;

Appointment(customer customer, service service,Date Date,double Totralprice){
	Customer=customer;	
	Service=service;
	date=Date;
	totralprice=Totralprice;
}
public customer getCustomer() {
	return Customer;
}
public service getService() {
	return Service;
}
public Date getdate() {
	return date;
}
public double gettotralprice() {
	return totralprice;
}
public void setCustomer(customer customer) {
	Customer=customer;
	
}
public void setService(service service) {
	Service=service;
}
public void setdate(Date Date) {
	date= Date;
	
}
public void settotalprice(double Totralprice) {
	totralprice= Totralprice;
	
}
@Override
public String toString() {

	return "\n"+Customer+"\n"+Service+"\ndate:"+date+"\ntotralprice:"+totralprice+"\n\n";
}


}
