package studentdata;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;
	private int age;
	private String studentId;
	private List<String> courses;

	public Student(String name, int age, String studentId) {
		super();
		if (validateStudentName(name) && validateAge(age) && validateStudentId(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>();
		}
	}

	public void enrollCourse(String course) {
		if (course.equals("Java") || course.equals("Python") || course.equals("DSA")) {
			if (!courses.contains(course)) {
				courses.add(course);
//				System.out.println("Student is enrolled to course " + course + " successfully!");
			} else {
				System.err.println("Student is already enrolled in course " + course);
			}
		}
		else {
			System.err.println("Course "+course+" is Unavailable. "+"Available courses for enrollment: Java/Python/DSA");
		}
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}

	public List<String> getCourses() {
		return courses;
	}

	public void printStudentInfo() {
		System.out.println("-------------- Student Details --------------");
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Student Id: " + studentId);
		System.out.println("Enrolled courses: " + courses);
		System.out.println("---------------------------------------------");
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	public boolean validateStudentName(String name) {

		String studentNameRegex = "^[a-zA-Z\\s]+$";
		Pattern studentNamePattern = Pattern.compile(studentNameRegex);
		Matcher nameMatcher = studentNamePattern.matcher(name);
		if (nameMatcher.matches())
			return true;
		else {
			System.err.println("Please enter valid name!");
			return false;
		}

	}

	public boolean validateAge(int age) {

		if (age >= 19 && age <= 35)
			return true;
		else {
			System.err.println("Student age should be between 19 and 35!");
			return false;
		}
	}

	public boolean validateStudentId(String studentId) {
		String studentIdRegex = "^S-\\d{5}+$";
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdmatcher = studentIdPattern.matcher(studentId);
		if (studentIdmatcher.matches()) {
			return true;
		} else {
			System.err.println("Student Id should be in the following format: S-<followed by 5 digits>");
			return false;
		}
	}

}
