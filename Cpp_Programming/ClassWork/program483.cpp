#include<iostream>
using namespace std;
template <class T >

T Display(T Arr[],int Size)
{
    int i=0;

    for(i=0 ;i < Size ;i++)
    {
        cout<<Arr[i]<<"\n";
    }
}
template <class T >
T Summation(T Arr[],int Size)
{
    int i =0;
    T sum =0;

    for(i=0 ;i < Size ;i++)
    {
        sum = sum + Arr[i];
    }
    return sum ;
}

int main ()
{
    double Brr[]= {10.2,20.4,30.6,40,50};
    int Crr[] = {10,20,30,40,50};

    Display(Brr ,5);

    cout<<Summation(Brr,5);

    
    Display(Crr ,5);

    cout<<Summation(Crr,5);

    return 0;
}