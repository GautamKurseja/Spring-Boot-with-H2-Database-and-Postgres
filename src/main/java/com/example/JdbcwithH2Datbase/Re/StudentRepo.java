package com.example.JdbcwithH2Datbase.Re;

import com.example.JdbcwithH2Datbase.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepo {
    private JdbcTemplate jdbc;

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }


    public void save(Student s) {
        String sql = "insert into student(rollno,name,marks) values (?,?,?)";
        int row = jdbc.update(sql, s.getRollNo(), s.getName(), s.getMarks());
        System.out.println(row);
    }

    public List<Student> findall() {
        String sql = "select * from student";
        RowMapper rowMapper = new RowMapper() {
            @Override
            public Object mapRow(ResultSet rs, int rowNum) throws SQLException {

                Student s = new Student();
                s.setMarks(rs.getInt("marks"));
                s.setName(rs.getString("name"));
                s.setRollNo(rs.getInt("rollno"));
//System.out.println(s);
                return s;
            }
        };
        return    jdbc.query(sql,rowMapper);
        //jdbc(sql,rowMapper);
    }

//    public List<Student> findAll() {
//        String sql = "select * from student";
//
//        RowMapper<Student> rowMapper = new RowMapper<Student>() {
//            @Override
//            public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
//                Student s = new Student();
//                s.setMarks(rs.getInt("marks"));
//                s.setName(rs.getString("name"));
//                s.setRollNo(rs.getInt("rollno"));
//                return s;
//            }
//        };
//
//        return jdbc.query(sql, rowMapper);
//    }

}

