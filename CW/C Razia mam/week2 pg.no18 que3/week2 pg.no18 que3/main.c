#include<stdio.h>
int main()
{
    float length_m,width_cm,height_cm;
    printf("enter values");
    scanf("%f%f%f",&length_m,&width_cm,&height_cm);
    float length_cm=length_m*100;
    float volume=length_cm*width_cm*height_cm;
    float surface_area=2*(length_cm*width_cm+width_cm*height_cm+length_cm*height_cm);
    printf("\nvolume=%f",volume);
    printf("\nsurface area=%f",surface_area);
    printf("\nlength in centimeter=%F",length_cm);
    return 0;
}
    
    
    
    
    
    


