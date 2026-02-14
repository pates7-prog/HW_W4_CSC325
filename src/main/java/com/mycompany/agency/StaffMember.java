package com.mycompany.agency;



// TODO 1: Make this class work and public
// TODO 2: Made class abstract
 public abstract class StaffMember
{
    protected String name;
    protected String address;
    protected String phone;

    //-----------------------------------------------------------------
    //  Constructor: Sets up this staff member using the specified
    //  information.
    //-----------------------------------------------------------------
    public StaffMember(String eName, String eAddress, String ePhone)
    {
        name = eName;
        address = eAddress;
        phone = ePhone;
    }

    //-----------------------------------------------------------------
    // TODO 3: Returns a string including the basic employee information.
    //-----------------------------------------------------------------
    public String toString()
    {
        // TODO 4: ToString to return name and address
        return " Name: " + name + "\n" +
                "Address: " + address + "\n" +
                "Phone: " + phone;

    }

    //-----------------------------------------------------------------
    //  Derived classes must define the pay method for each type of
    //  employee.
    //-----------------------------------------------------------------
    public abstract double pay();
}
