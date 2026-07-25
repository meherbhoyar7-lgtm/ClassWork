#include<stdio.h>
int main()
{
    int id;
    char name[20];
    float salary;
    char gender[20];
    printf("enter values");
    scanf("%d%s%f%s",&id,name,&salary,gender);
    printf("\nemployee id =%d",id);
    printf("\nemployee name=%s",name);
    printf("\nemployee salary=%f",salary);
    printf("\nemployee gender=%s",gender);
    return 0;

    

}
