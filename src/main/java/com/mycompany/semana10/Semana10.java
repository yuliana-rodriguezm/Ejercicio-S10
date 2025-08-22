package com.mycompany.semana10;
public class Semana10 {
    public static void main(String[] args) {
         int[][] m = { 
            {11, 12, 13}, 
            {14, 15, 16}, 
            {17, 18, 19} 
        }; 
        for (int i = 0; i < m.length; i++) { 
            for (int j = 0; j < m[i].length; j++) { 
                System.out.print(m[i][j] + (j == m[i].length - 1 ? "" : " ")); 
            } 
            System.out.println(); 
        }
    }
}
