package lab9;

class task4reentrant {
public static int sum = 0;
public static int sumArraySafe(int[] arr, int index) {
if (index < arr.length) {
return arr[index] + sumArraySafe(arr, index + 1);
}
return sum;
}
public static int sumArrayUnsafe(int[] arr, int index) {
if (index < arr.length) {
sum += arr[index];
return sumArrayUnsafe(arr, index + 1);
}
return sum;
}
// this method makes it safe to execute unsafe method on multi threads
public static int sumArraySynchronized(int[] arr, int index) {
synchronized(Main.class) {
if (index < arr.length) {
sum += arr[index];
return sumArraySynchronized(arr, index + 1);
}
return sum;
}
}
public static void main(String[] args) {
System.out.println("Safe version: ");
int[] arr = {1, 1, 1};
Runnable task = () -> {
int result = sumArraySafe(arr, 0);
System.out.println(Thread.currentThread().getName() + " result: " + result);
};
Thread t1 = new Thread(task, "Thread-1");
Thread t2 = new Thread(task, "Thread-2");
Thread t3 = new Thread(task, "Thread-3");
t1.start();
t2.start();
t3.start();
try {
t1.join();
t2.join();
t3.join();
} catch (InterruptedException e) {
e.printStackTrace();
}
System.out.println("Final sum: " + sum);
}
}