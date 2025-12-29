package scope_annotation_on_method;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan(basePackages="scope_annotation_on_method")
@PropertySource(value="classpath:scope_annotation_on_method/data.properties") //for properties file we shoild give '/'fileNmae;
public class Config {

	@Bean
	@Scope("prototype")
	Student student() {
		return new Student();
	}
}
