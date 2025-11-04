package com.tnsif.IOC;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class IOCDemo {
	public static void main(String[] args) {
		
		ApplicationContext con=new ClassPathXmlApplicationContext("beans.xml");
		phone p1=con.getBean("phone",phone.class);
		
		p1.calling();
		p1.internet();
	}
}
