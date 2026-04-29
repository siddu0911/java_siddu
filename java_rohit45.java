package java_hardik33;

import java.util.Scanner;

public class java_rohit45 {

	public static void main(String[] args) {
//		// single dimensional array
//		int ar[]=new int [5];
//		ar[0]=10;
//		ar[1]=20;
//		ar[2]=30;
//		ar[3]=40;
//		ar[4]=50;
//		System.out.println(ar[0]);
//		System.out.println(ar[1]);
//		System.out.println(ar[2]);
//		System.out.println(ar[3]);
//		System.out.println(ar[4]);
//		System.out.println(ar.length);
//		for(int i=0;i<ar.length;i++) {
//			System.out.println(ar[i]);
//		}
//// array created by c method
//	int ar1[]= {2,3,4,56,24,5,67};
//	System.out.println(ar1.length);
//	for(int i=0;i<ar1.length;i++) {
//		System.out.println(ar1[i]);
//	}
	//input methods 
	int ar2[]=new int [5];
	Scanner scan =new Scanner(System.in);
	for(int i =0;i<ar2.length;i++) {
		System.out.println("enter the "+i+" index data:");
		ar2[i]=scan.nextInt();
	}
	for(int i =0;i<ar2.length;i++) {
		System.out.println(ar2[i]);
	}
	}

}
