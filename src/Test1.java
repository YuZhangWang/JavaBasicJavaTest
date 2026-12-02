/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:35:43
 * @link: https://yuzhang.wang/
 */

public class Test1
{

    public static void main(String[] args)
    {
        int[] Array = new int[100];
        System.out.print("随机数组为：");
        for (int Index = 0; Index < Array.length; Index++)
        {
            Array[Index] = (int)(Math.random() * 1000);
            System.out.print(Array[Index] + ",");
        }
        System.out.println();
        StringBuilder PrimeBuilder = new StringBuilder();
        StringBuilder NotPrimeBuilder = new StringBuilder();
        for (int Index : Array)
        {
            if (IsPrime(Index))
            {
                PrimeBuilder.append(Index + ",");
            }
            else
            {
                NotPrimeBuilder.append(Index + ",");
            }
        }
        System.out.println("素数有：" + PrimeBuilder.toString());
        System.out.println("非素数有：" + NotPrimeBuilder.toString());
    }

    public static boolean IsPrime(int Count)
    {
        if (Count < 2)
        {
            return false;
        }
        for (int Index = 2; Index * Index <= Count; Index++)
        {
            if (Count % Index == 0)
            {
                return false;
            }
        }
        return true;
    }
}
