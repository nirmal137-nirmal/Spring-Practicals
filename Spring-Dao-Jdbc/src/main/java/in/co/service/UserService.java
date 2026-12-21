package in.co.service;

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

}
