/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package IfStatementLab;
import java.util.Scanner;
/**
 *
 * @author Student
 */
public class IfStatementLab {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        
        System.out.println("ENTER YOUR AGE");
        
        int Age=input.nextInt();
        
        
        if (Age<13){
            System.out.println("You are a child");
        }
        else if (Age>=13 && Age<=19 ){
            System.out.println("You are a teenager");
        }
        
        else{ System.out.println("You are an adult");
    
            
        }
        
        {
         
            
            
            
            
            System.out.println("");
         System.out.println("Problem 2");
         
         
        Scanner input2= new Scanner(System.in);
        
        System.out.println("What is today's weather?");
        
        double Celsius=input2.nextInt();
        
        if(Celsius < 0){
            System.out.println("Freezing point");
                  }
        else if (Celsius > 0 && Celsius <25){
             System.out.println("Normal weather");
        }
        else {
            System.out.println("Hot weather");
        }
    }
        Scanner input3=new Scanner(System.in);
       
        
        
        
        System.out.println("");
        System.out.println("Problem 3");
        
        System.out.println("Your grade");
        
        int Grade= input3.nextInt();
        
        if( Grade > 90){
            System.out.println("GREAT JBOB!!");
        }
        
        else if( Grade >=75 && Grade <= 89 ){
            System.out.println("GOOD");  
         }
        else{
            System.out.println(" YOU'RE SO DAURMB");
        }
        
         Scanner input4= new Scanner(System.in);
        System.out.println("");
        System.out.println("Problem 4");
        System.out.println("CIRCLE CALCULATOR");
      
        double r= input4.nextInt();  
        
        double area= Math.PI* Math.pow(r, 2);
        System.out.println(area);
        
        System.out.println("");
        
        double circumference= 2*Math.PI*r;
        System.out.println(circumference);
        
        if (r<=0){
            System.out.println("INVALID RADIUS");
        }
        
        
        Scanner input5= new Scanner(System.in);
        System.out.println("");
        System.out.println("Problem 5");
        System.out.println("Even or odd");
     
        
        int number= input5.nextInt();
      
      if (number %2 == 0)
            System.out.println(number + " is Even");  
      
      else {
          System.out.println(number + " is Odd");
      }
      
    }
    
}
