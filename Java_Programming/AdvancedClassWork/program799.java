import java.util.*;

class Matrix
{
    protected int Arr [][];
    protected int iRow;
    protected int iCol;

    public Matrix(int iRow, int iCol)
    {

        System.out.println("inside matrix counstocer");
        this.iRow=iRow;
        this.iCol=iCol;
        Arr= new int[iRow][iCol];
        
    }
    
  
    public void Accept()
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the elemements of the matrix :");

        for(int i =0 ;i < iRow;i++)
        {
            for(int j= 0; j< iCol;j++)
            {
                Arr[i][j]=sobj.nextInt();
            }
        }

    }

    public void Display()
    {

        
         System.out.println("Enter the elemements of the matrix are : ");

        for(int i =0 ;i < iRow;i++)
        {
            for(int j= 0; j< iCol;j++)
            {
                System.out.println(Arr[i][j] + "\t");
            }
            System.out.println();
        }
    }
}

class MatrixLB extends Matrix
{
    public MatrixLB(int iRow, int iCol)
    {
        super(iRow, iCol);
    }

    public int SummationAll()
    {
        int iSum =0;
        for(int i =0 ; i<iRow ; i++)
        {
            for(int j =0 ; j <iCol;j++)
            {
                iSum = iSum + Arr[i][j];
            }
        }
        return iSum;

    }
    public void SummationRow()
    {
        int iSum =0;
        for(int i =0 ; i<iRow ; i++)
        {
            for(int j =0 ; j <iCol;j++)
            {
                iSum = iSum + Arr[i][j];
            }
        }
       
    }

    public int maximumAll()
    {
        int iSum =0,iMax;

        iMax = Arr[0][0];
        for(int i =0 ; i<iRow ; i++)
        {
            for(int j =0 ; j <iCol;j++)
            {
                if(Arr[i][j]> iMax)
                {
                    iMax = Arr
                }
            }
        }
        return iSum;

    }
}

class program799

{
    public static void main(String A[] ) 
    {
        Scanner sobj = new Scanner(System.in);

        int iRow=0 ,iCol =0;
        int i =0 , j= 0 , iRet=0;

        System.out.println("Enter number of rows : ");
        iRow = sobj.nextInt();

        System.out.println("Enter number of colums : ");
        iCol = sobj.nextInt();

       Matrix mobj = new MatrixLB( iRow, iCol);

       mobj.Accept();
       mobj.Display();
       
       iRet = mobj.SummationAll();
       mobj.SummationRow();

       iRet= mobj.maximumAll();
       

       System.out.println(" SummationAll() of :"+iRet);

       mobj= null;
    
       System.gc();
      
    }
}