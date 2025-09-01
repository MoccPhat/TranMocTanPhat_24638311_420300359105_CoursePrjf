/**
 * 
 * Class Course represents a course with id, title, credit and department
 * 
 * @description Course.java 
 * @author     	Tran Moc Tan Phat
 * @version     1.0
 * @created     26 thg 8, 2025 17:51:14
**/ 

package iuh.fit.oop;

public class Course {
	private int credit;
	private String department;
	private String id;
	private String title;
	
	 /**
     * Default constructor
     */
	public Course() {
	}
	
	 /**
     * Full constructor
     * @param credit     number of credits
     * @param department department name
     * @param id         course id
     * @param title      course title
     */
	public Course(int credit, String department, String id, String title) {
		setCredit(credit);
		this.department = department;
		setId(id);
		setTitle(title);
	}
	

    /** @return number of credits */
	public int getCredit() {
		return credit;
	}

	  /** @param credit number of credits */
	public void setCredit(int credit) {
		if (credit < 0) {
			throw new IllegalArgumentException("Credit mút be greater than 0");
		}
		this.credit = credit;
	}

    /** @return department name */
	public String getDepartment() {
		return department;
	}
	/** @param department department name */
	public void setDepartment(String department) {
		this.department = department;
	}

    /** @return course id */
	public String getId() {
		return id;
	}
	
	/** @param id course id */
	public void setId(String id) {
		if(id == null || id.length() < 3) {
			throw new IllegalArgumentException("ID must have at least 3 characters");
		}
		if (!id.matches("[a-zA-Z0-9]+")){
			throw new IllegalArgumentException("ID must contain only letters or digits");
		}
		this.id = id;
	}
	

    /** @return course title */
	public String getTitle() {
		return title;
	}

	/** @param title course title */
	public void setTitle(String title) {
		if(title == null ||title.isEmpty()) {
			throw new IllegalArgumentException("Title must not be emty");
		}
		this.title = title;
	}
	

    /**
     * Convert course object to string
     * @return string representation of course
     */
    @Override
    public String toString() {
        return String.format("Course[id= %s, title= %s, credit= %d, dept= %s]",
                id, title, credit, department);
    }
}

