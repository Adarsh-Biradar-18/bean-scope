package scope_annotation_on_class;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ConfigurableApplicationContext ac = new AnnotationConfigApplicationContext(Config.class);
		Student s1 = (Student) ac.getBean("student");
		Student s2 = (Student) ac.getBean("student");
		
		System.out.println(s1);
		System.out.println(s2);
		
	}

}
