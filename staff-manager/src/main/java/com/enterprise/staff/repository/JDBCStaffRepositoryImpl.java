package com.enterprise.staff.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.enterprise.staff.model.Address;
import com.enterprise.staff.model.Contact;
import com.enterprise.staff.model.Staff;

@Repository(value = "jdbcStaffRepository")
public class JDBCStaffRepositoryImpl implements StaffRepository {

	private Connection connection;
	
	private final static String staffSaveQuery = """
			INSERT INTO STAFF (ID, FIRST_NAME, LAST_NAME) VALUES(?,?,?);
			""";
	
	private final static String contactSaveQuery = """
			INSERT INTO CONTACT (STAFF_ID, COUNTRY_CODE, EMAIL_ID, MOBILE_NUMBER) VALUES(?, ?, ?, ?);
			""";
	private final static String addressSaveQuery = """
			INSERT INTO ADDRESS (STAFF_ID, ADDRESS_LINE1, ADDRESS_LINE2, ADDRESS_LINE3, ADDRESS_LINE4, CITY, STATE, COUNTRY) 
			VALUES(?, ?, ?, ?, ?, ?, ?, ?);
			""";
	
	
	public JDBCStaffRepositoryImpl(Connection connection) {
		this.connection = connection;
	}
	
	@Override
	public Staff save(Staff staff) throws SQLException {
		PreparedStatement staffStatement = connection.prepareStatement(staffSaveQuery);
		staffStatement.setInt(1, staff.getId());
		staffStatement.setString(2, staff.getFirstName());
		staffStatement.setString(3, staff.getLastName());
		
		PreparedStatement addressStatement = connection.prepareStatement(addressSaveQuery);
		addressStatement.setInt(1, staff.getId());
		addressStatement.setString(2, staff.getAddress().getAddressLine1());
		addressStatement.setString(3, staff.getAddress().getAddressLine2());
		addressStatement.setString(4, staff.getAddress().getAddressLine3());
		addressStatement.setString(5, staff.getAddress().getAddressLine4());
		addressStatement.setString(6, staff.getAddress().getCity());
		addressStatement.setString(7, staff.getAddress().getState());
		addressStatement.setString(8, staff.getAddress().getCountry());
		
		PreparedStatement contactStatement = connection.prepareStatement(contactSaveQuery);
		contactStatement.setInt(1, staff.getId());
		contactStatement.setInt(2, staff.getContact().getCountryCode());
		contactStatement.setString(3, staff.getContact().getEmailId());
		contactStatement.setLong(4, staff.getContact().getMobileNumber());
		
		staffStatement.executeUpdate();
		addressStatement.executeUpdate();
		contactStatement.executeUpdate();
		
		
		return staff;
	}

	@Override
	public Map<Integer, Staff> get() throws SQLException {
		Statement statement = connection.createStatement();
		Map<Integer, Staff> staffMap = new HashMap<Integer, Staff>();
		
		ResultSet rs=statement.executeQuery("""
				SELECT A.ID, A.FIRST_NAME, A.LAST_NAME, 
				B.ADDRESS_LINE1, B.ADDRESS_LINE2, B.ADDRESS_LINE3, B.ADDRESS_LINE4, B.CITY, B.STATE, B.COUNTRY,
				C.COUNTRY_CODE, C.EMAIL_ID, C.MOBILE_NUMBER
				FROM STAFF A, ADDRESS B, CONTACT C 
				WHERE A.ID = B.STAFF_ID
				AND   A.ID = C.STAFF_ID
				""");
		while (rs.next()) {
			Staff staff = new Staff();
			Address address= new Address();
			Contact contact = new Contact();
			staff.setId(rs.getInt("id"));
			staff.setFirstName(rs.getString("first_name"));
			staff.setLastName(rs.getString("last_name")); 
		    address.setAddressLine1(rs.getString("address_line1"));
			address.setAddressLine2(rs.getString("address_line2"));
			address.setAddressLine3(rs.getString("address_line3"));
			address.setAddressLine4(rs.getString("address_line4"));
			address.setCity(rs.getString("city"));
			address.setState(rs.getString("state"));
			address.setCountry(rs.getString("country"));
			contact.setCountryCode(rs.getInt("country_code"));
			contact.setEmailId(rs.getString("email_id"));
			contact.setMobileNumber(rs.getLong("mobile_number"));
			
			staff.setAddress(address);
			staff.setContact(contact);
			staffMap.put(staff.getId(), staff);
		}
		
		return staffMap;
	}

	@Override
	public Staff getById(int id) throws SQLException {
		PreparedStatement statement = connection.prepareStatement("""
                SELECT A.ID, A.FIRST_NAME, A.LAST_NAME, B.ADDRESS_LINE1, B.ADDRESS_LINE2, B.ADDRESS_LINE3,
                B.ADDRESS_LINE4, B.CITY, B.STATE, B.COUNTRY, C.COUNTRY_CODE, C.EMAIL_ID, C.MOBILE_NUMBER
                FROM STAFF A, ADDRESS B, CONTACT C
                WHERE A.ID = ?
                AND   B.STAFF_ID = A.ID
                AND   C.STAFF_ID = A.ID 
                """);
        statement.setInt(1, id);
        Staff staff = new Staff();
    	Address address = new Address();
    	Contact contact = new Contact();
        ResultSet resultSet = statement.executeQuery();
        while (resultSet.next()) {
        	
        	
        	staff.setId(resultSet.getInt("ID"));
        	staff.setFirstName(resultSet.getString("FIRST_NAME"));
        	staff.setLastName(resultSet.getString("LAST_NAME"));
        	address.setAddressLine1(resultSet.getString("ADDRESS_LINE1"));
        	address.setAddressLine2(resultSet.getString("ADDRESS_LINE2"));
        	address.setAddressLine3(resultSet.getString("ADDRESS_LINE3"));
        	address.setAddressLine4(resultSet.getString("ADDRESS_LINE4"));
        	address.setCity(resultSet.getString("city"));
        	address.setState(resultSet.getString("state"));
        	address.setCountry(resultSet.getString("country"));
        	contact.setCountryCode(resultSet.getInt("country_code"));
        	contact.setMobileNumber(resultSet.getLong("mobile_number"));
        	contact.setEmailId(resultSet.getString("email_id"));
        	staff.setAddress(address);
        	staff.setContact(contact);
        	
        	
        }
		return staff;
	}

	@Override
	public Staff update(int id, Staff staff) throws SQLException {
		connection.prepareStatement("""
				UPDATE STAFF SET FIRST_NAME = ?,
				                 LAST_NAME = ?,
				WHERE ID =?
				""");
		return null;
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub

	}

}
