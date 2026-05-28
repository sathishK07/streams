import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StramMap1 {
	public static void main(String[] args) {
		List <Integer> nums=Arrays.asList(2,3,4,5,7);
		//nums.stream().map(x->x*x).forEach(y->System.out.println(y));
		List <Integer> numsquare=  nums.stream().map(x->x*x).collect(Collectors.toList());
		for(Integer num:numsquare) {
			System.out.println(num);
			
			
		}
	
		
	}

}
 