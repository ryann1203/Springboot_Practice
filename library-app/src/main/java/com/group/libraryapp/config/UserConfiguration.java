package com.group.libraryapp.config;

import com.group.libraryapp.repository.user.UserJdbcRepository;
import com.group.libraryapp.service.user.UserServiceV1;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class UserConfiguration {

    //@Bean //이거 추가하니까 화살표 생김,
    public UserJdbcRepository UserJdbcRepository(JdbcTemplate jdbcTemplate) {
        return new UserJdbcRepository(jdbcTemplate);
    }

    @Bean
    public UserServiceV1 userService(UserJdbcRepository UserJdbcRepository) {
        return new UserServiceV1(UserJdbcRepository);
    }

}
