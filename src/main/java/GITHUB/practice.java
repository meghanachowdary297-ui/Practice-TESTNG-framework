package GITHUB;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

public class practice {
	
		public static void main(String[] args) {
			String s = "a1b2c3 ";
			StringBuilder sb= new StringBuilder();
			List<Character> list = new ArrayList<>();
			
			for( char c:s.toCharArray())
			{
				if(Character.isDigit(c))
				{
					list.add(c);
				}
					//sb.append(ch);
			}
			
				System.out.println(list);
				System.out.println(s);
			
				int i= list.size()-1;
				for(char c:s.toCharArray())
				{
					if(Character.isLetter(c))
					{
						sb.append(c);
						
					}else if(i>=0)
					{
						sb.append(list.get(i));
						i--;
					}
					
				}
				System.out.println(sb);
			}
		/*	String s="geeks";
		HashMap<Character,Integer> map = new HashMap<>();
		for(char c:s.toCharArray())

		{
			map.put(c,map.getOrDefault(c,0)+1);
		}
	//	Entry<character,Integer> entry= map.entrySet();
		for(Entry<Character,Integer> entry:map.entrySet())
		{
			
				System.out.println(entry.getKey()+""+entry.getValue());
		
}*/
		
		
			
	}

	


