package in.co.test;

import java.security.Provider.Service;
import java.util.Iterator;
import java.util.List;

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

//		test.testAdd();
//		test.testUpdate();
//		test.testDelete();
//		test.testFindByPk();
//		test.testFindByLogin();
//		test.testAuthenticate();
		test.testSearch();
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

	public void testFindByPk() {
		UserDto dto = userService.findbyPk(3);
		System.out.println(dto.getId());
		System.out.println(dto.getFirstName());
		System.out.println(dto.getLastName());
		System.out.println(dto.getLogin());
		System.out.println(dto.getPassword());
	}

	public void testFindByLogin() {
		UserDto dto = userService.findbyLogin("nirmal@gmail.com");
		System.out.println("ID: " + dto.getId());
		System.out.println("First Name: " + dto.getFirstName());
		System.out.println("Last Name: " + dto.getLastName());
		System.out.println("Login: " + dto.getLogin());
		System.out.println("Password: " + dto.getPassword());
	}

	public void testAuthenticate() {
		UserDto dto = userService.authenticate("nirmal@gmail.com", "nirmal123");
		System.out.println("ID: " + dto.getId());
		System.out.println("First Name: " + dto.getFirstName());
		System.out.println("Last_Name: " + dto.getLastName());
		System.out.println("Login: " + dto.getLogin());
		System.out.println("Password: " + dto.getPassword());
	}

	public void testSearch() {
		UserDto dto = new UserDto();
		List<UserDto> list = userService.search(dto, 1, 10);
		Iterator<UserDto> it = list.iterator();
		while (it.hasNext()) {
			UserDto user = it.next();
			System.out.println("ID: " + user.getId());
			System.out.println("First Name: " + user.getFirstName());
			System.out.println("Last Name: " + user.getLastName());
			System.out.println("Login: " + user.getLogin());
			System.out.println("Password: " + user.getPassword());
		}

	}

}