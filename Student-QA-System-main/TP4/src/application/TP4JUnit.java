package application;

import static org.junit.Assert.*;

import java.sql.SQLException;

import org.junit.Test;

import databasePart1.DatabaseHelper;

public class TP4JUnit {

	@Test
	public void JUnitBan1() {
		DatabaseHelper databaseHelper = new DatabaseHelper();
		try {
			databaseHelper.connectToDatabase();
			databaseHelper.drop();
			User testUser = new User("testUser1", "testPassword8*", "user");
			databaseHelper.register(testUser);
			databaseHelper.userBanned(testUser.getUserName());
			assertTrue(databaseHelper.isUserBanned(testUser));
			databaseHelper.closeConnection();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Test
	public void JUnitBan2() {
		DatabaseHelper databaseHelper = new DatabaseHelper();
		try {
			databaseHelper.connectToDatabase();
			databaseHelper.drop();
			User testUser = new User("testUser2", "testPassword8*", "admin");
			databaseHelper.register(testUser);
			databaseHelper.userBanned(testUser.getUserName());
			assertFalse(databaseHelper.isUserBanned(testUser));
			databaseHelper.closeConnection();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Test
	public void JUnitBan3() {
		DatabaseHelper databaseHelper = new DatabaseHelper();
		try {
			databaseHelper.connectToDatabase();
			databaseHelper.drop();
			User testUser = new User("testUser3", "testPassword8*", "student");
			databaseHelper.register(testUser);
			databaseHelper.userBanned(testUser.getUserName());
			assertTrue(databaseHelper.isUserBanned(testUser));
			databaseHelper.closeConnection();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Test
	public void JUnitBan4() {
		DatabaseHelper databaseHelper = new DatabaseHelper();
		try {
			databaseHelper.connectToDatabase();
			databaseHelper.drop();
			User testUser = new User("testUser4", "testPassword8*", "reviewer");
			databaseHelper.register(testUser);
			databaseHelper.userBanned(testUser.getUserName());
			assertTrue(databaseHelper.isUserBanned(testUser));
			databaseHelper.closeConnection();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Test
	public void JUnitBan5() {
		DatabaseHelper databaseHelper = new DatabaseHelper();
		try {
			databaseHelper.connectToDatabase();
			databaseHelper.drop();
			User testUser = new User("testUser5", "testPassword8*", "staff");
			databaseHelper.register(testUser);
			databaseHelper.userBanned(testUser.getUserName());
			assertFalse(databaseHelper.isUserBanned(testUser));
			databaseHelper.closeConnection();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Test
	public void JUnitBan6() {
		DatabaseHelper databaseHelper = new DatabaseHelper();
		try {
			databaseHelper.connectToDatabase();
			databaseHelper.drop();
			User testUser = new User("testUser6", "testPassword8*", "instructor");
			databaseHelper.register(testUser);
			databaseHelper.userBanned(testUser.getUserName());
			assertTrue(databaseHelper.isUserBanned(testUser));
			databaseHelper.closeConnection();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
