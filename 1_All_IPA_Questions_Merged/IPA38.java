// ==================== SUBSCRIBE DECODING PLACEMENTS ====================
// FOLDER: IPA38

/*
===================== QUESTION =====================
Create a class HeadSets with below attributes:

headsetName - String
brand-String 
price - int
available- boolean

The above attributes should be private, write getters, setters and parameterized constructor as required.

Create class Solution with main method.
Implement two static methods - findTotalPriceForGivenBrand and findAvailableHeadsetWithSecondMinPrice in Solution class.

findTotalPriceForGivenBrand method:
--------------------------------------
The method will return the total price of Headsets from array of Headset objects for the given brand(String parameter passed).
If no Headsets with the given brand is present in the array of Headsets objects, then the method should return 0.

findAvailableHeadsetWithSecondMinPrice method:
-----------------------------------------------
This method will take array of Headset objects as an input parameter and returns the available Headset object with the 
second lowest/minimum price from the given array of objects. 

If no Headsets with the above condition is present in the array of Headsets objects, then the method should return null.

Note : 
No two Headsets will have the same price.
All the searches should be case insensitive.

The above mentioned static methods should be called from the main method.

For findTotalPriceForGivenBrand method - The main method should print the returned total price as it is if the returned 
value is greater than 0 or it should print "No Headsets available with the given brand".
Eg: 4500
where 4500 is the total Headsets price

For findAvailableHeadsetWithSecondMinPrice method - The main method should print the headsetsName and price from the 
returned Headsets object if the returned value is not null.
If the returned value is null then it should print "No Headsets available".

Eg:Logitech Wired
1500
where Logitech Wired is the headsetName and 1500 is the price

Before calling these static methods in main, use Scanner object to read the values of four Headset objects referring 
attributes in the above mentioned attribute sequence.
Next, read the value of String parameter for capturing brand.

Consider below sample input and output:

Input1:
----------------
boAt BassHeads
boAt
1220
true
Over Ear Wired
boAt
549
true
In Ear with Mic
JBL
450
true
Buds 2 Neo
RealMe
500
true
boAt

Output:
---------------
1769
Buds 2 Neo
500


Input2:
--------------------
boAt BassHeads
boAt
1220
false
Over Ear Wired
boAt
1549
false
In Ear with Mic
JBL
450
false
Buds 2 Neo
RealMe
500
false
boAt
Output:
--------------
2769
No Headsets available
--------------------------------------------------
Sample code snippet for reference:
Please use below code to build your solution.
--------------------------------------------------
import java.util.Scanner;
public class MyClass
{
public static void main(String[] args)
{
//code to read values
//code to call required method
//code to display the result
}
public static int findTotalPriceForGivenBrand (/* required parameters to be added */)
{
Restricted for circulation outside TCS Xplore 9
//method logic
}
public static HeadSets findAvailableHeadsetWithSecondMinPrice (/* required parameters to be 
added */)
//method logic
}

class HeadSets 
{
//code to build the class
}
-------------------------------------------------
Note on using Scanner object:
Sometimes scanner does not read the new line character while invoking methods like nextInt(), nextDouble() etc.
Usually, this is not an issue, but this may be visible while calling nextLine() immediately after those methods.
Consider below input values:
1001
Savings
Referring below code:
Scanner sc = new Scanner(System.in);
int x = sc.nextInt();
String str = sc.nextLine(); -> here we expect str to have value Savings.Instead it may be "".
If above issue is observed, then it is suggested to add one more explicit call to nextLine() after 
reading numeric value.
======================================================
*/


// ----------------- SOLUTION (IPA38.java) -----------------
package IPA38;
import java.util.*;
public class IPA38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HeadSets[] hs = new HeadSets[4];
        for (int i = 0; i < hs.length; i++) {
            String a = sc.nextLine();
            String b = sc.nextLine();
            int c = sc.nextInt();sc.nextLine();
            boolean d = sc.nextBoolean();sc.nextLine();

            hs[i] = new HeadSets(a,b,c,d);
        }
        String br = sc.nextLine();
        int ans1 = findTotalPriceForGivenBrand(hs,br);
        if(ans1!=0)
        {
            System.out.println(ans1);
        }
        else
        {
            System.out.println("No Headsets available with the given brand");
        }
        HeadSets ans2 = findAvailableHeadsetWithSecondMinPrice(hs);
        if(ans2!=null)
        {
            System.out.println(ans2.getHname());
            System.out.println(ans2.getPrice());
        }
        else
        {
            System.out.println("No Headsets available");
        }
    }

    public static int findTotalPriceForGivenBrand(HeadSets[]h, String b)
    {
        int sum = 0;
        for (int i = 0; i < h.length; i++) {
            if(h[i].getBrand().equalsIgnoreCase(b))
            {
                sum += h[i].getPrice();
            }
        }
        return sum;
    }

    public static HeadSets findAvailableHeadsetWithSecondMinPrice(HeadSets[] h)
    {
        for (int i = 0; i < h.length-1; i++) {
            for (int j = i+1; j < h.length; j++) {
                if(h[i].getPrice()>h[j].getPrice())
                {
                    HeadSets k = h[i];
                    h[i] = h[j];
                    h[j] = k;
                }
            }
        }
        if(h[1].getAvailable()==true)
        {
            return h[1];
        }
        else
        {
            return null;
        }
    }
}
class HeadSets
{
    private String hname;
    private String brand;
    private int price;
    private boolean available;
    public HeadSets(String hname, String brand, int price,boolean available)
    {
        this.hname = hname;
        this.brand = brand;
        this.price = price;
        this.available = available;
    }
    public String getHname()
    {
        return hname;
    }
    public void setHname(String hname)
    {
        this.hname = hname;
    }
    public String getBrand()
    {
        return brand;
    }
    public void setBrand(String brand)
    {
        this.brand = brand;
    }
    public int getPrice()
    {
        return price;
    }
    public void setPrice(int price)
    {
        this.price = price;
    }
    public boolean getAvailable()
    {
        return available;
    }
    public void setAvailable(boolean available)
    {
        this.available = available;
    }
}

// ==================== SUBSCRIBE DECODING PLACEMENTS ====================
