import java.util.*;

public class recursions{
    public static void main(String[] args){
     Scanner input = new Scanner(System.in);
     System.out.println("Enter a number: ");
     int n = input.nextInt();
     printrevnumbers(n);
     printnumbers(n);
     printsumasc(1,3,0);
     printsumdesc(5,1,0);
     System.out.println(factorial(n));
     int a =0;
     int b = 1;
     int sum = a+b;
     System.out.println(a);
     System.out.println(b);
     fibanocci(n-2,a,b);
     //power
     System.out.println("Enter number and power: ");
     int x = input.nextInt();
     int y = input.nextInt();
     int ans = power(x,y);
     System.out.println("The answer is : " + ans);
     //using logn
     System.out.println("Enter number and power : ");
     int c = input.nextInt();
     int d = input.nextInt();
     int answer = calpower(c,d);
     System.out.println("The answer is : " + answer);

    }
//method to print numbers
public static void printrevnumbers(int n){
  if(n==0){
    return;
}
else{

    System.out.println(n);
    printrevnumbers(n-1);   
}
}
//method to print numbers
public static void printnumbers(int n){
 if(n==10){
    return;
 }
 else{

    System.out.println(n);
    printnumbers(n+1);
 }
}
//method to print sum of n numbers ascending order
public static void printsumasc(int i,int n,int sum){
 if(i==n){
    System.out.println(sum+=i);
    return;
 }
 else{
    sum+=i;
    printsumasc(i+1,n,sum);
}
}
//method to print sum of n numbers descending order
public static void printsumdesc(int i,int n,int sum){
    if(i==n){
        System.out.println(sum+=i);
        return;
    }
    else{
        sum+=i;
        printsumdesc(i-1, n, sum);
    }
}
public static int factorial(int n) {
    if (n == 0 || n == 1) {
        return 1;
    } else {
        return n * factorial(n - 1);  
    }
}
//fibanocci through recursions
public static void fibanocci(int n,int a,int b){
if(n ==0){
    return;}
else{
     int sum = a + b;
     System.out.println(sum);
     fibanocci(n-1, b, sum);}
}
//print power(stack height = n)
public static int power(int x,int y){
    if(y==0){
        return 1;
    }
    if(x==0){
        return 0;
    }
    else{
        int powerl = power(x,y-1);
        int powerf = x *powerl;
        return powerf;
    }
}
//print power(stack height = logn)
public static int calpower(int x,int y){
    if(y==0){
        return 1;
    }
    if(x==0){
        return 0;
    }
    
    if(y%2==0){
            return calpower(x,y/2) * calpower(x, y/2);
        }
    else{
            return calpower(x,y/2) * calpower(x, y/2) * x;
        }

}
}

