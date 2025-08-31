package com.enterprise.staff;

import java.io.File;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.ehcache.Cache;
import org.ehcache.CacheManager;
import org.ehcache.config.builders.CacheManagerBuilder;
import org.ehcache.xml.XmlConfiguration;
import org.springframework.context.annotation.Bean;
import org.w3c.dom.Document;

import com.enterprise.staff.model.Staff;
import com.fasterxml.jackson.databind.cfg.CacheProvider;

@org.springframework.context.annotation.Configuration
public class Configuration {
	
	private final String url = "jdbc:mysql://localhost:3306/library_db";
	private final String username = "root";
	private final String password = "pass";
	@Bean
	public Connection driverManager() throws SQLException {
		Connection con = DriverManager.getConnection(url,username, password);
		return con;
	}
	

//	public Cache<Integer, Staff> cache(CacheManager cacheManager){
//		cacheManager.init();
//		return null;
//		
//	}
//	
//	public CacheManager cacheManager() {
//		return CacheManagerBuilder.newCacheManagerBuilder().build();
//	}
}
