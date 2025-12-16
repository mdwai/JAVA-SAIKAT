package javaapplication;
import java.util.Scanner;
public class method_overload2
{
    public static void main(String[] args)
    {
        int n = 5;
        double d = 6.8;
        System.out.println("Good morning ");
        My_fun();
        System.out.println("Good afternoon ");
        My_fun(n);
        System.out.println("Good evening ");
        My_fun(d);
        System.out.println("Good night");
        My_fun();
        // Example call to the String overload for completeness
        My_fun("Hello World");
        System.out.println("Bye");
    }
    static void My_fun()
    {
        System.out.println("Here My_fun without argument and return");
    }
    static void My_fun(int x)
    {
        System.out.println(x);
    }
    static void My_fun(double d) {
        // Use printf to handle floating-point precision
        System.out.printf("%.2f%n", d * d);
    }
    static void My_fun(String s)
    {
        System.out.println(s.length());
    }
}