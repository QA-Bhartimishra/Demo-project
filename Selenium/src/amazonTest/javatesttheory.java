package amazonTest;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class javatesttheory {

	public static void main(String[] args) {
		//throw - Used to actually throw an exception inside a method or block.(throw new Exception("msg");)
		//Can throw only one exception at a time.((runtime statement).)
        //throws - to declare that a method might throw an exception.(throws IOException, SQLException))
		//Can declare multiple exceptions separated by commas.((compile-time declaration))
		
		//que - 2) What are the different types of exceptions—checked and unchecked? Explain with examples. 
		//1) Checked Exceptions (compile-time)
		//IOException   --->	File not found, I/O operation fails
		//SQLException	--->Database error
		//FileNotFoundException	--->File doesn’t exist
		//ClassNotFoundException	--->Class not found at runtime
		
		//2) Unchecked Exceptions (runtime)
		//ArithmeticException	---> Divide by zero
		//NullPointerException	--->Accessing a null object
		//ArrayIndexOutOfBoundsException--->	Accessing invalid array index
		
		//que-3 How will you iterate through a List object? Explain the use of Iterator and ListIterator.  
		//iterator - one-directional (forward only).
		//ListIterator (Bi-directional)
				
		//que 4 - What is the difference between Collection and Collections? 
		//Collection - Interface(store object - List, Set, Queue, etc.),Methods - add(), remove(), size()
		//Collection-instance used to store object
		//Collections - Class(Provides static methods only),Methods - sort(), reverse(), max(), min()
				
		
		//que 5 -  Differentiate between Array and Collection with the help of code examples.  
		//Array - Fixed-size data structure,Can store only same data type - .length (field)
		//Collection(List,Set) - Dynamic-size data structure,Can store different objects (using generics) - .size() (method)
		//Array - Primitive types-✅ Yes (int[], char[], etc.) , int[], String[]
		//Collection(List,Set) - Primitive types-❌ Only objects (e.g., Integer, String, etc.),ArrayList, HashSet, LinkedList
		
		
		//que 6 - Differentiate between List, Set, and Map with examples
		//List
		//✅ List allows duplicates
		//✅ Maintains insertion order
		//✅ You can access elements by index
		//Set
		//✅ Set automatically removes duplicates
		//❌ No index-based access
		//❌ Doesn’t maintain order (use LinkedHashSet if you need order)
		//Map
		//✅ Keys are unique
		//✅ Values can be duplicated
		//✅ You access values using a key (get(key))
		
		//que 7 - What is a wrapper class? Explain with an example.  
		//In Java, wrapper classes are used to convert primitive data types (like int, char, boolean, etc.) into objects.
		//Java is an object-oriented language, and collections (like List, Set, Map) can only store objects, not primitives.
		//So we need wrapper classes to "wrap" primitive types into objects.
		
		
		//Que 8 -What is polymorphism? What are its types? Explain with examples.  
		//In Java, polymorphism lets you use a single interface or method name for different implementations.
		//⚙️ Types of Polymorphism in Java
		//Type	When it happens	Also called	Example
		//1. Compile-time Polymorphism-->	At compile time	Method Overloading-->	Same method name with different parameters
		//2. Runtime Polymorphism-->	    At runtime	Method Overriding-->	    Subclass changes parent method behavior
		//Polymorphism=> one thing can have many forms.like=>Shape-circle,square,tringle
	    //We can achive Polymorphism using OVERLOADING.
		//4 rules applicable at one time
		//1)Methods name  should be same.      2)No. of parameters should be different.
		//3)Datatype of parameter should be different.    4)Order of parametere should be different.
		//IMPORTANT - Goal of Constructor just to assign the data to the variables.
		//Return type will not make any diffrence in method overloading.
		//M.O.(method overloading) we dont consider return type(void),we will only consider parameter.

		
		//que - 9. What is encapsulation? Explain with an example. How do you achieve it? 
		//Encapsulation is the mechanism of hiding the internal details (data) of an object and exposing only what is necessary through public methods.
		//Making variables private (not accessible directly from outside the class).
		//Providing public getter and setter methods to access or modify the variables safely.
		
		
		//que 10) What is the difference between the `this` keyword, `this` calling statement, `super` keyword, and `super` calling statement?
		//1. this keyword - Refers to the current object (current instance of the class).
		      //To access instance variables of the current class.
              //To differentiate between local variables and instance variables.To call current object's methods.
		//2. this() calling statement - Calls another constructor in the same class.
		             //Must be the first statement in the constructor.
                    //Used for constructor chaining within the same class.
		//3. super keyword - Refers to the parent class object.
		            //To access parent class variables.
                    //To call parent class methods when overridden.
		//4. super() calling statement - Calls the parent class constructor.
		            //Must be the first statement inside a child class constructor.
		            //Used to initialize parent class members.
		/*this.keyword → current object
        this()calling  → current class constructor
        super.keyword → parent object
        super()calling → parent class constructor*/
		
	}

}
