
#include <stdio.h>

void CallByAddress(int * iPtr )
{
  (*iPtr)++;

}

int main ()

{
 int iVlaue= 11;
 CallByAddress(&iVlaue);

 printf("Value after function call :%d\n",iVlaue);

  return 0;
}
