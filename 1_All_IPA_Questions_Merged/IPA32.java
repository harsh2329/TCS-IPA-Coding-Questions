// ==================== SUBSCRIBE DECODING PLACEMENTS ====================
// FOLDER: IPA32

/*
===================== QUESTION =====================
Create a class TravelAgencies with below attributes:

regNo – int
agencyName – String
pakageType – String
price – int
flightFacility – boolean

Write getters, setters for the above attributes . Create constructor which takes parameter in the above sequence.

Create class Solution with main method. Implement two static methods – findAgencyWithHighestPackagePrice and 
agencyDetailsforGivenIdAndType in Solution class.

findAgencyWithHighestPackagePrice method:

This method will take array of TravelAgencies objects as an input parameter and return the highest package 
price from the given array of objects.

agencyDetailsForGivenldAndType method:

This method will take three input parameters -array of TravelAgencies objects, int parameter regNo and String
parameter packageType. The method will return the TravelAgencies object based on below conditions.

FlightFacility should be available.
The input parameters(regNo and packageType) should matched with the regNo and packageType of TravelAgencies object.
If any of the above conditions are not met, then the method should return null. Note : Same Travel agency can 
have more than one package type. Travel agency and package type combination is unique. All the searches should 
be case insensitive.

The above mentioned static methods should be called from the main method.


For findAgencyWithHighestPackagePrice method – The main method should print the highestPackagePrice as it is. 
For agencyDetailsForGivenldAndType method -The main method should print the AgencyName and price of the returned 
object.The AgencyName and price should be concatinated with : while printing.
---------
Input
---------
123
A2Z Agency
Platinum
50000
true
345
SSS Agency
Gold
30000
false
987
Cox and Kings
Diamond
40000
true
888
Global Tours
Silver
20000
false
987
Diamond
-------------------------------
Output
-------------------------------
50000
Cox and Kings:40000
======================================================
*/


// ----------------- SOLUTION (MyClass.java) -----------------
package IPA32;
import java.util.*;

public class MyClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TravelAgencies[] ta = new TravelAgencies[3];
        for(int i =0; i<3; i++)
        {
            int a = sc.nextInt();sc.nextLine();
            String b = sc.nextLine();
            String c = sc.nextLine();
            int d = sc.nextInt();sc.nextLine();
            boolean e = sc.nextBoolean();

            ta[i] = new TravelAgencies(a,b,c,d,e);
        }

        int res1 = findAgencyWithHighestPackagePrice(ta);
        System.out.println(res1);
        int regNo = sc.nextInt();sc.nextLine();
        String packageType = sc.nextLine();
        sc.close();
        TravelAgencies res2 = agencyDetailsForGivenIdAndType(ta,regNo,packageType);
        if(res2!=null)
        {
            System.out.println(res2.getAgencyName()+":"+res2.getPrice());
        }
        
    }
    public static int findAgencyWithHighestPackagePrice(TravelAgencies[] ta)
    {
        int max = 0;
        for(int i=0; i<ta.length; i++)
        {
            if(ta[i].getPrice()>max)
            {
                max = ta[i].getPrice();
            }
        }
        if(max>0)
        {
            return max;
        }
        else
        {
            return 0;
        }
    }
    public static TravelAgencies agencyDetailsForGivenIdAndType(TravelAgencies[] ta, int reg, String pt)
    {
        for(int i=0; i<ta.length; i++)
        {
            if(ta[i].getFlightFacility()==true && ta[i].getRegno()==reg && ta[i].getPackageType()==pt)
            {
                return ta[i];
            }
        }
        return null;
    }
}
class TravelAgencies
{
    int regno;
    String agencyName;
    String packageType;
    int price;
    boolean flightFacility;
// constructor
    public TravelAgencies(int regno, String agencyName, String packageType, int price, boolean flightFacility)
    {
        this.regno = regno;
        this.agencyName = agencyName;
        this.packageType = packageType;
        this.price = price;
        this.flightFacility = flightFacility;
    }
// getter method, setter method
    public int getRegno()
    {
        return regno;
    }
    public void setRegno(int regno)
    {
        this.regno = regno;
    }
    public String getAgencyName()
    {
        return agencyName;
    }
    public void setAgencyName(String agencyName)
    {
        this.agencyName = agencyName;
    }
    public String getPackageType()
    {
        return packageType;
    }
    public void setPackageType(String packageType)
    {
        this.packageType = packageType;
    }
    public int getPrice()
    {
        return price;
    }
    public void setPrice(int price)
    {
        this.price = price;
    }
    public boolean getFlightFacility()
    {
        return flightFacility;
    }
    public void setFlightFacility(boolean flightFacility)
    {
        this.flightFacility = flightFacility;
    }
}

// ==================== SUBSCRIBE DECODING PLACEMENTS ====================
