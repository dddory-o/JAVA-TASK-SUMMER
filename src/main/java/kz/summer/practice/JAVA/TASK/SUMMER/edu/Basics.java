package kz.summer.practice.JAVA.TASK.SUMMER.edu;

public class Basics {
    public static void main(String[] args) {
        // Primitives
        byte b = 127;
        short s = 32000;
        int i = 2_000_000_000;
        long l = 9_000_000_000_000_000_000L; 
        float f = 3.14f;
        double d = 3.1415926535;
        char c = 'A';
        boolean bool = true;

        // Type Casting
        double autoExpanded = i; // int -> double (widening conversion)
        float casted = (float) d; // double -> float (narrowing conversion)

        // Boxing and Unboxing
        // Types of wrapper classes: Integer, Double, Float,
        // Long, Short, Byte, Character, Boolean  
        
        Integer boxed = i; // primitive wrapped into Integer (autoboxing)
        int unboxed = boxed; // Integer -> int
        Integer.parseInt("345"); // String to int

        // Operators
        //Arithmetic Operators: +, -, *, /, %
        int x = 5;      
        int y = 3;
        int and = x & y;
        int or = x | y;
        int multiply = x * y;
        int divide = x / y;
        int modulus = x % y;
        
        //Increment and Decrement
        x++; // x = x + 1
        y--; // y = y - 1

        //Comparison Operators: ==, !=, >, <, >=, <=
        boolean isEqual = (x == y);
        boolean isGreater = (x > y);
        boolean isLess = (x < y);   
        boolean isNotEqual = (x != y);
        boolean isLessOrEqual = (x <= y);
        boolean isGreaterOrEqual = (x >= y);

        // Logical Operators: &&, ||, !
        boolean andLogicOp = (x > 0) && (y > 0);
        boolean orLogicOp = (x > 0) || (y > 0);
        boolean notLogicOp = !(x > 0);

        // Bitwise Operators: &, |, ^, ~, <<, >>, >>>
        int bitwiseAnd = x & y; // 5 & 3 = 1
        int bitwiseOr = x | y;  // 5 | 3 = 7
        int bitwiseXor = x ^ y; // 5 ^ 3 = 6
        int bitwiseNot = ~x;    // ~5 = -6
        int leftShift = x << 1; // 5 << 1 = 10
        int rightShift = x >> 1; // 5 >> 1 = 2
        int unsignedRightShift = x >>> 1; // 5 >>> 1 = 2
        
        // Ternary Operator
        String result = (x > y) ? "X больше" : "Y больше";

        //Assignment Operators: +=, -=, *=, /=, %=
        x += 2; // x = x + 2
        x -= 1; // x = x - 1
        y *= 3; // y = y * 3
        y /= 2; // y = y / 2
        x %= 2; // x = x % 2


        // Control Structures
        // if, else if, else
        if (x > y) {
            System.out.println("X more Y");
        } else if (x < y) {
            System.out.println("Y more X");
        } else {
            System.out.println("X and Y are equal");
        }
        // switch
        switch (x) {
           case  (1):
               System.out.println("X is 1");
               break;
           case (2):
               System.out.println("X is 2");
               break;
           case (3):
               System.out.println("X is 3");
               break;
           default:
               System.out.println("X is not 1, 2, or 3");
               break;
       }
    }
}
