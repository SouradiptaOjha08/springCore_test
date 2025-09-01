package com.springcore.lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

// using interface lifecycle implementing

public class Pepsi implements InitializingBean,DisposableBean {
	private int price ;

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public Pepsi() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Pepsi [price=" + price + "]";
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		// init method
		
		System.out.println("taking pepsi : init");
		
	}

	@Override
	public void destroy() throws Exception {
		// destroy method
		System.out.println("Going to destroy ater drinking");
	}

}
