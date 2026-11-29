/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.home.task_4_11_en;

/**
 *
 * @author PC
 */
public class Program 
{

    public static void main(String[] args) throws Exception
    {
        /*Percentage of participants who successfully completed the distance. 
        *The 1st part of the interval*/
        float i1 = 91.7F;
        /*Percentage of participants who successfully completed the distance. 
        *The 2nd part of the interval*/
        float i2 = 91.8F; 
        float r1 = i1 / 100; /*The 1st rational fraction*/
        float r2 = i2 / 100; /*The 2nd rational fraction*/
        boolean found = false; // Flag wich sgnals that solution is found
        int n = 0; // Number of participants of the race
        System.out.println("Between 91.7% and 91.8% of participants successfully completed the race.");
        System.out.println("What is the minimum number of participants?");
        while (!found)
        {
            /* Find the smallest integer k that is strictly 
            greater than the lower bound */
            var k = Math.floor(r1 * n) + 1;
            /* Check if this k satisfies the upper bound */
            if (k < r2 * n)
            {
                System.out.printf
                (
                    "Minimum number of participants (N):%d\r\n", 
                    n
                );
                found = true;
            }
            else
            {
                n += 1;
            }
        }
    }
}
