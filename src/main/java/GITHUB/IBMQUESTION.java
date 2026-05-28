package GITHUB;

import java.util.Arrays;
import java.util.List;

public class IBMQUESTION {
	public static void main(String[] args)
	{
		List <String> weeklog = Arrays.asList("YYY" , "YNY","YYY","YNY","YYY","YYY","YNY","YYY");
		Calaculatestreak(weeklog);
		}

	private static void Calaculatestreak(List<String> weeklog) {
		
		// TODO Auto-generated method stub
		int currentstrak=0;
		int maxstrak=0;
		for(String week:weeklog)
		{
			if(!week.contains("N"))
			{
				//System.out.print(weeklog+" "+currentstrak);
				currentstrak= currentstrak+1;
				maxstrak= Math.max(currentstrak, maxstrak);
				
				
			}else
			{
				currentstrak=0;
			}
		}
		System.out.print(weeklog+" "+currentstrak+" "+maxstrak );
		
	}
}


