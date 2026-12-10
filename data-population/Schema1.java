package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class Schema1 {

	static List<Integer> departmentInstructors = new ArrayList<>(60);//stores instructors' ids so we can access them in student populate function
	static List<Integer> departmentCourses = new ArrayList<>(60);//stores how many courses are in each department in order.
	static int totalCourses = 0;
	// //////////////////////////////////////////// Table Insertion Methods
	// ///////////////////////////////////////////////////////////////
	public static long insertDepartment(int building, String deptName, int budget, Connection conn) {
		String SQL = "INSERT INTO department(dep_name,building,budget) " + "VALUES(?,?,?);";

		long id = 0;
		try {
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);

			pstmt.setInt(2, building);
			pstmt.setString(1, deptName);
			pstmt.setInt(3, budget);

			int affectedRows = pstmt.executeUpdate();
			System.out.println("Number of affected rows is " + affectedRows);
			// check the affected rows
			if (affectedRows > 0) {
				// get the ID back
				try (ResultSet rs = pstmt.getGeneratedKeys()) {
					// System.out.println(rs.next());
					if (rs.next()) {
						id = rs.getLong(2);
						pstmt.close();
						conn.commit();
					}
				} catch (SQLException ex) {
					ex.printStackTrace();
					System.out.println(ex.getMessage());
				}
			}
		} catch (SQLException ex) {
			System.out.println(ex.getMessage());
			ex.printStackTrace();
		}
		return id;
	}

	public static long insertInstructor(int ID, String name, int salary, String deptName, Connection conn) {
		String SQL = "INSERT INTO instructor(ID,name,salary,dep_name)" + "VALUES(?,?,?,?);";

		long id = 0;
		try {
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);

			pstmt.setString(2, name);
			pstmt.setInt(1, ID);
			pstmt.setInt(3, salary);
			pstmt.setString(4, deptName);

			int affectedRows = pstmt.executeUpdate();
			System.out.println("Number of affected rows is " + affectedRows);
			// check the affected rows
			if (affectedRows > 0) {
				// get the ID back
				try (ResultSet rs = pstmt.getGeneratedKeys()) {
					// System.out.println(rs.next());
					if (rs.next()) {
						id = rs.getLong(1);
						pstmt.close();
						conn.commit();
					}
				} catch (SQLException ex) {
					ex.printStackTrace();
					System.out.println(ex.getMessage());
				}
			}
		} catch (SQLException ex) {
			System.out.println(ex.getMessage());
			ex.printStackTrace();
		}
		return id;
	}

	public static long insertClassroom(int building, int roomNo, int capacity, Connection conn) {
		String SQL = "INSERT INTO classroom(building,room_number,capacity)" + "VALUES(?,?,?);";

		long id = 0;
		try {
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);

			pstmt.setInt(2, roomNo);
			pstmt.setInt(1, building);
			pstmt.setInt(3, capacity);

			int affectedRows = pstmt.executeUpdate();
			System.out.println("Number of affected rows is " + affectedRows);
			// check the affected rows
			if (affectedRows > 0) {
				// get the ID back
				try (ResultSet rs = pstmt.getGeneratedKeys()) {
					// System.out.println(rs.next());
					if (rs.next()) {
						id = rs.getLong(1);
						pstmt.close();
						conn.commit();
					}
				} catch (SQLException ex) {
					ex.printStackTrace();
					System.out.println(ex.getMessage());
				}
			}
		} catch (SQLException ex) {
			System.out.println(ex.getMessage());
			ex.printStackTrace();
		}
		return id;
	}

	public static long insertTimeSlot(int ID, String day, Time start, Time end, Connection conn) {
		String SQL = "INSERT INTO time_slot(id,day,start,end_time)" + "VALUES(?,?,?,?);";

		long id = 0;
		try {
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);

			pstmt.setString(2, day);
			pstmt.setInt(1, ID);
			pstmt.setTime(3, start);
			pstmt.setTime(4, end);

			int affectedRows = pstmt.executeUpdate();
			System.out.println("Number of affected rows is " + affectedRows);
			// check the affected rows
			if (affectedRows > 0) {
				// get the ID back
				try (ResultSet rs = pstmt.getGeneratedKeys()) {
					// System.out.println(rs.next());
					if (rs.next()) {
						id = rs.getLong(1);
						pstmt.close();
						conn.commit();
					}
				} catch (SQLException ex) {
					ex.printStackTrace();
					System.out.println(ex.getMessage());
				}
			}
		} catch (SQLException ex) {
			System.out.println(ex.getMessage());
			ex.printStackTrace();
		}
		return id;
	}

	public static long insertStudent(int ID, String name, int credit, String deptName, int instID, Connection conn) {
		String SQL = "INSERT INTO student(id,name,tot_credit,department,advisor_id)" + "VALUES(?,?,?,?,?);";

		long id = 0;
		try {
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);

			pstmt.setString(2, name);
			pstmt.setInt(1, ID);
			pstmt.setInt(3, credit);
			pstmt.setString(4, deptName);
			pstmt.setInt(5, instID);

			int affectedRows = pstmt.executeUpdate();
			System.out.println("Number of affected rows is " + affectedRows);
			// check the affected rows
			if (affectedRows > 0) {
				// get the ID back
				try (ResultSet rs = pstmt.getGeneratedKeys()) {
					// System.out.println(rs.next());
					if (rs.next()) {
						id = rs.getLong(1);
						pstmt.close();
						conn.commit();
					}
				} catch (SQLException ex) {
					ex.printStackTrace();
					System.out.println(ex.getMessage());
				}
			}
		} catch (SQLException ex) {
			System.out.println(ex.getMessage());
			ex.printStackTrace();
		}
		return id;
	}

	// CREATE TABLE course(course_id INT PRIMARY KEY, title VARCHAR(20), credits
	// INT, department VARCHAR(20) REFERENCES department);
	public static long insertCourse(int ID, String title, int credit, String deptName, Connection conn) {
		String SQL = "INSERT INTO course(course_id,title,credits,department)" + "VALUES(?,?,?,?);";

		long id = 0;
		try {
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);

			pstmt.setString(2, title);
			pstmt.setInt(1, ID);
			pstmt.setInt(3, credit);
			pstmt.setString(4, deptName);

			int affectedRows = pstmt.executeUpdate();
			System.out.println("Number of affected rows is " + affectedRows);
			// check the affected rows
			if (affectedRows > 0) {
				// get the ID back
				try (ResultSet rs = pstmt.getGeneratedKeys()) {
					// System.out.println(rs.next());
					if (rs.next()) {
						id = rs.getLong(1);
						pstmt.close();
						conn.commit();
					}
				} catch (SQLException ex) {
					ex.printStackTrace();
					System.out.println(ex.getMessage());
				}
			}
		} catch (SQLException ex) {
			System.out.println(ex.getMessage());
			ex.printStackTrace();
		}
		return id;
	}

	// CREATE TABLE pre_requiste(course_id INT, prereq_id INT,PRIMARY
	// KEY(course_id, prereq_id));
	public static long insertPrerequiste(int ID, int preID, Connection conn) {
		String SQL = "INSERT INTO pre_requiste(course_id,prereq_id)" + "VALUES(?,?);";

		long id = 0;
		try {
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);

			pstmt.setInt(2, preID);
			pstmt.setInt(1, ID);

			int affectedRows = pstmt.executeUpdate();
			System.out.println("Number of affected rows is " + affectedRows);
			// check the affected rows
			if (affectedRows > 0) {
				// get the ID back
				try (ResultSet rs = pstmt.getGeneratedKeys()) {
					// System.out.println(rs.next());
					if (rs.next()) {
						id = rs.getLong(1);
						pstmt.close();
						conn.commit();
					}
				} catch (SQLException ex) {
					ex.printStackTrace();
					System.out.println(ex.getMessage());
				}
			}
		} catch (SQLException ex) {
			System.out.println(ex.getMessage());
			ex.printStackTrace();
		}
		return id;
	}

	// CREATE TABLE section(section_id INT PRIMARY KEY, semester INT, year INT,
	// instructor_id INT REFERENCES instructor, course_id INT REFERENCES
	// course,classroom_building INT REFERENCES classroom(building),
	// classroom_room_no INT REFERENCES classroom(room_number));

	public static long insertSection(int ID, int semester, int year, int instID, int courseID, int classroomBuilding,
			int classroomRoomNo, Connection conn) {
		String SQL = "INSERT INTO section(section_id,semester,year,instructor_id,course_id,classroom_building,classroom_room_no)"
				+ "VALUES(?,?,?,?,?,?,?);";

		long id = 0;
		try {
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);

			pstmt.setInt(2, semester);
			pstmt.setInt(1, ID);
			pstmt.setInt(3, year);
			pstmt.setInt(4, instID);
			pstmt.setInt(5, courseID);
			pstmt.setInt(6, classroomBuilding);
			pstmt.setInt(7, classroomRoomNo);

			int affectedRows = pstmt.executeUpdate();
			System.out.println("Number of affected rows is " + affectedRows);
			// check the affected rows
			if (affectedRows > 0) {
				// get the ID back
				try (ResultSet rs = pstmt.getGeneratedKeys()) {
					// System.out.println(rs.next());
					if (rs.next()) {
						id = rs.getLong(1);
						pstmt.close();
						conn.commit();
					}
				} catch (SQLException ex) {
					ex.printStackTrace();
					System.out.println(ex.getMessage());
				}
			}
		} catch (SQLException ex) {
			System.out.println(ex.getMessage());
			ex.printStackTrace();
		}
		return id;
	}

	// CREATE TABLE takes(student_id INT REFERENCES student, section_id INT
	// REFERENCES section, grade real, PRIMARY KEY(student_id, section_id));
	public static long insertTakes(int ID, int secID, double grade, Connection conn) {
		String SQL = "INSERT INTO takes(student_id,section_id,grade)" + "VALUES(?,?,?);";

		long id = 0;
		try {
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);

			pstmt.setInt(2, secID);
			pstmt.setInt(1, ID);
			pstmt.setDouble(3, grade);

			int affectedRows = pstmt.executeUpdate();
			System.out.println("Number of affected rows is " + affectedRows);
			// check the affected rows
			if (affectedRows > 0) {
				// get the ID back
				try (ResultSet rs = pstmt.getGeneratedKeys()) {
					// System.out.println(rs.next());
					if (rs.next()) {
						id = rs.getLong(1);
						pstmt.close();
						conn.commit();
					}
				} catch (SQLException ex) {
					ex.printStackTrace();
					System.out.println(ex.getMessage());
				}
			}
		} catch (SQLException ex) {
			System.out.println(ex.getMessage());
			ex.printStackTrace();
		}
		return id;
	}

	// CREATE TABLE section_time(time_slot INT REFERENCES time_slot, section_id
	// INT REFERENCES section, PRIMARY KEY(time_slot, section_id));
	public static long insertSectionTime(int timeSlot, int secID, Connection conn) {
		String SQL = "INSERT INTO section_time(time_slot,section_id)" + "VALUES(?,?);";

		long id = 0;
		try {
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);

			pstmt.setInt(2, secID);
			pstmt.setInt(1, timeSlot);

			int affectedRows = pstmt.executeUpdate();
			System.out.println("Number of affected rows is " + affectedRows);
			// check the affected rows
			if (affectedRows > 0) {
				// get the ID back
				try (ResultSet rs = pstmt.getGeneratedKeys()) {
					// System.out.println(rs.next());
					if (rs.next()) {
						id = rs.getLong(1);
						pstmt.close();
						conn.commit();
					}
				} catch (SQLException ex) {
					ex.printStackTrace();
					System.out.println(ex.getMessage());
				}
			}
		} catch (SQLException ex) {
			System.out.println(ex.getMessage());
			ex.printStackTrace();
		}
		return id;
	}

	// ///////////////////////////////////////// Data Population Method
	// //////////////////////////////////////////////////////
	public static void populateDepartment(Connection conn) {
		for (int i = 1; i <= 60; i++) {
			String deptName;
			
			if (i == 1) {
	            deptName = "MET";
	        } else if(i==2) {
	        	deptName = "IET";
	        } else if(i==3) {
	        	deptName = "CIVIL";
	        } else if(i==4) {
	        	deptName = "ARCH";
	        } else if(i==5) {
	        	deptName = "PHARMA";
	        } else if(i==6) {
	        	deptName = "LAW";
	        } else if(i==7) {
	        	deptName = "APPLIED";
	        } else if(i==8) {
	        	deptName = "PRODUCTION";
	        } else {
	            deptName = "Dept" + i;
	        }
			int buildingNum = (i-1)/10 +1;//every 10 department are in a separate building
			int budget = 10000*(7-buildingNum);
			if (insertDepartment(buildingNum, deptName, budget, conn) == 0) {
				System.err.println("insertion of record " + deptName + " failed");
				break;
			} else
				System.out.println(deptName + "insertion was successful");
		}
	}

	public static void populateInstructor(Connection conn) {
		int instructorID = 1;
		for (int i = 1; i <= 60; i++) {
			int numOfInstructors = 10 + (int)(Math.random() * 26);
			
			if(i==1) {
				departmentInstructors.add(numOfInstructors);
			}else {
				departmentInstructors.add(numOfInstructors+departmentInstructors.get(i - 2));
			}
			
			String deptName;
			if (i == 1) {
	            deptName = "MET";
	        } else if(i==2) {
	        	deptName = "IET";
	        } else if(i==3) {
	        	deptName = "CIVIL";
	        } else if(i==4) {
	        	deptName = "ARCH";
	        } else if(i==5) {
	        	deptName = "PHARMA";
	        } else if(i==6) {
	        	deptName = "LAW";
	        } else if(i==7) {
	        	deptName = "APPLIED";
	        } else if(i==8) {
	        	deptName = "PRODUCTION";
	        } else {
	        	deptName = "Dept" + i;
	        }
			
			for (int j = 1; j<=numOfInstructors;j++) {
				if (insertInstructor(instructorID, "Instructor" + instructorID, 5000 + instructorID * 10, deptName, conn) == 0) {
					System.err.println("insertion of record " + "Instructor" + instructorID + " failed");
					break;
				} else {
					System.out.println("Instructor" + instructorID + "insertion was successful");
				}
				instructorID++;
			}
		}
			
	}

	public static void populateClassroom(Connection conn) {
		int numOfClassrooms = 280;
		int buildingNum = 0;
		for (int i = 1; i <= numOfClassrooms; i++) {
			if (i<=40) {
				buildingNum = 1;
			} else if (i<=80 && i>40 ) {
				buildingNum = 2;
			} else if (i<=120 && i>80 ) {
				buildingNum = 3;
			} else if (i<=160 && i>120 ) {
				buildingNum = 4;
			} else if (i<=200 && i>160 ) {
				buildingNum = 5;
			} else if (i<=240 && i>200 ) {
				buildingNum = 6;
			} else{
				buildingNum = 7;
			}
			int roomID = i;
			int roomNum = i - 40*(buildingNum-1);
			
			if (insertClassroom(buildingNum, roomNum, 200+roomID, conn) == 0) {
				System.err.println("insertion of record: Classroom " + roomID + " failed");
				break;
			} else
				System.out.println("Classroom " + roomID + "insertion was successful");
		}
	}

	@SuppressWarnings("deprecation")
	public static void populateTimeSlot(Connection conn) {
		int numOfTimeSlots = 6*5;
		for (int i = 1; i <= numOfTimeSlots; i++) {
			String day;
			int dayID;
			if (i<=5) {
				day = "Monday";
				dayID=0;
			}else if (i>5 && i <=10) {
				day = "Tuesday";
				dayID=1;
			}else if (i>10 && i <=15) {
				day = "Wednesday";
				dayID=2;
			}else if (i>15 && i <=20) {
				day = "Thursday";
				dayID=3;
			}else if (i>20 && i <=25) {
				day = "Friday";
				dayID=4;
			}else {
				day = "Saturday";
				dayID=5;
			}
			int slot = i - dayID*5;
			int slotID = i;
			
			Time slotStartTime = null;
	        Time slotEndTime = null;

	        switch (slot) {
	            case 1:
	            	slotStartTime = new Time(8, 30, 0);
	            	slotEndTime = new Time(10, 0, 0);
	                break;
	            case 2:
	            	slotStartTime = new Time(10, 30, 0);
	            	slotEndTime = new Time(12, 0, 0);
	                break;
	            case 3:
	            	slotStartTime = new Time(12, 15, 0);
	            	slotEndTime = new Time(13, 45, 0);
	                break;
	            case 4:
	            	slotStartTime = new Time(14, 15, 0);
	            	slotEndTime = new Time(15, 45, 0);
	                break;
	            case 5:
	            	slotStartTime = new Time(16, 0, 0);
	            	slotEndTime = new Time(17, 30, 0);
	                break;
	            default:
	                System.out.println("Invalid slot number. Please choose a number between 1 and 5.");
	                return;       
	        }
			
			if (insertTimeSlot(slotID, day, slotStartTime, slotEndTime, conn) == 0) {
				System.err.println("insertion of record: " + day + "slot " + slot + "failed");
				break;
			} else
				System.out.println(day + "slot "+ slot + "insertion was successful");
		}
	}

	public static void populateStudent(Connection conn) {
		int studentID=1;
//		double minGPA = 0.7;
//      double maxGPA = 5.7;
        
		for (int i = 1; i <= 60; i++) {
			int firstInstID;
			String deptName;
			if (i == 1) {
	            deptName = "MET";
	        } else if(i==2) {
	        	deptName = "IET";
	        } else if(i==3) {
	        	deptName = "CIVIL";
	        } else if(i==4) {
	        	deptName = "ARCH";
	        } else if(i==5) {
	        	deptName = "PHARMA";
	        } else if(i==6) {
	        	deptName = "LAW";
	        } else if(i==7) {
	        	deptName = "APPLIED";
	        } else if(i==8) {
	        	deptName = "PRODUCTION";
	        } else {
	        	deptName = "Dept" + i;
	        }
			
			int numOfStudents;
			if (i ==1) {
				numOfStudents = 2500;
			}else if(i==2) {
				numOfStudents = 1850;
			}else if(i>2 && i <9) {
				numOfStudents = 1500;
			}else {
				numOfStudents = 1200;
			}
			
			int lastInstId = departmentInstructors.get(i - 1);
			if(i==1) {
				firstInstID = 1;
			}else {
				firstInstID = departmentInstructors.get(i - 2) - 1;
			}
			
			for(int j=1; j<=numOfStudents; j++) {
		        
				double  GPA = 4 * Math.random();
				
				int instructorID = ThreadLocalRandom.current().nextInt(firstInstID, lastInstId + 1);
		        
				if (insertStudent(studentID, "Student" + studentID, (int)GPA, deptName, instructorID, conn) == 0) {
					System.err.println("insertion of record " + i + " failed");
					break;
				} else {
					System.out.println("insertion was successful");
				}
				studentID++;
			}
		}
	}

	public static void populateCourse(Connection conn) {
		int courseID = 1;
		for(int dept = 1; dept<=60; dept++) {
			
			String deptName;
			if (dept == 1) {
	            deptName = "MET";
	        } else if(dept==2) {
	        	deptName = "IET";
	        } else if(dept==3) {
	        	deptName = "CIVIL";
	        } else if(dept==4) {
	        	deptName = "ARCH";
	        } else if(dept==5) {
	        	deptName = "PHARMA";
	        } else if(dept==6) {
	        	deptName = "LAW";
	        } else if(dept==7) {
	        	deptName = "APPLIED";
	        } else if(dept==8) {
	        	deptName = "PRODUCTION";
	        } else {
	        	deptName = "Dept" + dept;
	        }
			
			int numOfCourses = 20 + (int)(Math.random() * 26);
			
			if(dept==1) {
				departmentCourses.add(numOfCourses);
			}else{
				departmentCourses.add(numOfCourses+departmentCourses.get(dept-2));
			}
			totalCourses=+numOfCourses;
			
			for (int i = 1; i <= numOfCourses; i++) {
				int courseCredit = 1+ (int)(Math.random() * 8);
				if (insertCourse(courseID, "Course" + i, courseCredit, deptName, conn) == 0) {
					System.err.println("insertion of record: Course" + i + "in " + dept + " failed");
					break;
				} else {
					System.out.println("Course" + i + "in " + dept + "insertion was successful");
				}
				courseID++;
			}
		}
	}

	public static void populatePrerequiste(Connection conn) {
		for (int i = 1; i <= totalCourses; i++) {
			if (insertPrerequiste(i, i, conn) == 0) {
				System.err.println("insertion of record " + i + " failed");
				break;
			} else
				System.out.println("insertion was successful");
		}
	}

	public static void populateSection(Connection conn) {
		int secID = 1;
		for(int i=1; i<=60; i++) {
			
			int deptCourses;
			if(i==1) {
				deptCourses=departmentCourses.get(i-1);
			}else {
				deptCourses=departmentCourses.get(i-1)- departmentCourses.get(i-2);;
			}
			
			int firstInstID;
			int lastInstId = departmentInstructors.get(i - 1);
			if(i==1) {
				firstInstID = 1;
			}else {
				firstInstID = departmentInstructors.get(i - 2) - 1;
			}
			
			for (int j = 1; j <= deptCourses; j++) {
				int classID = 1 + (int)(Math.random() * 240);
				int classroomNo = 1;
				int buildingNum;
				if (classID<=40) {
					buildingNum = 1;
				} else if (classID<=80 && classID>40 ) {
					buildingNum = 2;
					classroomNo = classID - 40*(buildingNum-1);
				} else if (classID<=120 && classID>80 ) {
					buildingNum = 3;
					classroomNo = classID - 40*(buildingNum-1);
				} else if (classID<=160 && classID>120 ) {
					buildingNum = 4;
					classroomNo = classID - 40*(buildingNum-1);
				} else if (classID<=200 && classID>160 ) {
					buildingNum = 5;
					classroomNo = classID - 40*(buildingNum-1);
				} else if (classID<=240 && classID>200 ) {
					buildingNum = 6;
					classroomNo = classID - 40*(buildingNum-1);
				} else{
					buildingNum = 7;
					classroomNo = classID - 40*(buildingNum-1);
				}
				int courseID = 1;
				if(i==1) {
					courseID = j;
				}else {
					courseID = departmentCourses.get(i-2) + j;
				}
				double semesterPer = (double)j/deptCourses;
				int semester=0;
				if(semesterPer<=(double)(1.0/8)) {
					semester = 1;
				} else if(semesterPer<=(double)(2.0/8.0) && semesterPer>(double)(1.0/8.0)) {
					semester = 2;
				} else if(semesterPer<=(double)(3.0/8.0) && semesterPer>(double)(2.0/8.0)) {
					semester = 3;
				} else if(semesterPer<=(double)(4.0/8.0) && semesterPer>(double)(3.0/8.0)) {
					semester = 4;
				} else if(semesterPer<=(double)(5.0/8.0) && semesterPer>((double)4.0/8.0)) {
					semester = 5;
				} else if(semesterPer<=(double)(6.0/8.0) && semesterPer>(double)(5.0/.08)) {
					semester = 6;
				} else if(semesterPer<=(double)(7.0/8.0) && semesterPer>((double)6.0/8.0)) {
					semester = 7;
				} else {
					semester = 8;
				}
				int instructorID = ThreadLocalRandom.current().nextInt(firstInstID, lastInstId + 1);
				
				if (insertSection(secID, semester, 2025, instructorID, courseID, buildingNum, classroomNo, conn) == 0) {
					System.err.println("insertion of record " + i + " failed");
					break;
				} else
					System.out.println("insertion was successful of section"+secID);
				secID++;
			}
		}
		
	}

	public static void populateTakes(Connection conn) {
		int studentID=1;
		double j = 0.7;
		for (int i = 1; i <= 60; i++) {
			
			int numOfStudents;
			if (i ==1) {
				numOfStudents = 2500;
			}else if(i==2) {
				numOfStudents = 1850;
			}else if(i>2 && i <9) {
				numOfStudents = 1500;
			}else {
				numOfStudents = 1200;
			}
			
			for(int f = 1; f<=numOfStudents; f++) {
				if (j == 5)
					j = 0.7;
				int sectionID = 1 + (int)(Math.random() * totalCourses);
				if (insertTakes(studentID, sectionID, j, conn) == 0) {
					System.err.println("insertion of record " + i + " failed");
					break;
				} else {
					System.out.println("insertion was successful");
				}
				j += 0.3;
				studentID++;
			}
		}
			
	}

	public static void populateSectionTime(Connection conn) {
		int sectionID = 1;
		int slot = 1;
		for (int i = 1; i <= totalCourses; i++) {
			if(slot ==6) {
				slot = 1;
			}
			if (insertSectionTime(slot, sectionID, conn) == 0) {
				System.err.println("insertion of record " + i + " failed");
				break;
			} else {
				System.out.println("insertion was successful");
			}
			sectionID++;
			slot++;
		}
	}

	public static void insertSchema1(Connection connection) {
		populateDepartment(connection);
		populateInstructor(connection);
		populateClassroom(connection);
		populateTimeSlot(connection);
		populateStudent(connection);
		populateCourse(connection);
		populatePrerequiste(connection);
		populateSection(connection);
		populateTakes(connection);
		populateSectionTime(connection);
	}

	public static void main(String[] argv) {

		System.out.println("-------- PostgreSQL " + "JDBC Connection Testing ------------");

		try {

			Class.forName("org.postgresql.Driver");

		} catch (ClassNotFoundException e) {

			System.out.println("Where is your PostgreSQL JDBC Driver? " + "Include in your library path!");
			e.printStackTrace();
			return;

		}

		System.out.println("PostgreSQL JDBC Driver Registered!");

		Connection connection = null;
		try {
			connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/schema1", "postgres", System.getenv("PGPASSWORD"));  // set PGPASSWORD before running
			insertSchema1(connection);

		} catch (SQLException e) {

			System.out.println("Connection Failed! Check output console");
			e.printStackTrace();
			return;

		}

		if (connection != null) {
			System.out.println("Connection established successfully!");
		} else {
			System.out.println("Failed to make connection!");
		}
	}
}
