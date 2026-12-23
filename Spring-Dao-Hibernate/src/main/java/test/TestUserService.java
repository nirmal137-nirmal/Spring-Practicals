package test;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;

import dto.UserDTO;
import service.UserService;

@Component("testUser")
public class TestUserService {

	@Autowired
	private UserService userService;

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

		TestUserService test = context.getBean("testUser", TestUserService.class);

		test.testAdd();
//		test.testUpdate();
//	    test.testDelete();
	//	test.testFindById();
//		test.testFindByLogin();
//		test.testAuthenticate();
//		test.testSearch();

	}

	private void testAdd() {

		UserDTO dto = new UserDTO();

		dto.setFirstName("jay");
		dto.setLastName("mahajan");
		dto.setLogin("jay@gmail.com");
		dto.setPassword("jay@112");

		userService.add(dto);

	}

	public void testUpdate() {

		UserDTO dto = new UserDTO();

		dto.setId(2);
		dto.setFirstName("jayesh");
		dto.setLastName("Mahajan");
		dto.setLogin("jay@gmail.com");
		dto.setPassword("pass123");

		userService.update(dto);

	
	}

	public void testDelete() {

		userService.delete(2);

		System.out.println("User deleted Successfully ");
	}

	public void testFindById() { 

		UserDTO dto = userService.findByPk(1);

		if (dto != null) {
			System.out.println("User Found: " + dto.getFirstName() + " " + dto.getLastName());
		} else {
			System.out.println("User not found");
		}
	}

	public void testFindByLogin() {

		UserDTO dto = userService.findByLogin("nirmal@gmail.com");

		if (dto != null) {
			System.out.println("User Found: " + dto.getFirstName() + " " + dto.getLastName());
		} else {
			System.out.println("User not found");
		}
	}

	public void testAuthenticate() {

		UserDTO dto = userService.authenticate("nirmal@gmail.com", "nirmal123");

		if (dto != null) {
			System.out.println("User Found: " + dto.getFirstName() + " " + dto.getLastName());
		} else {
			System.out.println("User not found");
		}
	}

	public void testSearch() {

		UserDTO dto = new UserDTO();

		List<UserDTO> list = userService.search(dto, 1, 10);

		for (UserDTO user : list) {
			System.out.println("User ID: " + user.getId());
			System.out.println("First Name: " + user.getFirstName());
			System.out.println("Last Name: " + user.getLastName());
			System.out.println("Login: " + user.getLogin());
			System.out.println("Password: " + user.getPassword());
			System.out.println("---------------------------");
		}
	}

}
