package mthree.com.fullstackschool.dao;

import mthree.com.fullstackschool.dao.mappers.TeacherMapper;
import mthree.com.fullstackschool.model.Teacher;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TeacherDaoImpl implements TeacherDao {

    private final JdbcTemplate jdbcTemplate;

    public TeacherDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Teacher createNewTeacher(Teacher teacher) {
        //YOUR CODE STARTS HERE
        String sql = "INSERT INTO teacher (tFName, tLName, dept) VALUES (?, ?, ?)"; // Updated table and column names
        jdbcTemplate.update(sql, teacher.getTeacherFName(), teacher.getTeacherLName(), teacher.getDept()); // added dept to update
        return teacher;
        //YOUR CODE ENDS HERE
    }

    @Override
    public List<Teacher> getAllTeachers() {
        //YOUR CODE STARTS HERE
        String sql = "SELECT tid, tFName, tLName, dept FROM teacher"; // Updated table and column names
        return jdbcTemplate.query(sql, new TeacherMapper());
        //YOUR CODE ENDS HERE
    }

    @Override
    public Teacher findTeacherById(int id) {
        //YOUR CODE STARTS HERE
        String sql = "SELECT tid, tFName, tLName, dept FROM teacher WHERE tid = ?"; // Updated table and column names
        return jdbcTemplate.queryForObject(sql, new TeacherMapper(), id);
        //YOUR CODE ENDS HERE
    }

    @Override
    public void updateTeacher(Teacher teacher) {
        //YOUR CODE STARTS HERE
        String sql = "UPDATE teacher SET tFName = ?, tLName = ?, dept = ? WHERE tid = ?"; // Updated table and column names
        jdbcTemplate.update(sql, teacher.getTeacherFName(), teacher.getTeacherLName(), teacher.getDept(), teacher.getTeacherId()); // added dept to update
        //YOUR CODE ENDS HERE
    }

    @Override
    public void deleteTeacher(int id) {
        //YOUR CODE STARTS HERE
        String sql = "DELETE FROM teacher WHERE tid = ?"; // Updated table and column names
        jdbcTemplate.update(sql, id);
        //YOUR CODE ENDS HERE
    }
}