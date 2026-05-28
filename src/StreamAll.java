import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAll {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(4,3,5,7,8);
		
		List<Integer> res1=list.stream().map(x->x*x).toList();
//		for(Integer num:res1) {
//			System.out.println(num);
//		}
		System.out.println(res1);
		
		List<Integer> res2=list.stream().filter(x->x%2==0).collect(Collectors.toList());
		System.out.println(res2);
		
		int res3=list.stream().filter(x->x%2==0).reduce(0,(sum,i)->sum+i);
		System.out.println(res3);
		
		List<Integer> res4=list.stream().sorted().collect(Collectors.toList());
		System.out.println(res4);
	}

}
