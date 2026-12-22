package mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import in.co.dto.UserDto;

public class UserMapper implements RowMapper<UserDto> {

	@Override
	public UserDto mapRow(ResultSet rs, int rowNum) throws SQLException {

		UserDto dto = new UserDto();

		dto.setId(rs.getInt("id"));
		dto.setFirstName(rs.getString("first_name"));
		dto.setLastName(rs.getString("last_name"));
		dto.setLogin(rs.getString("login"));
		dto.setPassword(rs.getString("password"));

		return dto;

	}

}
