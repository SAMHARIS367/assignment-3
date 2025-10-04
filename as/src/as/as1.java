package as;

public class as1 {
	    // Attributes
	    int courseId;
	    String courseName;
	    String duration;

	    // Constructor
	    public as1(int courseId, String courseName, String duration) {
	        this.courseId = courseId;
	        this.courseName = courseName;
	        this.duration = duration;
	    }

	    // Method to display course details
	    public void displayCourseDetails() {
	        System.out.println("Course ID: " + courseId);
	        System.out.println("Course Name: " + courseName);
	        System.out.println("Duration: " + duration);
	        System.out.println("---------------------------");
	    }

	    // Main method
	    public static void main(String[] args) {
	        // Creating Course objects
	        as1 c1 = new as1(101, "Java Programming", "3 Months");
	        as1 c2 = new as1(102, "Data Structures", "4 Months");

	        // Displaying course details
	        c1.displayCourseDetails();
	        c2.displayCourseDetails();
	    }
	}


}
