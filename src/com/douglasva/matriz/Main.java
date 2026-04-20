package com.douglasva.matriz;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number, it will be the number of rows and columns of the matrix: ");

        int n = sc.nextInt();
        int [][] matrix = new int[n][n];

        for(int l = 0; l < n; l++) {
            for(int c = 0; c < n; c++) {
                matrix[l][c] = sc.nextInt();
            }
        }

        System.out.println("\nMain diagonal: ");
        for(int i = 0; i < n; i++) {
            System.out.print(matrix[i][i] + " ");
        }

        int negativeCount = 0;
        for(int l = 0; l < n; l++) {
            for(int c = 0; c < n; c++) {
                if(matrix[l][c] < 0) {
                    negativeCount++;
                }
            }
        }

        System.out.println("\nNegatives numbers: " + negativeCount);

        sc.close();

    }

}