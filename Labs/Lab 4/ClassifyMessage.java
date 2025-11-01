/*
* ClassifyMessage.java
* Author: Alexander Winkles
* Submission Date: February 9, 2017
*
* Purpose: A Java application designed to take in a message from 
* the user and parse it into its type of alter, lat and long, and
* the message associated with it. Then it will print the results 
* nicely as well as check whether the issue is in the correct area.
* 
* Statement of Academic Honesty:
*
* The following code represents my own work. I have neither 
* received nor given inappropriate assistance. I have not copied
* or modified code from any source other than the course webpage
* or the course textbook. I recognize that any unauthorized
* assistance or plagiarism will be handled in accordance with
* the University of Georgia's Academic Honesty Policy and the
* policies of this course. I recognize that my work is based
* on an assignment created by the Department of Computer
* Science at the University of Georgia. Any publishing
* or posting of source code for this project is strictly
* prohibited unless you have written consent from the Department
* of Computer Science at the University of Georgia.
*/

import java.util.Scanner;

public class ClassifyMessage {

    // an enumeration of the possible message types
    public enum MessageCategory {
        // TODO: define the required message categories
    }

    // constants for the where the latitude and longitude must be within
    // TODO: declare the latitude and longitude bounds

    public static void main(String[] args) {

        // TODO: create a Scanner and prompt for the formatted message
        
        // reads in a message from the user and parses it by whitespace
        // TODO: read the message components (category, latitude, longitude, payload)
    
        // trims the message if needed
        // TODO: trim or otherwise normalize the payload text

        // TODO: determine the message category

        // checks what the type of message is
        // TODO: implement the category selection logic
 
        // checks if the message is in the desired area
        // TODO: evaluate whether the coordinates fall within the specified range

        // prints the results nicely
        // TODO: print the classified message information

    }
}
