package com.index;

import java.util.Scanner;

public class Ass8_pro1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number of rows in matrix1: ");
		int r1 = sc.nextInt();
		
		System.out.println("Enter number of columns in matrix1: ");
		int c1 = sc.nextInt();
		
		int[][] matrix1 = new int[r1][c1];
		
		System.out.println("Enter the elements of the matrix1: ");
		for(int i=0;i<r1;i++)
			for(int j=0;j<c1;j++) {
				matrix1[i][j] = sc.nextInt();
			}
		
		System.out.println("Enter number of rows in matrix2: ");
		int r2 = sc.nextInt();
		
		System.out.println("Enter number of columns in matrix2: ");
		int c2 = sc.nextInt();
		
		int[][] matrix2 = new int[r2][c2];
		
		System.out.println("Enter the elements of matrix2: ");
		for(int i=0;i<r2;i++)
			for(int j=0;j<c2;j++) {
				matrix2[i][j] = sc.nextInt();
			}
		
		if(r1!=r2||c1!=c2) {
			System.out.println("Matrix are not equal");
			return;
		}
		
		boolean equal = true;
		
		for(int i=0;i<r1;i++)
			for(int j=0;j<c1;j++) {
				if(matrix1[i][j]!=matrix2[i][j]) {
					equal = false;
					break;
				}
			
		if(!equal) {
			break;
		}
			}
		if(equal) {
			System.out.println("The matrix is equal");
	}else {
		System.out.println("The matrix is not equal");
	}

}
}
