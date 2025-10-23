package studentdata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {

	static List<Student> studentList;

	public static void main(String[] args) {
		studentList = new ArrayList<Student>();

		System.out.println("****************** Student Management System ******************");

		while (true) {
			System.out.println("****************** Welcome ******************");

			Scanner scanner = new Scanner(System.in);

			System.out.println("select Options:");
			System.out.println("1. Register new Student");
			System.out.println("2. Display all Student details");
			System.out.println("3. Find Student details by Id");
			System.out.println("4. Sort Student details based on Student Name");
			System.out.println("5. Exit");

			int option = scanner.nextInt();

			switch (option) {

			case 1:
				registerStudent(scanner);
				break;

			case 2:
				displayAllStudents();
				break;

			case 3:
				findStudentById(scanner);
				break;

			case 4:
				sortByStudentName();
				break;

			case 5:
				exit();
				break;

			default:
				System.out.println("Please enter options between 1-5...!!!");
			}
		}
	}

	public static void exit() {
		System.out.println("Good Bye...!!!");
		System.exit(0);
	}

	private static void displayAllStudents() {
		if(studentList.size() > 0) {
		System.out.println("********** Displaye All Student Details **********");
		for (Student student : studentList) {
			student.printStudentInfo();
		}
		}
		else {
			System.err.println("Student List is empty! No Data Found!!!");
		}
	}

	private static void registerStudent(Scanner scanner) {
		System.out.println("Enter Student Name: ");
		String firstname = scanner.next();
		String lastname = scanner.next();
		String studentName = firstname+" "+lastname;

		System.out.println("Enter Student Age: ");
		int studentAge = scanner.nextInt();

		System.out.println("Enter Student ID: ");
		String studentId = scanner.next();

		Student student = new Student(studentName, studentAge, studentId);

		while (true) {
			System.out.println("Enter Course Name. Enter Done when details are added");
			String course = scanner.next();
			if (course.equalsIgnoreCase("done")) {
				break;
			} else {
				student.enrollCourse(course);
			}
		}

		studentList.add(student);
		student.printStudentInfo();
	}

	public static void findStudentById(Scanner scanner) {

		System.out.println("Enter Student ID: ");
		String StudentId = scanner.next();

		Student studentResult = null;
		try {
			studentResult = studentList.stream().filter(student -> student.getStudentId().equalsIgnoreCase(StudentId))
					.findFirst().orElseThrow(() -> new RuntimeException("Data not found...!!!"));
		} catch (Exception e) {
			System.err.println("Student with ID " + StudentId + " not found");
		}

		studentResult.printStudentInfo();

	}

	public static void sortByStudentName() {
		Comparator<Student> studentComparator = (student1, student2) -> student1.getName()
				.compareTo(student2.getName());

		Collections.sort(studentList, studentComparator);
		System.out.println(studentList);
	}

}
