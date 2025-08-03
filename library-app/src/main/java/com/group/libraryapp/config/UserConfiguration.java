package com.group.libraryapp.config;

import com.group.libraryapp.repository.user.UserRepository;
import com.group.libraryapp.service.user.UserServiceV1;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class UserConfiguration {

    //@Bean //이거 추가하니까 화살표 생김,
    public UserRepository userRepository(JdbcTemplate jdbcTemplate) {
        return new UserRepository(jdbcTemplate);
    }

    @Bean
    public UserServiceV1 userService(UserRepository userRepository) {
        return new UserServiceV1(userRepository);
    }

}
