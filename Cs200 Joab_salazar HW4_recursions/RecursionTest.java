public class  RecursionTest {

public static void main(String[] args) {

//Create an object of the recursive kit class
   RecursionKit gcd = new RecursionKit();
   //Tests gcd method with 10 and 20 except output 10
   System.out.println(gcd.gcd(10,20));
   
   System.out.println("Is 'racecar' a palindrome?	"	+	gcd.isPalindrome("racecar"));
   // expected output 120
   System.out.println("Factorial	of	5:	"	+	gcd.factorial(5));
   //Print ascending with four expected output 1 2 3 4 on a each newline
   gcd.printAscending(4);


   }
}
 
  
 
 
 
     
 //   System.out.println("factorial of 5:" + fact.factorial(5));
//* 
   // fact.printAscending(4);
    
     //System.outprintln(); 

    
  //  System.out.println("gcd of 48 and 18:" + fact.gcd (48 , 18) );
    
   // System.out.println("Is	'racecar'a	palindrome?	"	+ fact.isPalindrome("racecar")) 
