//Java program to perform linear search in a 2D array
import java.util.*;

public class twodarray {
    public static void main(String[] args) {
      // read the number of rows and columns
      Scanner sc=new Scanner(System.in);
      int rows= sc.nextInt();
      int cols= sc.nextInt();
      int [][] numbers=new int[rows][cols];
      for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
          numbers[i][j]=sc.nextInt();

        }
      } 
      int x=sc.nextInt();
      for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
          if(numbers[i][j]==x){

          
          System.out.println("x found at location("+i+","+j+")");
        
        }
   
    }
}
}
}
