package com.mycompany.agency;




public class Staff
{
    private StaffMember[] staffList;

    //-----------------------------------------------------------------
    //  Constructor: Sets up the list of staff members.
    //-----------------------------------------------------------------
    public Staff()
    {
        staffList = new StaffMember[8];
        // TODO Add the data/information for the staff
        Executive exec = new Executive("Moaath Alrajab",
                "25 New Tree Line", "516-101-3131",
                "000-000-1234", 20000.00);


        staffList[0] = exec;
        staffList[1] = new StaffEmployee("John",
                "456 Off Line", "516-555-0101",
                "516-65-4321", 1546.15);

        staffList[2] = new StaffEmployee("William",
                "789 Off Rocker", "516-555-0000",
                "631-20-3040", 1669.23);


        TempEmploee temp = new TempEmploee("Sam",
                "678 Fifth Ave.", "516-555-0690",
                "516-47-3625", 15.55);
        temp.addHours(40);
        staffList[3] = temp;

        staffList[4] = new Intern("Alex",
                "987 Wood Blvd.", "516-555-8374");

        staffList[5] = new Intern("Ahmad",
                "321 Elm Lane", "516-555-7282");

        staffList[6] = new Intern("Maya",
                "1 Wood Blvd.", "516-555-4312");

        staffList[7] = new Intern("Shahen",
                "4 Elm Lane", "516-555-7222");

        // TODO 1: Add 6 emploees to the staffList


        // FIXME Add money
        ((Executive)staffList[0]).awardBonus(1900.50);


    }

    //-----------------------------------------------------------------
    //  Pays all staff members.
    //-----------------------------------------------------------------
    public void payday ()
    {
        double amount;

        for (int count=0; count < staffList.length; count++)
        {
            System.out.println(staffList[count]);

            amount = staffList[count].pay();  // polymorphic

            if (amount == 0.0)
                System.out.println("-- DONE ---!");
            else
                System.out.println("Paid: " + amount);

            System.out.println("+++++++++++++++++++++++");
        }
    }
}
