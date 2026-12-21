package in.co.test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;

import in.co.dto.UserDto;
import in.co.service.UserService;

@Component("testUser")
public class TestUserService {

	@Autowired
	private UserService userService;

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

		TestUserService test = context.getBean("testUser", TestUserService.class);

		test.testAdd();
//		test.testUpdate();
//		test.testDelete();
	}

	public void testAdd() {

		UserDto dto = new UserDto();
		dto.setId(3);
		dto.setFirstName("Jay");
		dto.setLastName("Mahajan");
		dto.setLogin("jay@gmail.com");
		dto.setPassword("jay@112");

		userService.add(dto);

	}
	
	public void testUpdate() {
		UserDto dto = new UserDto();
		
		dto.setFirstName("Rupesh");
		dto.setLastName("Mahajan");
		dto.setLogin("rupesh12@gmail.com");
		dto.setPassword("rupesh@12");
		dto.setId(2);
		
		userService.update(dto);
		
		
	}
	
	public void testDelete() {
		UserDto dto = new UserDto();
		
		dto.setId(1);
		
		userService.delete(1);
	}

}