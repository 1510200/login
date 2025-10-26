package com.ems_ak.model;

import java.sql.*;


public class DBServiceIMPL implements DBService {
	private Connection con;
	private Statement stam;

	@Override
	public void connectDB() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/emsdb", "root", "atul1510");
			
			stam = con.createStatement( );
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public boolean VerifyLogin(String email, String password) {
		try {
			ResultSet result = stam.executeQuery("select * from user where email='"+email+"' and password='"+password+"'");
			return result.next();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return false;
	}

	@Override
	public int getUserBYEmail(String email) {
		try {
			ResultSet result = stam.executeQuery("select * from user where email='"+email+"'");
			if (result.next()) {
				int userId=result.getInt(1);
				return userId;
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return 0;
	}

	@Override
	public int saveRegistration(String name, String course, String email, String mobile, int userId) {
		try {
			stam.executeUpdate("insert into registration (name,course,email,mobile,user_id) value('"+name+"','"+course+"','"+email+"','"+mobile+"','"+userId+"')");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return 0;
	}

	public ResultSet getRegistrationsByUserId(int userId) {
		try {
			ResultSet result = stam.executeQuery("select * from registration where user_id='"+userId+"'");
			return result;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}

	public void deleteRegistrationById(int id) {
		try {
			stam.executeUpdate("Delete from registration where id='"+id+"'");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ResultSet getRegistrationsById(int id) {
		try {
			ResultSet result= stam.executeQuery("select * from registration where id='"+id+"'");
			return result;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}

	public String updateRegistrationData(int id, String name, String course, String email, String mobile, int user_Id) {
		String query = "UPDATE registration SET name = ?, course = ?, email = ?, mobile = ?, user_Id = ? WHERE id = ?";
	    
	    try (PreparedStatement pstmt = con.prepareStatement(query)) {
	        pstmt.setString(1, name);
	        pstmt.setString(2, course);
	        pstmt.setString(3, email);
	        pstmt.setString(4, mobile);
	        pstmt.setInt(5, user_Id);
	        pstmt.setInt(6, id);
	        
	        int rowsUpdated = pstmt.executeUpdate();
	        pstmt.close();
	        return "Rows updated: " + rowsUpdated ;
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	return null;
	}

	

}
