package array;

import java.util.Scanner;

public class Liniar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]={21,3,4,33,45,13,4,34};
        int item=4;
        System.out.println(" enter 5 element");
        for (int i = 0; i <=arr.length ; i++) {
             if (arr[i]==item){
                 System.out.println("your item is found in index nub"+i);
             }
        }

    }
}
