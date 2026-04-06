import java.util.Scanner;

public class LinearFunctionCalculator
{
    public double miniGraphCalc()
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter function: ");
        String inputFunction = scanner.nextLine();
        System.out.println("Please enter x value: ");
        String strFunction = "";
        for(int i = 0; i < inputFunction.length(); i++)
        {
            if(!inputFunction.substring(i,i+1).equals(" "))
            {
                strFunction += inputFunction.substring(i, i+1);
            }
        }
        double x = scanner.nextInt();
        int xIndex = strFunction.indexOf("x");
        if(xIndex == -1)
        {
            x = 0;
            xIndex = 0;
        }
        String aValueStr = strFunction.substring(0, xIndex);
        double a = 0;
        if(aValueStr.equals(""))
        {
            a = 1;
            aValueStr="0";
        }
        else if(aValueStr.equals("-"))
        {
            a = -1;
        }
        else
        {
            a = Double.parseDouble(aValueStr);

        }
        int functionLength = strFunction.length();

        int count = 0;
        for(int i = 0; i <strFunction.length(); i++)
        {
            if(strFunction.substring(i,i+1).equals("x"))
            {
                count++;
            }
        }
        if(count == 0)
        {
            return Double.parseDouble(strFunction);
        }
        if(xIndex == functionLength-1)
        {
            return(x*a);
        }
        String bValueStr = strFunction.substring(xIndex+2);
        double b = 0;
        if(bValueStr.equals(""))
        {
            b = 0;
        }
        else
        {
            b = Double.parseDouble(bValueStr);

        }
        if(strFunction.substring(xIndex+1, xIndex+2).equals("+"))
        {
            return(a*x+b);
        }
        else if(strFunction.substring(xIndex+1, xIndex+2).equals("-"))
        {
            return(a*x-b);
        }
        else if(strFunction.substring(xIndex+1, xIndex+2).equals("*"))
        {
            return(a*x*b);
        }
        else if(strFunction.substring(xIndex+1, xIndex+2).equals("/") && b !=0)
        {
            return(a*x/b);
        }
        else
        {
            return(a*x);
        }
    }
    public static void main(String[] args)
    {
        LinearFunctionCalculator compiler = new LinearFunctionCalculator();
        double result = compiler.miniGraphCalc();
        System.out.println(result);
    }
}
