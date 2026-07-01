package com.nt.dao;

import java.sql.Connection;  
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
    
import com.nt.model.Employee;

@Repository("MysqlempDAO")     
@Profile({"dev","test"})
@Primary
public class MysqlEmployeeDAOImpl implements IEmployeeDAO { 

    private static final String GET_EMPS_BY_DESGS =
        "SELECT eno, ename, desg, salary FROM EMP_PROFILE WHERE desg IN (?, ?, ?) ORDER BY desg";

    @Autowired
    private DataSource ds;           
   
    public MysqlEmployeeDAOImpl() {   
		System.out.println("MysqlEmployeeDAOImpl::0-paramconstructor");
	}  
   
    @Override
    public List<Employee> getEmpsByDesgs(String desg1, String desg2, String desg3) throws Exception {
        List<Employee> listEmps = new ArrayList<>();
        try (Connection con = ds.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_EMPS_BY_DESGS)) {

            ps.setString(1, desg1);
            ps.setString(2, desg2);
            ps.setString(3, desg3);   

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {   
                    Employee emp = new Employee();
                    emp.setEmpno(rs.getInt(1));
                    emp.setEname(rs.getString(2));
                    emp.setJob(rs.getString(3));  
                    emp.setSal(rs.getFloat(4));   
                    listEmps.add(emp);
                }    
            }
        } catch (SQLException se) {  
            se.printStackTrace();
            throw se;
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }

        return listEmps;
    }
}
