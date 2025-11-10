package lab9;

class task1iterative {
public static String stringValue(int n, int base) {
String digits = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
if (n == 0) {
return "0";
}
boolean negative = n < 0;
long num = Math.abs((long)n);
StringBuilder sb = new StringBuilder();
while (num > 0) {
sb.append(digits.charAt((int)(num % base)));
num /= base;
}
if (negative) {
sb.append('-');
}
return sb.reverse().toString();
}

public static void main(String[] args) {
int number = 288;
int base = 17;
String result = stringValue(number, base);
System.out.println("The result is " + result); 
}
}