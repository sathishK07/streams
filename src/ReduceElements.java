import java.util.*;

public class ReduceElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> numbers=Arrays.asList(2,4,5,3,6,1);
		Optional<Integer> max=numbers.stream().reduce((a, b)->a>b?a:b);
		System.out.println("the maximum value=");
		max.ifPresent(System.out::println);
		numbers.stream().filter(a->a%2==0).reduce(0,(i,ans)->ans+i);
		
		List<String> names=Arrays.asList("sathish","radhi","Gnanitha","Sampritha");
		Optional<String> addLastName=names.stream().reduce((firstname,lastname)->firstname+"-"+lastname);
		if(addLastName.isPresent()) {
			System.out.println(addLastName.get());
		}

	}

}
