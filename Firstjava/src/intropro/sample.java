package intropro;

public class sample {

	public static void main(String[] args) 
	{
		int $o1 = 10; int no2 = 20;
		int total = $o1 + no2;
		System.out.println(total);
        String a = "Hi";
        int b = 5;
        String c = "Good morning";
        System.out.println(a+c+b);
        int no = 5; no--; 
        System.out.println(--no);
        System.out.println(no++);
        ++no;
        System.out.println(no);
        boolean rain = false;
        System.out.println(rain);
        System.out.println(!rain);
        int no1 = 10; no2 = 20;
        System.out.println(no1 < no2);
        System.out.println(no1 > no2);
        System.out.println(no1 <= no2);
        System.out.println(no1 >= no2);
        System.out.println(no1 != no2);
        int tamil = 50, English = 85;
        if(tamil <=90 && English <=90) 
        {
        	System.out.println("Chocolate");
        }
        if(tamil <=90 || English <=90)
        {
        	System.out.println("CAKE");
        }
        int s = 2; int k = -3; 
        System.out.println(s>>1); // bitwise bitshift operator
        System.out.println(s<<1);
        System.out.println(s<<2);
        System.out.println(s>>2);
        System.out.println(~s);   // bitwise unary complement operator
        System.out.println(s&k); // bitwise & operator multiply both int binary value
        System.out.println(s|k); // bitwise OR operator add both binary value
        System.out.println(s>>>1); //unsigned right shift operator
        System.out.println(k>>>1);
        int d=10; int e=20; 
        int f=d<e? d:e;           // Ternary operator
        System.out.println(f);
        if(d>e)                   // ternary operator alternative method
        {
        	 f=d;
        }
        else if(e>d)
        {
        	 f=e;
        }
       System.out.println(f); 
       
       int g=85; int h=85;
       if(g>h)                //conditional statement decision making if statement
       {
       System.out.println(g);
       }
       else if(g<h)
              System.out.println(h);
              else
     System.out.println("same");
		int  maths=80;
		int english=90;
		if (maths>=70)
		{
			if (english>=70)      //nested if 
			{
				System.out.println("big gift");
			}
						else
						{
				System.out.println("medium gift");
						}
		}
			else
			{
				System.out.println("no gift");
			}
			
		int item =2;
		int gst = 0;
		switch(item) // switch case data type int, string, enum
		{
		case 1:
			gst=28;
			break;
		case 2:
			gst=5;
			break;
		case 3:
			gst=3;
			break;
		default:
			
			gst=1;
			break;
		}
			System.out.println(gst+"%");
			String tem = "bis";
			switch(tem)
			{
			case "car":
				gst=28;
				break;
			case "gold":
				gst=5;
				break;
			case "bis":
				gst=3;
				break;
			default:
				
				gst=1;
				break;
			}
				System.out.println(gst + "%");
         if (item==3)      // alternative method for switch case using if else
         {
        	 gst=28;
         }
         else if(item==2)
         {
        	 gst=8;
         }
         else if(item==3)
         {
        	 gst=1;
         }
		System.out.println(gst + "%");
		
		int na =0;
		int count = 5;
		if(count<=5)    // alternative way for while loop using if condition
		{
			System.out.print(na);
			count++;
		}
		if(count<=5)
		{
			System.out.print(na);
			count++;
		}
		if(count<=5)
		{
			System.out.print(na+" ");
			count++;
		}
		if(count<=5)
		{
			System.out.print(na+" ");
			count++;
		}
		if(count<=5)
		{
			System.out.println(na+" ");
			count++;
		}
		while(count<=5)   // while loop
		{
			System.out.println(na+ " p ");
			count++;
		}
		int j=4;
		int z=1;
		do
		{
			System.out.print(j+" S ");    //while- entry looping criteria
			z++;                       // do while exit looping criteria
		}while(z<=10);
		int m=3;
		for(int l=1; l<=5; l++)    // for loop statement
		{
			System.out.println(m+ " ");
		}
		int[] ma= new int[7];
		ma[0]=70;
		ma[1]=80;
		ma[2]=90;
		ma[3]=60;
		int y=0;
		int to=0;
		while(y<=6)
		{
			System.out.println(ma[y]);
			to=to+ma[y];
			y++;
		}
		System.out.println(to);
		float[] mat = {10, 114, 89, 37, 9741, 225}; // single dimensional array
		int t=0;
		int tt=0;
		while(t<=5)
		{
			System.out.println(mat[t]);
			tt=tt+ma[t];
			t++;
		}
		System.out.println(tt);
		int[] m1= {15,20,25,30}; 
		int[] m2= {18,22,26,28};
		int[] m3= {17,27,22,33};
		int[][] a1= {m1,m2,m3}; // two dimensional array
		int i1=0;
		int j1=0;
		for(j1=0;j1<=3;j1++)
		System.out.println(a1[i1][j1]);
		//System.out.println(a1[0][1]);
		//System.out.println(a1[0][2]);
		//System.out.println(a1[0][3]);
		i1++;
		for(j1=0;j1<=3;j1++)
		System.out.println(a1[i1][j1]);
		//System.out.println(a1[1][0]);
		//System.out.println(a1[1][1]);
		//System.out.println(a1[1][2]);
		//System.out.println(a1[1][3]);
		i1++;
		for(j1=0;j1<=3;j1++)
		System.out.println(a1[i1][j1]);
		//System.out.println(a1[2][0]);
		//System.out.println(a1[2][1]);
		//System.out.println(a1[2][2]);
		//System.out.println(a1[2][3]);
		for(i1=0;i1<=3;i1++)    // shortcut way to print arracy
		{
		for(j1=0;j1<=3;j1++)
		System.out.print(a1[i1][j1]+" ");
		System.out.println();
		}
			}}
