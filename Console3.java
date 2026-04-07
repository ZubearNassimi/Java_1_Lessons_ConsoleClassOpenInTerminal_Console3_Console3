package Lessons.ConsoleClassOpenInTerminal.Console3;
import java.io.*;
class Console3
{

    public static void main(String[] args)
    {
        Console myConsole  = System.console();

        if (myConsole == null)
        {
            System.out.println("No console: non-interactive mode!");
            System.exit(0);
        }

        System.out.print("Enter your username: ");
        String username = myConsole.readLine();
        System.out.print("Enter your password: ");
        char[] password = myConsole.readPassword();
        System.out.println (password);
        System.out.println (password);
        System.out.println (password);
        String passport = myConsole.readLine("Enter your %d (th) passport number: ", 2);
        System.out.println ("Password = " + password);
        System.out.println ("Passport = " + passport);
    }
}
