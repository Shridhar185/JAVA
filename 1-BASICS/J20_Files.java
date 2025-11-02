/*
==================================================================================
                           Java File Handling – Conceptual Notes
==================================================================================

1. What is File Handling?
- File handling in Java enables programs to create, read, write, and delete files.
- It allows storing data permanently (persistent storage).
- Java provides file handling through classes in the `java.io` and `java.nio.file` packages.

----------------------------------------------------------------------------------
2. File Handling Concepts
----------------------------------------------------------------------------------
- Stream: A sequence of data. Java uses streams to perform file I/O.
  ▪ Input Stream: Reads data from a source (file, keyboard, etc.)
  ▪ Output Stream: Writes data to a destination (file, screen, etc.)

- Two types of Streams:
  1. Byte Streams → Handles binary data (images, videos, audio)
     - Classes: FileInputStream, FileOutputStream
  2. Character Streams → Handles text data (characters)
     - Classes: FileReader, FileWriter, BufferedReader, BufferedWriter

----------------------------------------------------------------------------------
3. Commonly Used Classes (java.io)
----------------------------------------------------------------------------------
1. File                → Represents file or directory path.
2. FileReader          → Reads text data from a file (character by character).
3. FileWriter          → Writes text data to a file and Automatically creates the file if it doesn’t exist.
4. BufferedReader      → Reads text efficiently line by line.
5. BufferedWriter      → Writes text efficiently with buffering.
Provides buffering (temporary memory) to increase efficiency
6. FileInputStream     → Reads binary data.
7. FileOutputStream    → Writes binary data.
8. Scanner             → Reads formatted data from file.

----------------------------------------------------------------------------------
4. The File Class – Overview
----------------------------------------------------------------------------------
- Located in: java.io.File
- Represents file or directory path (not the content).

Common Constructors:
    File f1 = new File("data.txt");
    File f2 = new File("C:\\Users\\Shridhar\\Desktop\\test.txt");

Important Methods:
    createNewFile()       → Creates a new empty file.
    exists()              → Checks if file exists.
    getName()             → Returns file name.
    getAbsolutePath()     → Returns full path.
    length()              → Returns file size in bytes.
    delete()              → Deletes the file.
    mkdir() / mkdirs()    → Creates directory / nested directories.
    isFile() / isDirectory() → Checks type of path.


----------------------------------------------------------------------------------
6. Exception Handling in File Operations
----------------------------------------------------------------------------------
Common Exceptions:
    - IOException
    - FileNotFoundException

Use try-catch-finally or try-with-resources for safe handling:
    try (FileReader fr = new FileReader("data.txt")) {
        ...
    } catch (IOException e) {
        e.printStackTrace();
    }

----------------------------------------------------------------------------------
7. Directory Operations
----------------------------------------------------------------------------------
- Create directory using mkdir() or mkdirs().
- List all files using list() or listFiles().

----------------------------------------------------------------------------------
8. Best Practices
----------------------------------------------------------------------------------
✔ Always close file streams after use (or use try-with-resources).
✔ Check if file exists before reading/writing.
✔ Use BufferedReader/Writer for large files.
✔ Handle exceptions properly.
✔ Avoid overwriting important files accidentally.

==================================================================================
                              END OF CONCEPTUAL NOTES
==================================================================================
*/





























// Create a new file _______________________________________________________________________

/* 
import java.io.File;
import java.io.IOException;

public class J20_Files {
    public static void main(String[] args) {
        try {
            File file = new File("example.txt");

            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists!");
            }
            System.out.println("Absolute Path: " + file.getAbsolutePath());
            System.out.println("Readable: " + file.canRead());
            System.out.println("Writable: " + file.canWrite());
        } catch (IOException e) {
            System.out.println(" An error occurred.");
            e.printStackTrace();
        }
    }
}
 */










// Write data into a file using FileWriter _________________________________________________

/* 
import java.io.FileWriter;
import java.io.IOException;

public class J20_Files {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("example.txt");
            writer.write("Hello, this is a test file.\n");
            writer.write("File Handling in Java is easy!");
            writer.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
 */









// Example 3: Read data from a file using FileReader _______________________________________

/* 
import java.io.FileReader;
import java.io.IOException;

public class J20_Files {
    public static void main(String[] args) {
        try {
            FileReader reader = new FileReader("example.txt");
            int ch;
            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
 */











// Read file line by line using BufferedReader ___________________________________________________

/* 
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class J20_Files {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("example.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
 */














// Example 5: Write file using BufferedWriter ________________________________________________________

/* 
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class J20_Files {
    public static void main(String[] args) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("buffered.txt"))) {
            bw.write("This is line one.");
            bw.newLine();
            bw.write("This is line two using BufferedWriter.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
 */












// Copy file content (Read + Write) _____________________________________________________________

/* 
import java.io.*;
public class J20_Files {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("example.txt"));
             BufferedWriter bw = new BufferedWriter(new FileWriter("copy.txt"))) {

            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
            }
            System.out.println("File copied successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
 */








// Delete a file _________________________________________________________________________________

import java.io.File;

public class J20_Files {
    public static void main(String[] args) {
        File file = new File("copy.txt");
        if (file.delete()) {
            System.out.println("Deleted: " + file.getName());
        } else {
            System.out.println("File could not be deleted or not found.");
        }
    }
}
