package com.group.libraryapp.repository.task4;

import com.group.libraryapp.domain.fruit.Fruit;
import com.group.libraryapp.dto.task.response.FruitResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface Task4Repository extends JpaRepository<Fruit, Long> {

    Optional<Fruit> findByName(String name);
    List<Fruit> findByNameAndIsSold(String name, Boolean is_sold);

    // option에 따라 다른 조건으로 조회
    List<Fruit> findByPriceGreaterThanEqual(long price);  // GTE용
    List<Fruit> findByPriceLessThanEqual(long price);     // LTE용
}
