// ==================== SUBSCRIBE DECODING PLACEMENTS ====================
// FOLDER: IPA53

/*
===================== QUESTION =====================
Create a Class Course with below attributes:

CourseName - String
CourseNumber - int
Mode - String
Sharedata - boolean

Write getters, setters and parameterized constructor as required. 

Create class Solution with main method. 

Implement static method - findCourseStatus in Solution class.

This method will take a String parameter along with the other parameter as array of Course objects. 
The method will return status where the String parameter appears in the side attribute (with case insensitive search).

If the number of the course greater than equal to 1000, print "High", if greater or equal to 500 but less than 1000 then print
"Medium" and if less than 500 then print "Low".

If the taken string not match with the Course name then print "No course found".


Consider below sample input and output:

Input 1:
------------
Java
1200
Online
False
Python
600
Offline
False
HTML
800
Offline
False
JavaScript
300
Online
True
Python

Output 1:
------------
Medium
=========================================
Input 2:
------------
Java
1200
Online
False
Python
600
Offline
False
HTML
800
Offline
False
JavaScript
300
Online
True
PHP

Output 2:
-------------
No course found
======================================================
*/


// ----------------- SOLUTION (Solution.java) -----------------
package IPA53;
import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Course[] co = new Course[4];
        for (int i = 0; i < co.length; i++) {
            String a = sc.nextLine();
            int b = Integer.parseInt(sc.nextLine());
            String c = sc.nextLine();
            boolean d = sc.nextBoolean();sc.nextLine();

            co[i] = new Course(a,b,c,d);
        }
        String name = sc.nextLine();
        String status = findCourseStatus(co,name);
        if(status!=null)
        {
            System.out.println(status);
        }
        else
        {
            System.out.println("No course found");
        }
    }
    public static String findCourseStatus(Course[] c, String n)
    {
        for (int i = 0; i < c.length; i++) {
            if(c[i].getName().equalsIgnoreCase(n))
            {
                if(c[i].getNumber()>=1000)
                {
                    return "High";
                }
                else if(c[i].getNumber()>=500 && c[i].getNumber()<1000)
                {
                    return "Medium";
                }
                else
                {
                    return "Low";
                }
            }
        }
        return null;
    }
}
class Course
{
    String name, mode;
    int number;
    boolean data;
    public Course(String name, int number,String mode, boolean data) {
        this.name = name;
        this.mode = mode;
        this.number = number;
        this.data = data;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getMode() {
        return mode;
    }
    public void setMode(String mode) {
        this.mode = mode;
    }
    public int getNumber() {
        return number;
    }
    public void setNumber(int number) {
        this.number = number;
    }
    public boolean isData() {
        return data;
    }
    public void setData(boolean data) {
        this.data = data;
    }
    
}

// ==================== SUBSCRIBE DECODING PLACEMENTS ====================
