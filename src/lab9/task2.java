package lab9;

import java.io.File;

class task2 {
static String[] excludedTypes = {".txt"};
public static long traverseFolder(File folder) {
long total = 0;
if (folder == null || !folder.exists()) return 0;
File[] files = folder.listFiles();
if (files != null) {
for (File f : files) {
total += processFile(f);
}
}
return total;
}
public static long processFile(File f) {
if (f.isFile()) {
String name = f.getName().toLowerCase();
for (String ext : excludedTypes) {
if (name.endsWith(ext)) return 0;
}
return f.length();
} else if (f.isDirectory()) {
return traverseFolder(f);
}
return 0;
}
public static String formatSize(long bytes) {
if (bytes < 1024) {
return bytes + " B";
} else if (bytes < 1024 * 1024) {
return String.format("%.2f KB", bytes / 1024.0);
} else {
return String.format("%.2f MB", bytes / (1024.0 * 1024.0));
}
}
public static void main(String[] args) {
File folder = new File("C:\\Users\\D E L L\\testlab09");
long byteSize = traverseFolder(folder);
System.out.println("The size is " + formatSize(byteSize));
}
}