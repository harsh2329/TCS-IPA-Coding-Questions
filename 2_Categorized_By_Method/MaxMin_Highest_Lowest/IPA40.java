// ==================== SUBSCRIBE DECODING PLACEMENTS ====================
// FOLDER: IPA40

/*
===================== QUESTION =====================
Create a class Car with the following attributes:

make - String
model - String
year - int
price - double

Write getters, setters and parameterized constructor in the above mentioned attribute sequence as required.

Create a class Solution with the main method.

Implement two static methods - findMostExpensiveCar and getCarByMakeAndModel in Solution class.

findMostExpensiveCar method:
This method will take an array of Car objects as input.
The method will return the Car object with the highest price.
If the array is empty, the method should return null.

getCarByMakeAndModel method:
This method will take three input parameters - array of Car objects, make and model (both strings).
The method will return the Car object that matches the make and model attributes passed as parameters.
If no car with the given make and model is present in the array of car objects, then the method should return null.

Note: The search should be case insensitive.

These above mentioned static methods should be called from the main method.

For findMostExpensiveCar method - The main method should print the make, model, year and price of the returned Car object. 
If the returned value is null then it should print "Sorry - No car is available".

For getCarByMakeAndModel method - The main method should print the year and price of the returned Car object. If the returned 
value is null then it should print "Sorry - No car is available".

Before calling these static methods in main, use Scanner object to read the values of four Car objects referring attributes in 
the above mentioned attribute sequence. Next, read the values for make and model.

Input:
-----------------
Mercedes
S-Class
2020
1250000
BMW
5-Series
2019
900000
Audi
A4
2022
800000
Jaguar
F-PACE
2021
1100000
Audi
A4

Output:
---------------------
Mercedes
S-Class
1250000.0
2020
2022
800000.0
======================================================
*/


// ----------------- SOLUTION (IPA40.java) -----------------
package IPA40;
import java.util.*;
public class IPA40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Car[] car = new Car[4];
        for (int i = 0; i < car.length; i++) {
            String a = sc.nextLine();
            String b = sc.nextLine();
            int c = sc.nextInt();sc.nextLine();
            double d = sc.nextDouble();sc.nextLine();

            car[i] = new Car(a,b,c,d);
        }
        String make = sc.nextLine();
        String model = sc.nextLine();

        Car ans1 = findMostExpensiveCar(car);
        if(ans1 != null)
        {
            System.out.println(ans1.getMake());
            System.out.println(ans1.getModel());
            System.out.println(ans1.getPrice());
            System.out.println(ans1.getYear());
        }
        else
        {
            System.out.println("Sorry - No car is available");
        }

        Car ans2 = getCarByMakeAndModel(car,make,model);
        if(ans2 != null)
        {
            System.out.println(ans2.getYear());
            System.out.println(ans2.getPrice());
        }
        else
        {
            System.out.println("Sorry - No car is available");
        }
    }
    public static Car findMostExpensiveCar(Car[] c)
    {
        for (int i = 0; i < c.length; i++) {
            for (int j = i; j < c.length; j++) {
                if(c[i].getPrice()>c[j].getPrice())
                {
                    Car h = c[i];
                    c[i] = c[j];
                    c[j] = h;
                }
            }
        }
        if(c.length>0)
        {
            return c[c.length-1];
        }
        return null;
    }
    public static Car getCarByMakeAndModel(Car[] c,String m, String n)
    {
        for (int i = 0; i < c.length; i++) {
            if(c[i].getMake().equalsIgnoreCase(m) && c[i].getModel().equalsIgnoreCase(n))
            {
                return c[i];
            }
        }
        return null;
    }
}
class Car
{
    private String make;
    private String model;
    private int year;
    private double price;
    public Car(String make, String model, int year, double price) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
    }
    public String getMake() {
        return make;
    }
    public void setMake(String make) {
        this.make = make;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    
}

// ==================== SUBSCRIBE DECODING PLACEMENTS ====================
