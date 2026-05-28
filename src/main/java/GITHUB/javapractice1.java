package GITHUB;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class javapractice1 {
	public static void main(String[] args)
	{
	//	String s= "selenium";
		
		HashSet<Integer> str= new HashSet<>();
		HashSet<Integer> strim= new HashSet<>();
		//for( char c: s.toCharArray()) {
				/*if(!str.contains(c))
				{
				 	str.add(c);
				}
				else 
				{
					stri.add(c);
				}
		}*/
			/*if(!str.add(c))
			{
			 	stri.add(c);
			}
		}
		//	System.out.print(str);
			int [] stri= {1, 2, 3, 4, 2, 5};
			int l=0;
		//	List<Integer> m = new ArrayList<>();
			List<Integer> me = new ArrayList<>();
		//	
			for(int n: stri)
			{
				if(!str.add(n))
				{
					strim.add(n);
				}
			}
			
			System.out.print(str+ " "+strim);
		}*/
	/*	int [] arr= {1,2,4,5};
		int n=arr.length;
		int m = arr[n-1];
		int n1= arr[0];
		int sum= 0;
		
		int max=m*((m+1)/2);
		int min = n1*((n1-1)/2);
		int missingvalue = (max-min);
		for(int i=0;i<n;i++)
		{
			
			sum = sum+arr[i];
		}
		int mi =missingvalue - sum;
		System.out.print(""+missingvalue+mi+sum);
	}
		}*/
		/*int swap=0;// bubble sort we only need to check adjacent elements 
		int temp=0;
		int [] arr = {5,3,4,1,2};
		
		for(int i=0;i<arr.length;i++)
		{
			swap=0;
			for(int j=0;j<arr.length-1;j++)
				{
				
				if(arr[j]> arr[j+1])
				{
					temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
					swap++;;
					
				}
				}
			
				}
		for(int i=0;i<arr.length;i++)
		{
		if(swap==0)
		{
			System.out.print(arr[i]);
		}
		}*/
		int temp=0;
		
		int [] arr = {5,3,4,1,2};
		int n=arr.length;
		for(int i=0;i<n-1;i++)
		{
			int min=i;

			System.out.print(i);
			for(int j=0;j<n-1;j++)
			{
			if(arr[j]<arr[j+1])
			{
				min=j;
				System.out.print("\n");

				System.out.print(j);
			}
			}
			temp= arr[i];
			arr[i]=arr[i+1];
			arr[i+1] =temp;
			
			
		}
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
		
	}
}
