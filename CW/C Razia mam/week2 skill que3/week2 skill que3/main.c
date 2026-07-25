#include<stdio.h>
int main()
{
    float length_m;
    float width_cm;
    float height_cm;
    printf("enter the length of therod in meter:");
    scanf("%f",&length_m);
    printf("enter the widthof the rod in centimeter:");
    scanf("%f",&width_cm);
    printf("enter the height of the rod in centimeter:");
    scanf("%f",&height_cm);
    float length_cm=length_m*100;
    float volume=length_cm*width_cm*height_cm;
    float surface_area=2*(length_cm*width_cm+length_cm*height_cm+width_cm*height_cm);
    printf("\nlength in centimeter=%.2f",length_cm);
    printf("\nvolume=%.2f cubic centimeters=",volume);
    printf("\nsurfacearea=%.2f square centimeter",surface_area);
    return 0;
    
}
