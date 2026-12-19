package oops.oops_questions;

public class Q03_DisplayStudentData {
	public static void main(String[] args) {
		// Assign and print the roll number, phone number and address of two students
		// having names "Sam" and "John" respectively by creating two objects of class 'Student'.

		Student stud1 = new Student();
		stud1.setName("Sam");
		stud1.setRoll_no(56);
		stud1.setNumber(9723638124L);
		stud1.setAddress("Thane [E]");

		stud1.displayDetails();

		Student stud2 = new Student();
		stud2.setName("John");
		stud2.setRoll_no(2);
		stud2.setNumber(9765422192L);
		stud2.setAddress("Borivali [W]");

		stud2.displayDetails();

	}
}
