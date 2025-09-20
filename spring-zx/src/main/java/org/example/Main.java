package org.example;


@Configuration
@ComponentScan
public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ioc = new AnnotationConfigApplicationContext(Main.class);

		Main main = (Main) ioc.getBean("zx");
		System.out.println(main.getClass());
	}

}