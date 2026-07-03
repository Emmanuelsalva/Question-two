
package vu.newproject3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException
public class ResourceHandler {
   
    public void readFileSafe() {
        // The resource is opened directly inside the try parentheses ()
        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
            String line = br.readLine();
            System.out.println(line);
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
        // No explicit close() call is required! 
        // Java automatically destroys and closes 'br' safely here.
    }
}

    

