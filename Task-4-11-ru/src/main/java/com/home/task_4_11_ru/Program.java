/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.home.task_4_11_ru;
/**
 *
 * @author PC
 */
public class Program 
{
    public static void main(String[] args) throws Exception
    {
        /*Процент удачно преодолевших дистанцию участников. 
        1-я часть интервала*/
        float i1 = 91.7F;
        /*Процент удачно преодолевших дистанцию участников. 
        2-я часть интервала*/
        float i2 = 91.8F; 
        float r1 = i1 / 100; /*1-я обыкновенная дробь*/
        float r2 = i2 / 100; /*2-я обыкновенная дробь*/
        boolean found = false; // Флаг наличия решения задачи
        int n = 0; // Число участников забега
        System.out.println("В забеге удачно преодолели дистанцию (91,7%; 91,8%) участников.");
        System.out.println("Каково минимальное число участников?");
        while (!found)
        {
            /* Находим наименьшее целое k, 
            которое строго больше нижней границы */
            var k = Math.floor(r1 * n) + 1;
            /* Проверяем, удовлетворяет ли это k верхней границе */
            if (k < r2 * n)
            {
                System.out.printf
                (
                    "Минимальное число участников (N):%d\r\n", 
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
