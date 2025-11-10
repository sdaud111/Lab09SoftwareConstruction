package lab9;

public class Main {
public static boolean isEven(int n) throws Exception {
if (n > 1000) {
throw new Exception("Number is too large for recursion. Use a number < 100");
}
if (n < 0) {
n = -n;
}
if (n == 0) {
return true;
} else {
return isOdd(n - 1);
}
}
public static boolean isOdd(int n) throws Exception {
if (n > 1000) {
throw new Exception("Number is too large for recursion. Use a number < 100");
}
if (n < 0) {
n = -n;
}
if (n == 0) {
return false;
} else {
return isEven(n - 1);
}
}
public static void main(String[] args) {
int number = -256;
try {
boolean even = isEven(number);
System.out.println("The number is " + number);
System.out.println("Is the number even? " + even);
} catch (Exception e) {
System.out.println("Error: " + e.getMessage());
}
}
}