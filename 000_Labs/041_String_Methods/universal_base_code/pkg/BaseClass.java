/*
 *  Author:  
 *  Date: 
*/

package pkg;
import java.util.Scanner;
import java.util.Random;

public class BaseClass {
    int example = 0;

    public BaseClass() {
    }

    public String getLastName(String fullName) {
        int lastSpaceIndex = fullName.lastIndexOf(" ");
        String lastName;

        if (lastSpaceIndex != -1) {
            lastName = fullName.substring(lastSpaceIndex + 1);
        } else {
            lastName = fullName;
        }

        return lastName;
    }
}
