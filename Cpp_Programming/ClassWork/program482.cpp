#include<iostream>
using namespace std;

void Display(float Arr[],float Size)
{
    float i=0;

    for(i=0 ;i < Size ;i++)
    {
        cout<<Arr[i]<<"\n";
    }
}

int main ()
{
    float Brr[]= {10.2,20.4,30.6,40,50};

    Display(Brr ,5);

    return 0;
}