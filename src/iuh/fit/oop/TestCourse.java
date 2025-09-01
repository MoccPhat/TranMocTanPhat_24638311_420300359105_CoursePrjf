/**
 * 
 * This class provides a menu-driven program to manage a list of courses.
 * It allows adding, removing, searching, sorting, and analyzing courses 
 * using the CourseList class.
 * 
 * @description TestCourse.java 
 * @author     	Tran Moc Tan Phat
 * @version     1.0
 * @created     29 thg 8, 2025 17:34:10
**/ 

package iuh.fit.oop;

import java.util.Scanner;

/**
* Test class for demonstrating Course and CourseList functionalities.
*/
public class TestCourse {
	
    /**
     * Initialize default data for the course list.
     * 
     * @param courseList the CourseList object to store sample courses
     */
	public static void initData(CourseList courseList) {
		courseList.addCourse(new Course( 3, "IT","C001" , "OOP"));
        courseList.addCourse(new Course( 4, "IT", "C002", "Database"));
        courseList.addCourse(new Course( 2, "BA", "C003", "Marketing"));
        courseList.addCourse(new Course( 3, "BA", "C004", "Finance"));
        courseList.addCourse(new Course( 5, "IT", "C005", "AI"));
	}
	
	 /**
     * Main method to run the menu-driven program for course management.
     * Provides options to add, display, delete, search, sort, 
     * and analyze courses.
     * 
     * @param args the command line arguments
     */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		CourseList list = new CourseList(10);
        initData(list);
        
        int choice;
        do {
        	System.out.println("========== MENU ==========");
        	System.out.println("1. Them khoa hoc");
        	System.out.println("2. Lay danh sach");
        	System.out.println("3. Xoa danh sach");
        	System.out.println("4. Kiem ma khoa hoc");
        	System.out.println("5. Kiem ten khoa hoc");
        	System.out.println("6. Kiem khoa phu trach");
        	System.out.println("7. Sap xep khoa hoc");
        	System.out.println("8. Tim so tin chi lon nhat");
        	System.out.println("9. Tim khoa phu trach khoa hoc nhieu nhat");
        	System.out.println("0. Thoat");
        	System.out.println("Nhap vao lua chon cua ban: ");
        	choice = sc.nextInt();
        	sc.nextLine();
        	
        	switch (choice) {
        	case 1: 
        		try {
        			System.out.print("Id: ");
            		String id = sc.nextLine();
            		System.out.print("Department: ");
            		String Department = sc.nextLine();
            		System.out.print("Credit: ");
            		int credit = sc.nextInt();
            		sc.nextLine();
            		System.out.print("Title: ");
            		String title = sc.nextLine();
            		
            		Course course = new Course(credit, Department, id, title);
            		if(list.addCourse(course)) {
            			System.out.println("Them thanh cong!");
            		} else {
            			System.out.println("khoa hoc da ton tai");
            		}
        		} catch (IllegalArgumentException e) {
					System.out.println("\nLoi: "+e.getMessage());
				}
        		break;
        	
        	case 2:
        		System.out.println("Danh sach khoa hoc");
        		list.getCourse().forEach(System.out::println);
        		break;
        	case 3: 
        		System.out.println("Nhap vao id khoa hoc can xoa");
        		String id = sc.nextLine();
        		
        		if(list.removeCourse(id)) {
        			System.out.println("Xoa thanh cong");
        		} else {
        			System.out.println("Khong tim thay de xoa");
        		}
        		break;
        	case 4: 
        		System.out.print("ID: ");
                String searchId = sc.nextLine();
                Course found = list.searchCourseById(searchId);
                System.out.println(found != null ? found : "Không tìm thấy!");
                break;
                
        	case 5:
                System.out.print("Department: ");
                String deptSearch = sc.nextLine();
                Course[] deptCourses = list.searchCourseByDepartment(deptSearch);
                if (deptCourses.length == 0) {
                    System.out.println("Không tìm thấy!");
                } else {
                    for (Course c : deptCourses) {
                        System.out.println(c);
                    }
                }
                break;
        	case 6: 
        		System.out.print("Title: ");
                String titleSearch = sc.nextLine();
                Course[] titleCourses = list.searchCourseByDepartment(titleSearch);
                if (titleCourses.length == 0) {
                    System.out.println("Không tìm thấy!");
                } else {
                    for (Course c : titleCourses) {
                        System.out.println(c);
                    }
                }
        		break;
        	case 7:
                System.out.println("Sap xep khoa hoc theo id");
                for (Course c : list.sortCourse()) {
                    System.out.println(c);
                }
                break;
            
        	 case 8:
        	        System.out.println("Tin chi nhieu nhat:");
        	        for (Course c : list.findMaxCreditCourses()) {
        	            System.out.println(c);
        	        }
        	        break;    
            
        	 case 9:
        	        System.out.println("Khoa nhieu mon hoc nhat: " + list.findDepartmentWithMostCourse());
        	        break;
    
        	        
        	case 0:
        		System.out.println("ket thuc chuong trinh");
        		break;
        	  default:
        		  
                  System.out.println("lua chon khong hop le!");
        	}
        } while (choice != 0);
        sc.close();
	}
}

