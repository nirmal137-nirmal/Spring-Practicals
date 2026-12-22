package in.co.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.co.dao.UserDAO;
import in.co.dto.UserDto;

@Service
public class UserService {

	@Autowired
	private UserDAO userDAO;

	@Transactional
	public int add(UserDto dto) {

		return userDAO.add(dto);
	}

	@Transactional
	public void update(UserDto dto) {

		userDAO.update(dto);
	}

	@Transactional
	public void delete(int id) {

		userDAO.delete(id);
	}

	public UserDto findbyPk(int id) {
		return userDAO.findbyPk(id);

	}

	public UserDto findbyLogin(String login) {
		return userDAO.findbyLogin(login);
	}

	public UserDto authenticate(String login, String password) {
		return userDAO.authenticate(login, password);
	}
	
	public List<UserDto> search(UserDto dto, int pageNo, int pageSize){
		return userDAO.search(dto, pageNo, pageSize);
	}
} 
