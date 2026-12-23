package service;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;

import dao.UserDAO;
import dto.UserDTO;

@Service
public class UserService {

	@Autowired
	private UserDAO userDAO;

	@Transactional(propagation = Propagation.REQUIRED)
	public int add(UserDTO dto) {
		return userDAO.add(dto);
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public int update(UserDTO dto) {

		return userDAO.update(dto);

	}

	@Transactional(propagation = Propagation.REQUIRED)
	public void delete(int id) {
		userDAO.delete(id);
	}

	@Transactional(readOnly = true)
	public UserDTO findByPk(int id) {

		return userDAO.findById(id);

	}

	@Transactional(readOnly = true)
	public UserDTO findByLogin(String login) {

		return userDAO.findByLogin(login);

	}

    @Transactional(readOnly = true)
	public UserDTO authenticate(String login, String password) {
		return userDAO.authenticate(login, password);
	}

    @Transactional(readOnly = true)
	public List<UserDTO> search(UserDTO dto, int pageNo, int pageSize) {
		return userDAO.search(dto, pageNo, pageSize);
	}

}
