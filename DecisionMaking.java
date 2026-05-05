package module1;

/*
 * Decision Making Statements in Java:
 * Used to control the flow of execution based on conditions.
 *
 * Types:
 * 1. Simple if
 * 2. if-else
 * 3. else-if ladder
 * 4. Nested if
 * 5. switch statement
 */

public class DecisionMaking {

    public static void main(String[] args) {

        // ===============================
        // 1. SIMPLE IF STATEMENT
        // ===============================

        int age = 20;

        if (age >= 18) {
            System.out.println("Simple if: Eligible to vote");
        }


        // ===============================
        // 2. IF-ELSE STATEMENT
        // ===============================

        int number = 7;

        if (number % 2 == 0) {
            System.out.println("If-Else: Number is Even");
        } else {
            System.out.println("If-Else: Number is Odd");
        }


        // ===============================
        // 3. ELSE-IF LADDER
        // ===============================

        int marks = 85;

        if (marks >= 90) {
            System.out.println("Else-if Ladder: Grade A");
        } else if (marks >= 75) {
            System.out.println("Else-if Ladder: Grade B");
        } else if (marks >= 50) {
            System.out.println("Else-if Ladder: Grade C");
        } else {
            System.out.println("Else-if Ladder: Fail");
        }


        // ===============================
        // 4. NESTED IF STATEMENT
        // ===============================

        int username = 1234;
        int password = 5678;

        if (username == 1234) {
            if (password == 5678) {
                System.out.println("Nested if: Login Successful");
            } else {
                System.out.println("Nested if: Incorrect Password");
            }
        } else {
            System.out.println("Nested if: Invalid Username");
        }


        // ===============================
        // 5. SWITCH STATEMENT
        // ===============================

        int day = 3;

        switch (day) {
            case 1:
                System.out.println("Switch: Monday");
                break;

            case 2:
                System.out.println("Switch: Tuesday");
                break;

            case 3:
                System.out.println("Switch: Wednesday");
                break;

            case 4:
                System.out.println("Switch: Thursday");
                break;

            default:
                System.out.println("Switch: Invalid Day");
        }
    }
}