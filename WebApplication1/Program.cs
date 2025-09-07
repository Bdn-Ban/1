using System;
using System.Threading;
class А
{
    static void a1()
    {
        int a = 3, b = 4;
        Console.WriteLine($"c={a*a+b*b}");
    }

    static void a2()
    {
        int t = 100;
        for (int i = 0; i < 10; i++)
        {
            t--;
        }
        Console.WriteLine($"t={t}");
    }

    static void Main()
    {
        Thread t1 = new Thread(new ThreadStart(a1));
        Thread t2 = new Thread(new ThreadStart(a2));
        t1.Start();
        t2.Start();
    }
}
