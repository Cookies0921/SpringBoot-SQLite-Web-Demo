package org.example.SpringBootSQLiteWebDemo.Demo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.List;
import java.util.Objects;

@Repository
public class DemoRepository {

    private final JdbcTemplate jdbc;

    public DemoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Demo> DEMO_MAPPER = (rs, rowNum) -> {
        Demo d = new Demo();
        d.setID(rs.getInt("ID"));
        d.setName(rs.getString("Name"));
        return d;
    };

    public List<Demo> FindAll() {
        final String sql = "SELECT ID, Name FROM Demo ORDER BY ID DESC";
        return jdbc.query(sql, DEMO_MAPPER);
    }

    public boolean ExistsByName(String Name) {
        final String sql = "SELECT COUNT(*) FROM Demo WHERE Name = ?";
        Integer count = jdbc.queryForObject(sql, Integer.class, Name);
        return count != null && count > 0;
    }

    public int Insert(String Name) {
        if (ExistsByName(Name)) return -1;
        final String sql = "INSERT INTO Demo (Name) VALUES (?)";
        KeyHolder kh = new GeneratedKeyHolder();
        jdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, Name);
            return ps;
        }, kh);
        Number key = Objects.requireNonNull(kh.getKey(), "无法获取自增主键");
        return key.intValue();
    }

    public int Update(int ID, String Name) {
        final String check = "SELECT COUNT(*) FROM Demo WHERE Name = ? AND ID <> ?";
        Integer cnt = jdbc.queryForObject(check, Integer.class, Name, ID);
        if (cnt != null && cnt > 0) return -1;

        final String sql = "UPDATE Demo SET Name = ? WHERE ID = ?";
        return jdbc.update(sql, Name, ID);
    }

    public int Delete(int ID) {
        final String sql = "DELETE FROM Demo WHERE ID = ?";
        return jdbc.update(sql, ID);
    }
}
