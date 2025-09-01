package com.springcore.lifecycle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class ExampleUsingAnnot {

	private String Subject;

	@Override
	public String toString() {
		return "ExampleUsingAnnot [Subject=" + Subject + "]";
	}

	public ExampleUsingAnnot() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getSubject() {
		return Subject;
	}

	public void setSubject(String subject) {
		Subject = subject;
	}
	@PostConstruct
	public void start() {
		System.out.println("starting method");
	}
	@PreDestroy
	public void end() {
		System.out.println("method endng");
	}
}
