#include<stdio.h>
int main(void)
{
    int pcode;
    char pname[20];
    float pprice;
    unsigned int stock;
    char perishable[20];
    printf("enter code");
    printf("enter name");
    printf("enter price");
    printf("enter stock");
    printf("enter perishable");
    scanf("%d%c%f%u%s",&pcode,pname,&pprice,&stock,perishable);
    printf("\nproduct code=%d",pcode);
    printf("\nproduct name=%s",pname);
    printf("\nproduct price=%f",pprice);
    printf("\nproduct stock=%u",stock);
    printf("\nproduct perishable=%s",perishable);
    return 0;
    
}
