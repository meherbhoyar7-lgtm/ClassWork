#include<stdio.h>
int main()
{
    int a,b,sum,sub,mul,quo,rem;
    printf("enter values");
    scanf("%d%d",&a,&b);
    sum=a+b;
    sub=a-b;
    mul=a*b;
    quo=a/b;
    rem=a%b;
    printf("\nsum=%d",sum);
    printf("\nsub=%d",sub);
    printf("\nmul=%d",mul);
    printf("\nquo=%d",quo);
    printf("\nrem=%d",rem);
    return 0;
    
           
}
