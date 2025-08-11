package com.group.libraryapp.repository.user;

import com.group.libraryapp.dto.user.response.UserResponse;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserJdbcRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean isUserNotExist(long id) {
        String readSql = "SELECT * FROM user WHERE id = ?";
        return jdbcTemplate.query(readSql, (rs, rowNum) -> 0, id).isEmpty();
    }

    public void updateUser(String name, long id) {
        String sql = "UPDATE user SET name = ? WHERE id = ?";
        //유저의 정보 중 해당하는 id를 이 이름으로 바꿔. 라는 뜻
        jdbcTemplate.update(sql, name, id);
    }//User 저장소. 데이터베이스와 접근해서 SQL을 날리는 역할을 한다.
     //JDBC템플릿을 쓰고 업데이트될 이름이 있을 것이고 어떤 유저를 변경하는지 아이디가 있다.

    public boolean isUserNotExist(String name){
        String readSql = "SELECT * FROM user WHERE name = ?";
        return jdbcTemplate.query(readSql, (rs, rowNum) -> 0, name).isEmpty(); //이 전체는 List이다.
        //조회했을 때 결과가 있다면 0 반환!, 물음표에 값을 넣어주기 위해 아이디를 가져옴
    }

    public void deleteUser(String name) {
        //Body를 쓰는 게 아니라 쿼리를 쓰므로 requestParam을 사용한다.
        String sql = "DELETE FROM user WHERE name = ?";
        jdbcTemplate.update(sql, name);
    }

    public void saveUser(String name, Integer age) {
        String sql = "INSERT INTO user (name, age) VALUES (?, ?)";
        jdbcTemplate.update(sql, name, age);
    }

    public List<UserResponse> getUsers() {
        String sql = "SELECT * FROM user";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            long id = rs.getLong("id");
            String name = rs.getString("name");
            int age = rs.getInt("age");
            return new UserResponse(id, name, age);
        });
    }
}
