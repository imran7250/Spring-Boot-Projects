package com.nt.test;

import com.nt.service.Arthematic;

public class LAMDATest {
   public static void main(String[]args) {
	  //style1....
	/*   Arthematic ar=(int a,int b)->{
		   int c=a+b;
		   return c;
	   };
	   System.out.println("sum  ::"+ar.add(10,20)); */
	   
	   
	   //style2
	/*	  Arthematic ar=(int a,int b)->{
		   return a+b;
   };
   System.out.println("sum  ::"+ar.add(10,20)); */
	   
	   //style3
	   
	/*	  Arthematic ar=(int a,int b)->a+b;
	   System.out.println("sum  ::"+ar.add(10,20)); */
  
   //  style 4
	    /*
		  Arthematic ar=( a, b)->a+b;
		   System.out.println("sum  ::"+ar.add(10,20)); */
	  
   //style 5 (parameter can be also change
		   
			  Arthematic ar=(x,y)->x+y;
			   System.out.println("sum  ::"+ar.add(10,20));
		  
		   
  
   
   }  
} 
        