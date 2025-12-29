package java8;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Test {

	
	public static void main(String[] args) {
		
		
		
		Code c=new Code();
		c.RemoveDublicate();
		c.firstNonrepeatedchar("sakshi");
	}
	
	
	
}




class Code{
	
	
	
	
List<Integer>  Number=Arrays.asList(2,4,3,5,66,3,9,4);

public List<Integer>	RemoveDublicate()
{
List<Integer>  unique = Number.stream()
.distinct().toList();

System.out.println("remove Dublicate no " + unique);

return unique;
	
}	



public char  firstNonrepeatedchar( String s)

{
char	Str =s.chars()
	.mapToObj(c -> (char) c)
	.collect(Collectors.groupingBy(c -> c, LinkedHashMap:: new ,Collectors.counting()))
	.entrySet().stream()	
	.filter(e -> e.getValue()==1)
	.map(e-> e.getKey())
	.findFirst()
.orElse(null);
	
	System.err.println(" first non repeater cahr:"+ Str);
	
	return Str;
	
}
	
}



