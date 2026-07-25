#include<stdio.h>
int main()
{
    float p,r,t,si;
    printf("enter values");
    scanf("%f%f%f",&p,&r,&t);
    si=p*r*t/100;
    printf("\nsimple interest=%f",si);
    return 0;
    
}
