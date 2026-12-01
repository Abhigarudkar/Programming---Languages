
#include <stdio.h>

void CallByValue(int iNo)
{
  iNo++;

}

int main ()

{
 int iVlaue= 11;
 CallByValue(iVlaue);

 printf("Value after function call :%d\n",iVlaue);

  return 0;
}
