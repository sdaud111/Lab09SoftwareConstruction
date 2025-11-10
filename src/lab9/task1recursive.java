package lab9;
class task1recursive {
public static String stringValue(int n, int base) {
String digits = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
if(n<0) {
return "-" + stringValue(-n, base);
}
else if(n < base) {
return digits.substring(n,n+1);
}
else {
return stringValue(n/base,base) + digits.charAt(n%base);
}
}
public static void main(String[] args) {
String result = stringValue(288,17);
System.out.println("The result is "+ result);
}
}