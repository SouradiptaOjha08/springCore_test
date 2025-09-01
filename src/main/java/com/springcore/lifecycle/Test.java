package com.springcore.lifecycle;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.*;
public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		AbstractApplicationContext context=new ClassPathXmlApplicationContext("com/springcore/lifecycle/config.xml");
		
		
		context.registerShutdownHook();
		Samosa s1= (Samosa)context.getBean("s1");
		
		System.out.println(s1);
		
		
		
		System.out.println("++++++++++++++++++++++++");
		Pepsi p1=(Pepsi) context.getBean("p1");
		System.out.println(p1);
		
		
		ExampleUsingAnnot e1=(ExampleUsingAnnot) context.getBean("e1");
		System.out.println(e1);
		
	}

}
