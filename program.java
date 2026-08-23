//1.create an array and print cube of each index value and copy  element another array 

// import java.util.*;
// public class program {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++)
//             arr[i] = sc.nextInt();   
//         int a[] = new int[n];
//         for(int i=0;i<n;i++){
//             a[i] = arr[i]*arr[i]*arr[i];
//         }
//         for(int i=0;i<n;i++){
//             System.out.print(a[i]+" ");
//     }
//     sc.close();
// }
// }    

//2. swaping elements in an array

// import java.util.Scanner;
// public class first {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++)
//             arr[i] = sc.nextInt();         
//         int temp = 0;
//         for(int i=0;i<n-1;i=i+2){
//            temp = arr[i];  
//            arr[i] = arr[i+1];
//            arr[i+1] = temp;
//         }
//         for(int i=0;i<n;i++){
//             System.out.print(arr[i]+" ");
//         }
//         sc.close();
//     }
// }    

//3.insertion at the end and beginning

// import java.util.*;
// public class program {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a[] = new int [10];
//         int n = sc.nextInt();
//         for(int i = 0;i<n;i++){
//             a[i] = sc.nextInt();
//         }
//         int newelement = sc.nextInt();
//         if(n<a.length){
//             a[n] = newelement;
//             n++;
//             System.out.print("Updated array elements: ");
//             for (int i = 0; i < n; i++) {
//                 System.out.print(a[i] + " ");
//             }
//             System.out.println();
//         }else{
//             System.out.println("no space");
//         }
//         if(n<a.length){
//             for(int i = n ;i>0; i--){
//                 a[i] = a[i-1];
//             }
//             a[0] = newelement;
            
//             System.out.println("array after insertion");
//             for(int i = 0;i<n;i++){
//                 System.out.print(a[i] +" ");
//             }
//         }else{
//             System.out.println("no space");
            
//         }

//     }
    
// }

//4.insertion at the end

// import java.utmil.*;
// public class program {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a[] = new int [10];
//         int n = sc.nextInt();
//         for(int i = 0;i<n;i++){
//             a[i] = sc.nextInt();
//         }
//         int newelement = sc.nextInt();
//         if(n<a.length){
//             a[n] = newelement;
//             n++;
//             System.out.print("Updated array elements: ");
//             for (int i = 0; i < n; i++) {
//                 System.out.print(a[i] + " ");
//             }
//             System.out.println();
//         }else{
//             System.out.println("no space");
//         }

//     }
    
// }

//5.insertion at beginning

// import java.util.*;

// public class program { 
//     public static void main(String args[]) { 
//         Scanner sc = new Scanner(System.in); 
//         int a[] = new int[10]; 
//         int n = sc.nextInt(); 
//         for(int i = 0; i < n; i++) { 
//             a[i] = sc.nextInt(); 
//         } 
//         int newElement = sc.nextInt(); 
//         if(n < a.length) { 
//             for(int i = n; i > 0; i--) {
//                 a[i] = a[i - 1];
//             }
//             a[0] = newElement; 
//             n++; 
//             System.out.println("Array after insertion:");
//             for(int i = 0; i < n; i++) {
//                 System.out.print(a[i] + " ");
//             }
//         } else { 
//             System.out.println("No space"); 
//         } 
//     } 
// }

//6.insertion at specific key

// import java.util.*;
// public class program{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in); 
//         int a[] = new int[10];
//         int n = sc.nextInt();
//         for(int i = 0;i<n; i++){
//             a[i] = sc.nextInt();
//         }
//         int newelement = sc.nextInt();
//         int specifici = sc.nextInt();
//         if(n<a.length){
//             for(int i = n;i>specifici;i--){
//                 a[i] = a[i-1];
//             }
//             a[specifici] = newelement;
//             n++;
//             System.out.println("array is");
//             for(int i = 0;i<n;i++){
//                 System.out.print(a[i]+" ");
//             }
//         }else{
//             System.out.println("no space");
//         }

//     }
// }


                    //    Deletion
//7.at the end

// import java.util.*;
//  public class program{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a[] = new int[10];
//         int n = sc.nextInt();
//         for(int i = 0;i<n;i++){
//             a[i] = sc.nextInt();
//         }
//         if (n > 0) {
//             n--; 
//          System.out.println("Last element deleted successfully.");
//         } else {
//             System.out.println("Array is empty. Deletion not possible.");
//         }
//         System.out.print("Array after deletion: ");
//         for (int i = 0; i < n; i++) {
//             System.out.print(a[i] + " ");
//         }

//     }
    
// }                 

//8.at the beginning

// import java.util.*;
//  public class program{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a[] = new int[10];
//         int n = sc.nextInt();
//         for(int i = 0;i<n;i++){
//             a[i] = sc.nextInt();
//         }
//         if (n > 0) {
//             for (int i = 0; i < n - 1; i++) {
//                 a[i] = a[i + 1];
//             }
//             n--; 
//          System.out.println("first element deleted successfully.");
//         } else {
//             System.out.println("Array is empty. Deletion not possible.");
//         }
//         System.out.print("Array after deletion: ");
//         for (int i = 0; i < n; i++) {
//             System.out.print(a[i] + " ");
//         }

