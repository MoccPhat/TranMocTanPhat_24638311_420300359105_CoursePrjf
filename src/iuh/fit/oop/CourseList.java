package iuh.fit.oop;

import java.util.ArrayList;
import java.util.Comparator;

/**
 * Class CourseList manages a list of Course objects
 */
public class CourseList {
    private int count = 0;
    private ArrayList<Course> courses;
    
    /**
     * Constructor to initialize CourseList with a capacity
     * @param n initial capacity of the list
     */
    public CourseList(int n) {
		courses = new ArrayList<>(n);
    }

    /**
     * Get the list of courses
     * @return ArrayList of Course
     */
    public ArrayList<Course> getCourse() {
		return courses;
	}
    
    /**
     * Add a new course if it does not already exist
     * @param c the Course to add
     * @return true if added successfully, false if it already exists
     */

	public boolean addCourse(Course c) {
		if(exists(c)) return false;
		courses.add(c);
		count++;
		return true;
    }
	
	 /**
     * Check if a course already exists
     * @param c the Course to check
     * @return true if exists, false otherwise
     */
    private boolean exists (Course c) {
		return courses.stream().anyMatch(course -> course.getId().equals(c.getId()));
    	
    }
    
    /**
     * Remove a course by ID
     * @param id the course ID
     * @return true if removed successfully, false if not found
     */
    public boolean removeCourse(String id) {
       return courses.removeIf(courses -> courses.getId().equals(id));
    }
    

    /**
     * Search for courses by title
     * @param title the course title
     * @return array of courses with matching title
     */
    public Course[] searchCourse(String title) {
        return courses.stream()
                .filter(c -> c.getTitle().equalsIgnoreCase(title))
                .toArray(Course[]::new);
    }
    
    /**
     * Search for courses by department
     * @param dept the department name
     * @return array of courses belonging to the department
     */
    public Course[] searchCourseByDepartment(String dept) {
        return courses.stream()
                .filter(c -> c.getDepartment().equalsIgnoreCase(dept))
                .toArray(Course[]::new);
    }

    /**
     * Search for a course by ID
     * @param id the course ID
     * @return Course if found, otherwise null
     */
    public Course searchCourseById(String id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    /**
     * Find courses with the maximum credit
     * @return array of courses with maximum credit
     */
    public Course[] findMaxCreditCourses() {
        int maxCredit = courses.stream()
                .mapToInt(Course::getCredit)
                .max()
                .orElse(0);
        return courses.stream()
                .filter(c -> c.getCredit() == maxCredit)
                .toArray(Course[]::new);
    }
    
    /**
     * Find the department with the most courses
     * @return name of the department with the most courses
     */
    public String findDepartmentWithMostCourse() {
        return courses.stream()
                .map(Course::getDepartment)
                .distinct()
                .max((d1, d2) -> Long.compare(
                        courses.stream().filter(c -> c.getDepartment().equals(d1)).count(),
                        courses.stream().filter(c -> c.getDepartment().equals(d2)).count()
                ))
                .orElse(null);
    }

    /**
     * Sort courses by ID in ascending order
     * @return array of sorted courses
     */
    public Course[] sortCourse() {
        return courses.stream()
                .sorted(Comparator.comparing(Course::getId))
                .toArray(Course[]::new);
    }
}

