package com.example.daoproject.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class ProductRepository {

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    private final String findProductsScript;

    @Autowired
    public ProductRepository(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
        this.findProductsScript = readScript("find_products_by_name.sql");
    }

    /**
     * Метод для получения списка продуктов по имени клиента
     * @param name имя клиента
     * @return список
     */
    public List<String> getProductNames(String name) {
        if (name == null || name.trim().isEmpty()) {
            return Collections.emptyList();
        }

        MapSqlParameterSource parameters = new MapSqlParameterSource();
        parameters.addValue("name", name.trim());

        return namedParameterJdbcTemplate.query(
                findProductsScript,
                parameters,
                (rs, rowNum) -> rs.getString("product_name")
        );
    }

    /**
     * Метод для чтения SQL скриптов из resources
     * @param scriptFileName имя файла
     * @return содержимое
     */
    private String readScript(String scriptFileName) {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(scriptFileName);
             BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is))) {
            return bufferedReader.lines().collect(Collectors.joining("\n"));
        } catch (IOException e) {
            throw new RuntimeException("Failed to read SQL script: " + scriptFileName, e);
        } catch (NullPointerException e) {
            throw new RuntimeException("SQL script not found: " + scriptFileName, e);
        }
    }

    /**
     * Метод: получение количества заказов по имени
     */
    public int getOrderCountByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return 0;
        }

        String sql = "SELECT COUNT(*) as order_count " +
                "FROM ORDERS o " +
                "INNER JOIN CUSTOMERS c ON o.customer_id = c.id " +
                "WHERE LOWER(c.name) = LOWER(:name)";

        MapSqlParameterSource parameters = new MapSqlParameterSource();
        parameters.addValue("name", name.trim());

        Integer count = namedParameterJdbcTemplate.queryForObject(
                sql,
                parameters,
                Integer.class
        );

        return count != null ? count : 0;
    }
}