public class RecursionKit{
   public int factorial(int n){
    
    //Base case
    // When n == 0 recursion stops and returns to one
      if(n == 0){
         return 1;
         }
          // RECURSIVE CASE:
         //The method itself calls with a negative one until n reaches 0
         
         return n * factorial(n - 1);
   
     // WITHOUT A BASE CASE:
     
     // the message would keep calling itself with similar values until with a stack Overflow error occurs 
   
   }
  
         
        
         
   public void printAscending(int n) {
       // if (n == 0) {
       //    this was not working        System.out.println("0");
       
       
       if (n > 1){
       printAscending(n - 1);
       }       
      System.out.println(n + "");
      //Without a base case the method would keep decreasing and indefinitely and then eventually it costing a stack Overflow error
   }



    public int gcd (int a, int b){
    
       int num;
       if (a < b ){
         num = a;
       }
       else{
          num = b; 
       }
     for (int i = num; i >= 1; i--){
         if (a % i == 0 && b % i == 0)
         return i; 
         }
     return 1;
   }

   public boolean isPalindrome(String s){
   
      if(s.length()<= 1){
      
         return true;
      
      }
      
      if (s.charAt(0) != s.charAt(s.length()-1)){
      
       return false;
       
      }
      // Recursive case remove the first and last character and check whether the remaining substring is a palace room 
      return isPalindrome(s.substring(1,s.length() - 1));
      
      }
     
     //       this was my first code  for the homework public void printAscending(int n){
//          if (n > 0){
//           printAscending(n - 1);
//           
//            System.out.println(n);
//          }
//       }
}





/*
public static boolean ispalindrome(String s){

  if (s == null)
    return false;
    }
    
    return ispalindromeHelp (s,0, s.length () -1) ;
    
    string a = "soup"
    
    for (int i = a.length() - 1; i >= 0; 1--){
    
    
}

if(s.chatAt(Left) ! = s.charrAt(right)) {

  
    
    */