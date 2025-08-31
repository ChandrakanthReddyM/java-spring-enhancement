package com.enterprise.staff.repository;

import java.sql.SQLException;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.enterprise.staff.model.Staff;

public interface StaffRepository {
	
	public Staff save(Staff staff) throws SQLException;
	
	public Map<Integer, Staff> get() throws SQLException;
	
	public Staff getById(int id) throws SQLException;
	
	public Staff update(int id, Staff staff) throws SQLException;
	
	public void delete(int id);

}
