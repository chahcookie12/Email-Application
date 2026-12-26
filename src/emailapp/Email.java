package emailapp;


import java.util.Locale;
import java.util.Scanner;

public class Email {
    private String firstName ;
    private String lastName ;
    private String password ;
    private String department ;
    private String alternateEmail ;
    private int mailboxCapacity ;
    private String email;
    private String companySuffix ="alico.ma";
    // constructor to receive first and last name
    public Email(String firstName, String lastName ) {
        this.firstName = firstName;
        this.lastName = lastName;
        System.out.println("EMAIL CREATED : " + this.firstName + " " + this.lastName);
        //call a method asking dor department - return department
        this.department = setDepartment();
        System.out.println("DEPARTMENT : " + this.department);
        // call a method that generates a random password
        this.password = randomPassword(8);
        System.out.println("YOUR PASSWORD IS : " + this.password);
        //combine elements to generate email
        email = firstName.toLowerCase() + "." + lastName.toLowerCase() + "@" + department +"." +companySuffix;
        System.out.println("YOUR EMAIL IS : " + email);
    }


    // ask for department
    private String setDepartment(){
        System.out.println("Enter the department\n1 for Sales\n2 for Development\n3 for Accounting\n0 for none ");
        Scanner in = new Scanner(System.in);
        int depChoice = in.nextInt();
        if (depChoice == 1 ){return "sales";}
        else if (depChoice == 2){return "development";}
        else if (depChoice == 3){return "accounting";}
        else return "";
    }

    // generate random password
    private String randomPassword(int length){
        String passwordSet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890!@&#";
        char password[] = new char[length];
        for (int i=0 ; i < length ; i++){
            int rand = (int) (Math.random() * passwordSet.length());
            password[i] = passwordSet.charAt(rand);}
        return new String(password);
    }
    // set the mailbox capacity

    // set the alternate email

    // change the password



}
