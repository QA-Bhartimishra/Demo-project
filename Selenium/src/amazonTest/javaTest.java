package amazonTest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class javaTest {
	private String name;
    private int age;
	public static void main(String[] args) throws ArithmeticException{
		
		
		//1) What is the difference between how you handle exceptions and the `throw` and `throws` keywords?  
		//case1
		/*
		javaTest js = new javaTest();
		js.divide(10, 2);
		try {
		    int a = 10, b = 0;
		    int c = a / b;   
		    System.out.println(c);
		} catch (ArithmeticException e) {
		    System.out.println("Cannot divide by zero(b value can not be zero)");
		}
		
		//case2
		try {
		    String s = null;
		    System.out.println(s.length());  // NullPointerException
		} catch (ArithmeticException e) {
		    System.out.println("error");
		} catch (NullPointerException e) {
		    System.out.println("Null value error");
		}
		
		//case3
		try {
		    int[] arr = {1, 2};
		    System.out.println(arr[5]);     // index out of bounds
		} catch (ArrayIndexOutOfBoundsException e) {
		    System.out.println("Array index issue");
		} finally {
		    System.out.println("Closing");
		}
	}
	
		//case4
		public void divide(int a, int b) {
		    if (b == 0) {
		        throw new ArithmeticException("Division by zero not allowed");
		    } else {
		        System.out.println(a / b);
		    }}
		  */
	  
		/*
		//que-3 How will you iterate through a List object? Explain the use of Iterator and ListIterator.  

		List<String> names = new ArrayList<>();
		names.add("Amit");
		names.add("Rahul");
		names.add("Sneha");
		names.add("Amit");
		//iterator - one-directional (forward only).
		Iterator<String>it = names.iterator();
		while(it.hasNext()) {String name = it.next();
		System.out.println(name);}
		
		//ListIterator (Bi-directional)
		ListIterator<String> its = names.listIterator();
		 System.out.println("Forward iteration:");
		while(its.hasNext()) {System.out.println(its.next());}
		System.out.println("Backward iteration:");
		while(its.hasPrevious()) {System.out.println(its.previous());}
		}}
		*/
		
		/*
		//que 4 - What is the difference between Collection and Collections?
		//Collection - Interface(Storing a group of object like List, Set, Queue, etc.),Methods - add(), remove(), size(),contains(),iterator()

		Collection<String> names = new ArrayList<>();
        names.add("Amit");
        names.add("Sneha");
        names.add("Rahul");
        System.out.println("Names:" + names);
        names.remove("Rahul");
        System.out.println("After removal: " + names);
        System.out.println("Size of Collection: " + names.size());
        Iterator<String> it = names.iterator();
        while(it.hasNext()) {System.out.println(it.next());}
		
      //Collections - Class(Provides static methods only),Methods - sort(), reverse(), max(), min()
        List<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(2);
        numbers.add(8);
        numbers.add(1);
        System.out.println("Original List: " + numbers);
        Collections.sort(numbers);
        System.out.println("Sorted List: " + numbers);
        Collections.reverse(numbers);
        System.out.println("Reversed List: " + numbers);
        System.out.println("Max value: " + Collections.max(numbers));
        System.out.println("Min value: " + Collections.min(numbers));
        }}
        */
      
		
		/*
		//que 5 -Differentiate between Array and Collection with the help of code examples.  
        String[] fruits = new String[3];
        fruits[0] = "Apple";
        fruits[1] = "Banana";
        fruits[2] = "Mango";

        // Printing all elements
        System.out.println("Array elements:");
        for (int i = 0;i<fruits.length; i++) {
            System.out.println(fruits[i]);
        } }}
        */
		
		/*
		//que 6 - Differentiate between List, Set, and Map with examples.
		List<String> list = Arrays.asList("A", "B", "A");
        Set<String> set = new HashSet<>(list);
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "A");

        System.out.println("List (Duplicates Allowed): " + list);
        System.out.println("Set (Unique Only): " + set);
        System.out.println("Map (Key-Value Pairs): " + map);}}
        */
		
		
		/*
		//que 7 - What is a wrapper class? Explain with an example.  
		  int num = 10; // primitive
	        Integer obj = Integer.valueOf(num); 
	        System.out.println("Primitive: " + num);
	        System.out.println("Object (Wrapper): " + obj);}}
		*/
		
		//Que 8 -What is polymorphism? What are its types? Explain with examples.  
		//2types - 1)compile time poly achived - method overloading 
	               //2)Run time poly achived - method overriding
		/*
		//case 1)1)compile time poly achived - method overloading 
		javaTest jt = new javaTest();
		System.out.println(jt.add(10, 10));
		System.out.println(jt.add(22.3, 3.2));
	    System.out.println(jt.add(11, 10, 10));
	
	     }
		public int add(int a,int b) {
			return a+b ;
		}
		public double add(double a,double b) {
			return a+b ;
		}
		public int add(int a,int b,int c) {
			return (a+b+c) ;
		}}
		*/
		
		//case 2 - 2)Run time poly achived - method overriding
		
		
		/*
		//que - 9. What is encapsulation? Explain with an example. How do you achieve it? 

	    // Public getter method
		javaTest s = new javaTest();
		 s.setName("bharti");   
	        s.setAge(20);

	        System.out.println(s.getName()); 
	        System.out.println(s.getAge());
	    }
	public void setAge(int age) {
		 this.age=age;
	}
	public int getAge(){
	return age;
	}
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	}*/
		
		
	//que 10) What is the difference between the `this` keyword, `this` calling statement, `super` keyword, and `super` calling statement?
		//this keyword
	/*
		//this() calling statement -
		javaTest js = new javaTest();
		
	    }
		javaTest() {
	        this(18);  // calls the constructor with one parameter
	    }

		javaTest(int age) {
	        System.out.println("Age: " + age);
	    }}*/
		
		
		
		
		
	}
	}	
		

