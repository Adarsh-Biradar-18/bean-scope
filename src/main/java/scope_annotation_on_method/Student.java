package scope_annotation_on_method;

import org.springframework.beans.factory.annotation.Value;

public class Student {

	@Value(value = "${studentName}")
	private String name;
	@Value(value = "${studentAge}")
	private int age;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
}
