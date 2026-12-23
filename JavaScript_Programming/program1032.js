function CheckEven(No)
{
  return (No % 2 ==0)
}
function main()
{
   let value = 11
   let bret = false

   bret = CheckEven(value)

   if(bret)
   {
      console.log(`${value} is even number`)
   }
   else
   {
      console.log(`${value} is odd number`)
   }
}
main()