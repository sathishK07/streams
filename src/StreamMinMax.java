import java.util.*;

public class StreamMinMax {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(-2,4,3,-10,7);
		Integer a=list.stream().min(Integer::compare).get();
		System.out.println(a);
		
		Optional<Integer> var=list.stream().min(Comparator.reverseOrder());
		
		//System.out.println(var);
		
		if(var.isPresent()) {
			System.out.println(var.get());
		}
	}

}
