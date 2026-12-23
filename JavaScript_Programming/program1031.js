function CheckEven(No)
{
   if(No % 2 ==0)
   {
      return true
   }
   else
   {
      return false
   }
}
function main()
{
   let value = 10
   let bret = false

   bret = CheckEven(value)

   if(bret == true)
   {
      console.log(`${value} is even number`)
   }
   else
   {
      console.log(`${value} is odd number`)
   }
}
main()