//     }
    
// }                 

//9.at the specific key

// import java.util.*;
// public class program{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a[]= new int[10];
//         int n = sc.nextInt();
//         for(int i=0;i<n;i++){
//             a[i]= sc.nextInt();
//         }
//         int specifici = sc.nextInt();
//         if(n>0){
//             for(int i=n;i>specifici;i--){
//                 a[i]=a[i+1];
//             }
//             n--;
//             System.out.println("specific key deleted");
//         }else{
//             System.out.println("element not found");
//         }
//         for(int i =0;i<n;i++){
//             System.out.print(a[i]+" ");
//         }
//     }
// }

//10. Move all zeros to the end

// import java.util.*;
// public class program{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a[] = new int[10];
//         int n = sc.nextInt();
//         for(int i = 0;i<n;i++){
//             a[i]= sc.nextInt();
//         }
//         int index = 0;
//             for(int i =0;i<n;i++){
//                 if (a[i] != 0) {
//                int temp = a[i];
//                 a[i] = a[index];
//                 a[index] = temp;
//                 index++;
//             }
//         }
//         for(int i =0;i<n;i++){
//             System.out.print(a[i]+" ");
//         }
//     }
// }



//11. program for first occurence

// public class program {
//     public static void main(String args[]){
//         int a[] = {1,2,2,3,3,3,4,4,5};
//         int n=a.length;
//         int mid=n/2;
//         int m = 3;
//         if(a[mid]== m){
//             System.out.println(mid);
//         }
//         else if(a[mid]<m){
//             for(int i=mid+1;i<n;i++){
//                 if(a[i]== m){
//                     System.out.println(i);
//                     break;
//                 }
//             }
//         }
//         else 
//             for(int i=0; i<mid; i++){
//             if(a[i]==m){
//                 System.out.println(i);
//                 break;
//             }
//         }   
//     }
// }

//12. program for last occurence

// public class program{
//     public static void main(String args[]){
//         int a[]={1,2,2,3,3,3,4,4,5,5};
//         int n = a.length;
//         int m = 3;
//         int l = -1;
//         for (int i = 0; i < a.length; i++) {
//             if (a[i] == m) {
//                 m = i; 
//             }
//         }
//         if (m != -1) {
//             System.out.println(m);
//         } else {
//             System.out.println("Element not found.");
//         }
//     }
//  }

//13.Search index position

// import java.util.*;
// public class program{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int a[] = new int[n];
//         for(int i=0;i<n;i++){
//             a[i]= sc.nextInt();
//         }
//         int target = sc.nextInt();
//         boolean found = false;
//         for(int i=0;i<=n;i++){
//             if(a[i]==target){
//                 System.out.println("target index found:"+i);
//                 found = true;
//                 break;
//             }
//         }
//         if (!found) {
//             System.out.println("element not found");
//         }
//     }
// }

//14.user input of 2d array.

// import java.util.*;
// public class program{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int m = sc.nextInt();
//         int n = sc.nextInt();
//         int a[][] = new int[m][n];
//         for(int i = 0;i<m;i++){
//             for(int j =0;j<n;j++){
//                 a[i][j] = sc.nextInt();
//             }
//         }
//         System.out.println("\n");
//         for(int i =0;i<m;i++){
//             for(int j=0;j<n;j++){
//                 System.out.print(a[i][j]+ " ");
//             }
//         }
//         System.out.println("\n");
//         for(int i =0;i<m;i++){
//             for(int j=0;j<n;j++){
//                 System.out.print(a[j][i] +" ");
//             }
//         }
//         System.out.println();
//     }
// }

//15.sum of all elements

// import java.util.*;
// public class program{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int m = sc.nextInt();
//         int n = sc.nextInt();
//         int a[][] = new int[m][n];
//         for(int i = 0;i<m;i++){
//             for(int j =0;j<n;j++){
//                 a[i][j] = sc.nextInt();           
//             }
//         }
//         int sum = 0;
//         System.out.println("\n");
//          for(int i =0;i<m;i++){
//             for(int j=0;j<n;j++){
//             sum += a[i][j];
//             }
//         }
//         System.out.print(sum);
//     }

// }

//16.sum of each row

// import java.util.*;
// public class program{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int m = sc.nextInt();
//         int n = sc.nextInt();
//         int a[][]= new int[m][n];
//         for(int i =0;i<m;i++){
//             for(int j=0;j<n;j++){
//                 a[i][j]=sc.nextInt();
//             }
//         }
//         int sum1 =0;
//         int sum2 =0;
//         int sum3=0;
//         for(int i =0;i<m;i++){
//             for(int j =0;j<n;j++){
//                 if(j==0){
//                     sum1 += a[i][j];
//                 }else if(j==1){
//                     sum2 += a[i][j];
//                 }else if(j==2){
//                     sum3 += a[i][j];
//                 }
//             }
//         }
//         System.out.println(sum1);
//         System.out.println(sum2);
//         System.out.println(sum3);
//     }
// }

