//package com.group.libraryapp.repository.task4;
//
//import com.group.libraryapp.dto.task.response.FruitResponse;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Repository;
//
//import java.util.Date;
//
//@Repository
//public class Task4MemoryRepository implements Task4Repository{
//
//    private final JdbcTemplate jdbcTemplate;
//
//    public Task4MemoryRepository(JdbcTemplate jdbcTemplate) {
//        this.jdbcTemplate = jdbcTemplate;
//    }
//
//    @Override
//    public boolean isFruitNotExist(long id) {
//        String sql = "SELECT * FROM fruit WHERE id = ?";
//        System.out.println("MemoryRepository");
//        return jdbcTemplate.query(sql, (rs, rowNum) -> 0, id).isEmpty();
//    }
//
//    @Override
//    public void updateFruitName(long id) {
//        String sql = "UPDATE fruit SET is_sold = TRUE WHERE id = ?";
//        jdbcTemplate.update(sql, id);
//        System.out.println("MemoryRepository");
//    }
//
//    @Override
//    public void saveFruit(String name, Date date, long price) {
//        String sql = "INSERT INTO fruit (name, warehousing_date, price) VALUES (?, ?, ?)";
//        jdbcTemplate.update(sql, name, date, price);
//        System.out.println("MemoryRepository");
//    }
//
//    public FruitResponse getFruit(String name) {
//        String salesSql = "SELECT COALESCE(SUM(price), 0) FROM fruit WHERE name = ? AND is_sold = true";
//        Long salesAmount = jdbcTemplate.queryForObject(salesSql, Long.class, name);
//        String notSalesSql = "SELECT COALESCE(SUM(price), 0) FROM fruit WHERE name = ? AND is_sold = false";
//        Long notSalesAmount = jdbcTemplate.queryForObject(notSalesSql, Long.class, name);
//        //queryForObject() 메소드 : 단일 객체를 반환하는 쿼리.
//        System.out.println("MemoryRepository");
//        return new FruitResponse(salesAmount, notSalesAmount);
//    }
//}
