#include<stdio.h>
int main()
{
    int age;
    char Gender;
    long int mobile_number;
    float weight;
    scanf("%d%c%ld%f",&age,Gender,&mobile_number,&weight);
    printf("\nage=%d\ngender=%c\nmobile_number=%ld\nweight=%f",age,Gender,mobile_number,weight);
    return 0;
    
}

