/*
13. Find the maximum of three integers

Write a C program that accepts three integers and finds the maximum of three.
Test Data :
Input the first integer: 25
Input the second integer: 35
Input the third integer: 15
Expected Output:
Maximum value of three integers: 35
*/

#include <stdio.h>

int main(void)
{
    int a, b, c, max;

    printf("Enter the first integer: ");
    scanf("%d", &a);

    printf("Enter the second integer: ");
    scanf("%d", &a);

    printf("Enter the third integer: ");
    scanf("%d", &c);

    max = a;

    if (max < b)
    {
        max = b;
    }

    if(max < c)
    {
        max = c;
    }

    printf("Maximum value of three integers: %d", max);

    return 0;
}