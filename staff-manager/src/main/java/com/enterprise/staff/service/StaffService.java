package com.enterprise.staff.service;

import java.sql.SQLException;
import java.util.Map;

import com.enterprise.staff.model.Staff;

public interface StaffService {
	
	public Staff save(Staff staff) throws SQLException;
	
	public Map<Integer, Staff> get() throws SQLException;
	
	public Staff getById(int id) throws SQLException;
	
	public Staff update(int id, Staff staff) throws SQLException;
	
	public void delete(int id);
	
}