//17.Write a program to calculate the sum of the primary diagonal and secondary diagonal of a matrix,
//  compare them, and display the larger sum.

// import java.util.*;
// public class program{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int m = sc.nextInt();
//         int n = sc.nextInt();
//         int a[][]= new int[m][n];
//         for(int i =0;i<m;i++){
//             for(int j=0;j<n;j++){
//                 a[i][j]=sc.nextInt();
//             }
//         }
//         int sum1 = 0;
//         int sum2 = 0;
//         for(int i =0;i<m;i++){
//             for(int j=0;j<n;j++){
//                 if(i==j){
//                     sum1 += a[i][j];
//                 }else if (i+j == n-1){
//                     sum2 += a[i][j];
//                 }
//             }
//         }
//         System.out.println(sum1);
//         System.out.println(sum2);
//         if(sum1<sum2){
//             System.out.println("sum2 is greater");
//         }else{
//             System.out.println("sum1 is greater");
//         }
//     }
// }

//18. Write a program to search for a given element in a matrix using Linear Search.

// import java.util.*;
// public class program{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int m = sc.nextInt();
//         int n = sc.nextInt();
//         int a[][]= new int[m][n];
//         for(int i =0;i<m;i++){
//             for(int j=0;j<n;j++){
//                 a[i][j]=sc.nextInt();
//             }
//         }
//         int target = sc.nextInt();
//         boolean found = false;
//         for(int i=0;i<m;i++){
//             for(int j=0;j<n;j++){
//                 if(a[i][j]==target){
//                     System.out.print("element found at index:"+i+","+j);
//                     found = true;
//                 }
//             }
//         }        
//         if(!found){
//                     System.out.println("element not found");
//         }
//     }
// }

//19.Write a program to find and display the transpose of a given matrix

// import java.util.*;
// public class program{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int m = sc.nextInt();
//         int n = sc.nextInt();
//         int a[][]= new int[m][n];
//         for(int i =0;i<m;i++){
//             for(int j=0;j<n;j++){
//                 a[i][j]=sc.nextInt();
//             }
//         }
//         for(int j=0;j<m;j++){
//             for(int i=0;i<n;i++){
//                 System.out.print(a[i][j]);
//             }
//         }
//     }
// }

// sorting
//20.bubble sort

// import java.util.*;
// public class program {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int a[] = new int[n];
        
//         for (int i = 0; i < n; i++) {
//             a[i] = sc.nextInt();
//         }
//         for (int i = 0; i < n - 1; i++) {
//             for (int j = 0; j < n - i - 1; j++) {
//                 if (a[j] > a[j + 1]) {
//                     // Swap a[j] and a[j+1]
//                     int temp = a[j];
//                     a[j] = a[j + 1];
//                     a[j + 1] = temp;
//                 }
//             }
//         }
//         for (int i = 0; i < n; i++) {
//             System.out.print(a[i] + " ");
//         }
//         sc.close();
//     }
// }

//21.selection sort

// import java.util.*;
// public class program {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int a[] = new int[n];
        
//         for (int i = 0; i < n; i++) {
//             a[i] = sc.nextInt();
//         }
//         for (int i = 0; i < n - 1; i++) {
//             int min_idx = i;
//             for (int j = i + 1; j < n; j++) {
//                 if (a[j] < a[min_idx]) {
//                     min_idx = j;
//                 }
//             }
//             int temp = a[min_idx];
//             a[min_idx] = a[i];
//             a[i] = temp;
//         }
//         for (int i = 0; i < n; i++) {
//             System.out.print(a[i] + " ");
//         }
//         sc.close();
//     }
// }


//22.insertion sort

// import java.util.*;
// public class program {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int a[] = new int[n];
//         for(int i=0;i<n;i++){
//             a[i]= sc.nextInt();
//         }
//         for(int i=0;i<n;i++){
//             int key = a[i];
//             int j= i-1;
//             while(j>=0 && a[j]>key){
//                 a[j+1]= a[j];
//                 j--;
//             }
//             a[j+1]=key;
//         }
//         for(int i = 0; i < n; i++){
//         System.out.print(a[i]+"");
//         }
//         sc.close();
//     }
// } 

// string implementation
//23.take user input char array,print it and its size
//count vovel and consonent
// import java.util.*;
// public class program{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         sc.nextLine();
//         char ca[] = new char[n];
//         String input = sc.nextLine();
//         for (int i = 0; i < n && i < input.length(); i++) {
//             ca[i] = input.charAt(i);
//         }
//         System.out.println(Arrays.toString(ca));
//     }
// }