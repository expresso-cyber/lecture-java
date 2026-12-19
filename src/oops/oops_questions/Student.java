package oops.oops_questions;

public class Student{
	private String name;
	private int roll_no;
	private long number;
	private String address;

	void setName(String name){
		this.name = name;
	}

	String getName(){
		return name;
	}

	void setRoll_no(int roll_no){
		this.roll_no = roll_no;
	}

	int getRoll_no(){
		return roll_no;
	}

	void setNumber(long number){
		this.number = number;
	}

	long getNumber(){
		return number;
	}

	void setAddress(String address){
		this.address = address;
	}

	String getAddress(){
		return address;
	}

	void displayDetails(){
		System.out.println(name + " Details: \nName: " + name + "\nRoll No: " + roll_no + "\nPhone Number: " + number + "\nAddress: " + address + "\n");
	}
}
