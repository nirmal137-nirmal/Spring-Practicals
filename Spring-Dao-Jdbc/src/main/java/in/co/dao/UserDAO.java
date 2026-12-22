package in.co.dao;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import in.co.dto.UserDto;
import mapper.UserMapper;

@Repository
public class UserDAO {

	private JdbcTemplate jdbcTemplate;

	private DataSource dataSource;

	@Autowired
	public void setDataSource(DataSource dataSource) {

		this.dataSource = dataSource;

		jdbcTemplate = new JdbcTemplate(dataSource);

	}

	public int add(UserDto dto) {

		String sql = "insert into st_user values(?, ?, ?, ?, ?)";

		int i = jdbcTemplate.update(sql, dto.getId(), dto.getFirstName(), dto.getLastName(), dto.getLogin(),
				dto.getPassword());

		System.out.println("record inserted row affected: " + i);

		return dto.getId();
	}

	public void update(UserDto dto) {
		String sql = "update st_user set first_name = ?, last_Name = ?, login = ?, password = ? where id = ?";

		int i = jdbcTemplate.update(sql, dto.getFirstName(), dto.getLastName(), dto.getLogin(), dto.getPassword(),
				dto.getId());

		System.out.println("record updated row effected: " + i);
	}

	public void delete(int id) {

		String sql = "delete from st_user where id = ?";

		int i = jdbcTemplate.update(sql, id);

		System.out.println("record delete row affected: " + i);
	}

	public UserDto findbyPk(int id) {

		String sql = "select * from st_user where id = ?";

		Object[] param = { id };

		UserDto dto = jdbcTemplate.queryForObject(sql, param, new UserMapper());

		return dto;
	}

	public UserDto findbyLogin(String login) {

		String sql = "select * from st_user where login = ?";

		Object[] param = { login };

		UserDto dto = jdbcTemplate.queryForObject(sql, param, new UserMapper());

		return dto;

	}

	public UserDto authenticate(String login, String password) {

		String sql = "select * from st_user where login = ? and password = ?";

		Object[] param = { login, password };

		UserDto dto = jdbcTemplate.queryForObject(sql, param, new UserMapper());

		return dto;

	}

	public List<UserDto> search(UserDto dto, int pageNo, int pageSize) {

		List<UserDto> list = new ArrayList<UserDto>();

		StringBuffer sql = new StringBuffer("select * from st_user where 1=1");

		if (dto != null) {
			if (dto.getFirstName() != null && dto.getFirstName().length() > 0) {
				sql.append(" and first_name like '" + dto.getFirstName() + "'%");
			}
		}

		if (pageSize > 0) {
			int index = (pageNo - 1) * pageSize;
			sql.append(" limit " + index + ", " + pageSize);
		}

		list = jdbcTemplate.query(sql.toString(), new UserMapper());

		return list;

	}

}
