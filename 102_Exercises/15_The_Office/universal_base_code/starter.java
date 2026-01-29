/*
 *	Author:
 *  Date:
 * 	Collaborator(s):
*/
import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Employee michael = new Employee();
		michael.employeeToString();
		
		Employee dwight = new Employee(1987,"Dwight", "Schrute", 4416.66);
		dwight.employeeToString();
		
		Employee jim = new Employee(2474, "Jim", "Halpert", 4416.66);
		jim.employeeToString();
		
		Employee pam = new Employee(2011, "Pam", "Beesly", 2250);
		pam.employeeToString();
		
		Employee eugene = new Employee(6741, "Euegene", "Park", 0.01);
		eugene.employeeToString();
		
		dwight.raiseSalary(90);
		dwight.getAnnualSalary();
		dwight.employeeToString();
		
		jim.raiseSalary(90);
		jim.getAnnualSalary();
		jim.employeeToString();
		
		pam.raiseSalary(60);
		pam.getAnnualSalary();
		pam.employeeToString();
		
		eugene.raiseSalary(100);
		eugene.getAnnualSalary();
		eugene.employeeToString();
		
		
		
		
		
		
		
		
		
		
		
	}
}
