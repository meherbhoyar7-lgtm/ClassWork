#include<stdio.h>
int main()
{
    float transaction_amt;
    int transacted_amt;
    double tax;
    scanf("%f",&transaction_amt);
    transacted_amt=(int)transaction_amt;
    tax=transaction_amt*0.18;
    printf("\n transaction amount=%f",transaction_amt);
    printf("\n transacted amount=%d",transacted_amt);
    printf("\n tax=%.10lf",tax);
    return 0;
}



