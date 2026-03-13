package com.democompanymanagementsystem.jdbc;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeJdbc {

    private final JdbcTemplate jdbcTemplate;

    public EmployeeJdbc(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int insertEmployee(String name, double salary) {

        String sql = "Insert Into employee(name, salary) VALUES(?,?)";

        return jdbcTemplate.update(sql, name, salary);
    }
}
