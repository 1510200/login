package com.ems_ak.model;

import java.sql.ResultSet;

public interface DBService {
	public void connectDB();
	public boolean VerifyLogin(String email,String password);
	public int getUserBYEmail(String email);
	public int saveRegistration(String name,String course,String email,String mobile,int userId);
	public ResultSet getRegistrationsByUserId(int userId);
	public void deleteRegistrationById(int id);
	public ResultSet getRegistrationsById(int id);
	public String updateRegistrationData(int id, String name, String course, String email, String mobile, int user_Id);
	


}
