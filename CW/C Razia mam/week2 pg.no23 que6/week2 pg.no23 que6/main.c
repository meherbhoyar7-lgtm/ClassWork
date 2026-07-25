//
//  main.c
//  week2 pg.no23 que6
//
//  Created by Meher Bhoyar on 22/08/25.
//

#include <stdio.h>
int main()
{
    float ms,mms,volume,moles,molarity;
    printf("enter values");
    scanf("%f%f%F",&ms,&mms,&volume);
    moles=ms/mms;
    printf("\nmoles=%F",moles);
    molarity=moles/volume;
    printf("\nmolarity=%f",molarity);
    
    
    
    
    return 0;
}
