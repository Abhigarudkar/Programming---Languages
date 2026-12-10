import java.util.*;

class Matrix
{
    private int Arr [][];
    private int iRow;
    private int iCol;

    public Matrix(int iRow, int iCol)
    {

        System.out.println("inside matrix counstocer");
        this.iRow=iRow;
        this.iCol=iCol;

    }
    
    protected void finalize()
    {
        System.out.println("inside finalize methode");
        this.Arr = null;
        System.gc();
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
class program793


{
    public static void main(String A[] ) 
    {
        Scanner sobj = new Scanner(System.in);

        int iRow=0 ,iCol =0;
        int i =0 , j= 0;

        System.out.println("Enter number of rows : ");
        iRow = sobj.nextInt();

        System.out.println("Enter number of colums : ");
        iCol = sobj.nextInt();

       Matrix mobj = new Matrix( iRow, iCol);

       mobj.Accept();
       mobj.Display();

       mobj= null;
    
       System.gc();
       /*
        

             */
    }
}/*

import java.util.*;

class Matrix
{
    private int Arr [][];
    private int iRow;
    private int iCol;

    public Matrix(int iRow, int iCol)
    {

        System.out.println("inside matrix counstocer");
        this.iRow=iRow;
        this.iCol=iCol;
        Arr= new int[iRow][iCol];
        
    }
    
    protected void finalize()
    {
        System.out.println("inside finalize methode");
        this.Arr = null;
        System.gc();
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
}

class program794

{
    public static void main(String A[] ) 
    {
        Scanner sobj = new Scanner(System.in);

        int iRow=0 ,iCol =0;
        int i =0 , j= 0;

        System.out.println("Enter number of rows : ");
        iRow = sobj.nextInt();

        System.out.println("Enter number of colums : ");
        iCol = sobj.nextInt();

       Matrix mobj = new Matrix( iRow, iCol);

       mobj.Accept();
       mobj.Display();

       mobj= null;
    
       System.gc();
      
    }
}
*/