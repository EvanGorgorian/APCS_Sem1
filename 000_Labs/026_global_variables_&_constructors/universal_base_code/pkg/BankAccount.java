/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.*;

public class BankAccount {
	// -------GLOBAL VARIABLES-------
	private String owner;
	private int accountNum;
	private int balance;
	private boolean isActive;
	private int nextAccountNum = (int) Math.random()*951+50;

	// -------CONSTRUCTORS-------
	public BankAccount(){ // Default
		owner = "unkown";
		accountNum = nextAccountNum++;
		balance = 0;
		isActive = true;
	}
	
	public BankAccount(String o){ // Owner
		owner = o;
		balance = 0;
		isActive = true;
		accountNum = nextAccountNum++;
	}
	
	public BankAccount(String o, int initialDeposit) { // Owner and deposit
		owner = o;
		balance = initialDeposit;
		isActive = true;
		accountNum = nextAccountNum++;
	}

	// -------METHODS-------

}
