import java.util.*;

public class Mini_Project
{
    public static void main(String[] args) 
{
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Data Types");
        System.out.println("2. Arithmetic Operators");
        System.out.println("3. Relational Operators");
        System.out.println("4. Logical Operators");
        System.out.println("5. Assignment Operators");
        System.out.println("6. If");
        System.out.println("7. If Else");
        System.out.println("8. Else-if Ladder");
        System.out.println("9. For Loop");
        System.out.println("10. While Loop"); 
        System.out.println("11. Do While Loop");
        System.out.println("12. 1D Array");
        System.out.println("13. 2D Array");
        System.out.println("14. Nested Loop");
        System.out.println("15. Exit");

            System.out.print("\nEnter Your Choice: ");
            int choice = sc.nextInt();

            if(choice == 1)
    {
            String name = "Ali";
            int age = 20;

            System.out.println("\n=== Data Types ===");
            System.out.println("name = " + name);
            System.out.println("age = " + age);
    }

            if(choice == 2)
    {
            int a = 10, b = 5;

            System.out.println("\n=== Arithmetic Operators ===");
            System.out.println("a = " + a + ", b = " + b);
            System.out.println("a + b = " + (a+b));
            System.out.println("a - b = " + (a-b));
            System.out.println("a * b = " + (a*b));
            System.out.println("a / b = " + (a/b));
            System.out.println("a % b = " + (a%b));
    }

            if(choice == 3)
    {
            int x = 10, y = 20;

            System.out.println("\n=== Relational Operators ===");
            System.out.println("x = " + x + ", y = " + y);
            System.out.println("x == y = " + (x == y));
            System.out.println("x != y = " + (x != y));
            System.out.println("x > y = " + (x > y));
            System.out.println("x < y = " + (x < y));
            System.out.println("x >= y = " + (x >= y));
            System.out.println("x <= y = " + (x <= y));
    }

            if(choice == 4)
    {
            boolean a = true, b = false;

            System.out.println("\n=== Logical Operators ===");
            System.out.println("a = " + a + ", b = " + b);
            System.out.println("a && b = " + (a && b));
            System.out.println("a || b = " + (a || b));
            System.out.println("!a = " + (!a));
    }

            if(choice == 5)
    {
            int num = 10;

            System.out.println("\n=== Assignment Operators ===");
            System.out.println("Initial num = " + num);

            num += 5;
            System.out.println("After num += 5 → " + num);

            num -= 3;
            System.out.println("After num -= 3 → " + num);

            num *= 2;
            System.out.println("After num *= 2 → " + num);

            num /= 4;
            System.out.println("After num /= 4 → " + num);

            num %= 5;
            System.out.println("After num %= 5 → " + num);
    }

        if(choice == 6)
    {
            int age = 18;

            System.out.println("\n=== If Statement ===");
            System.out.println("age = " + age);

            if(age >= 18)
                System.out.println("Result: You can vote");
    }

        if(choice == 7)
    {
            int age = 16;

            System.out.println("\n=== If Else ===");
            System.out.println("age = " + age);

            if(age >= 18)
                System.out.println("Result: You can vote");
            else
                System.out.println("Result: You cannot vote");
    }

        if(choice == 8)
    {
            int marks = 75;

            System.out.println("\n=== Else If Ladder ===");
            System.out.println("marks = " + marks);

            if(marks >= 90)
                System.out.println("Grade A");
            else if(marks >= 70)
                System.out.println("Grade B");
            else if(marks >= 50)
                System.out.println("Grade C");
            else
                System.out.println("Fail");
    }

        if(choice == 9)
    {
            System.out.println("\n=== For Loop ===");

            for(int i = 1; i <= 5; i++)
                System.out.println("i = " + i);
    }

        if(choice == 10)
    {
            System.out.println("\n=== While Loop ===");

            int i = 1;
            while(i <= 5)
    {
                System.out.println("i = " + i);
                i++;
    }
    }

        if(choice == 11)
    {
            System.out.println("\n=== Do While Loop ===");

            int i = 1;
            do
    {
                System.out.println("i = " + i);
                i++;
    }
            while(i <= 5);
    }

        if(choice == 12)
    {
            System.out.println("\n=== 1D Array ===");

            String[] names = {"Ali","Inam","Asif","Jamal","Salman","Sameer"};

            System.out.println("names[5] = " + names[5]);
    }

        if(choice == 13)
    {
            System.out.println("\n=== 2D Array ===");

            int[][] arr = {
                {10,20,30},
                {40,50,60},
                {70,80,90}
        };

            for(int i=0;i<3;i++)
    {
                for(int j=0;j<3;j++)
                    System.out.print(arr[i][j] + " ");
                System.out.println();
    }
    }

        if(choice == 14)
    {
            System.out.println("\n=== Nested Loop ===");

            for(int a=1;a<=3;a++)
    {
                for(int b=1;b<=3;b++)
                    System.out.print("*");
                System.out.println();
    }
    }

        if(choice == 15)
    {
            System.out.println("\nProgram Exited Successfully");
            return;
    }
    }
}