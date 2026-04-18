package Lab;

class Student{
	String name;
	String surname;
	String sNumber;
	String gender;
	String address;
	String contect_number;
	int no_courses;
	String[] nameCourses;
	int[] courseCr;
	double[] grades;
	
	Student next; // Pointer to the next student in the list
	
	// Constructor to initialize the Student object
public Student(String name, String surname, String sNumber, String gender, String address, String contect_number, int no_courses, String[] nameCourses, int[] courseCr, double[] grades)
{
	this.name = name;
	this.surname= surname;
	this.sNumber = sNumber;
	this.gender = gender;
	this.address = address;
	this.contect_number = contect_number;
	this.no_courses = no_courses;
	this.nameCourses = nameCourses;
	this.courseCr = courseCr;
	this.grades = grades;
	this.next = null;  // Initially, there is no next student
	
}

//Method to calculate the GPA of the student
public double gpa() {
	double totalPoints = 0;
	int totalCr = 0;
	
	for(int i = 0; i < no_courses; i++) {
		totalPoints +=grades[i]* courseCr[i];
		totalCr +=courseCr[i];
		}
	return totalCr == 0 ? 0 : totalPoints/totalCr;
	}
}

class StudentList{
	public Student head; // Head of the linked list
	
	// Method to add a student to the list
	public void addStudent(Student student) {
		if(head == null) {
			head = student; // If the list is empty, set the new student as the head
		}else {
			Student current = head;
			while(current.next != null) {
				current = current.next;  // Traverse to the end of the list
			}
			current.next = student; // Add the new student at the end of the list
		}
	}
	
	// Method to remove a student from the list by student number
	public void removeStudent(String sNumber) {
		
		if(head == null) {
			return; // If the list is empty, do nothing
		}
		if(head.sNumber.equals(sNumber)) {
			head = head.next; // If the student to be removed is the head, update the head
			return;
		}
		
		Student current = head;
		while(current.next != null && !current.next.sNumber.equals(sNumber)) {
			current = current.next; // Traverse to find the student
		}
		if(current.next != null) {
			current.next = current.next.next; // Remove the student by updating the pointers
		}
	}
	
	// Method to display the details of a student by student number
	public void display (String sNumber) {
		Student current = head;
		
		while(current != null) {
			if(current.sNumber.equals(sNumber)) {
				System.out.println("Name: "+ current.name);
				System.out.println("Surname: "+ current.surname);
				System.out.println("Student Number: "+ current.sNumber);
				System.out.println("Gender: "+ current.gender);
				System.out.println("Address: "+ current.address);
				System.out.println("Contact Number: "+ current.contect_number);
				System.out.println("Number of Courses: "+ current.no_courses);
				
				for(int i=0; i<current.no_courses; i++) {
					
						System.out.println("Course: "+ current.nameCourses[i]+ ", Credits: "+ current.courseCr[i] + ", Grades: "+ current.grades[i]);					
					}
				System.out.println("GPA: "+ current.gpa());
				return ;
				}
			current = current.next;
			}
		System.out.println("Student is not found.");
		}
	
	// Method to display the details of all students in the list
public void displayall() {
	Student current = head;
	while(current != null) {
		System.out.println("Name: "+ current.name + ", Surname: "+ current.surname+", Student Number" + current.sNumber);
		current = current.next;
		}
	}
}

public class Assignment_2 {

	public static void main(String[] args) {
		StudentList s = new StudentList();
		
		// Adding students to the list
		s.addStudent(new Student("mahi", "Dhoni", "54367", "Male", "43 queen st", "543-764-6457", 3, 
				     new String[] {"History", "Science", "Art"}, 
				     new int[] {2 , 4 , 2},
				     new double[] {4.0, 3.3, 2.9}));

		s.addStudent(new Student("komal", "patel", "34823", "Female", "7 railroad st", "623-872-9034", 3, 
			     new String[] {"arts", "menegment", "Economics"}, 
			     new int[] {2 , 3 , 4},
			     new double[] {2.4, 4.0, 3.5}));

		// Displaying all students
		s.displayall();
		
		// Displaying details of a specific student
		s.display("34823");
		
		 // Removing a student from the list
		s.removeStudent("34823");
		
		// Displaying all students after removal
		s.displayall();
		
	}

}
