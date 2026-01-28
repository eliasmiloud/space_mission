package it.eliasmiloud.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import it.eliasmiloud.configs.DatabaseConnection;
import it.eliasmiloud.exeptions.DatabaseExecption;
import it.eliasmiloud.models.Mission;

public class MissionRepository {

	public ArrayList<Mission> findAll() throws DatabaseExecption {
		String query = "SELECT * FROM missions";
		ArrayList<Mission> missions = new ArrayList<Mission>();
		try {
			Connection connection = DatabaseConnection.getConnection();
			Statement stmt = connection.createStatement();

			ResultSet results = stmt.executeQuery(query);

			while (results.next()) {
				int id = results.getInt("id");
				String name = results.getString("name");

				Mission mission = new Mission(id, name);
				missions.add(mission);
			}
		} catch (SQLException e) {
			throw new DatabaseExecption("Erroe db");
		}
		return missions;
	}

	public int deleteById(int id) throws DatabaseExecption {
		String query = "DELETE FROM missions WHERE id = ?";
		int affectedRows = 0;
		try {
			Connection connection = DatabaseConnection.getConnection();
			PreparedStatement stmt = connection.prepareStatement(query);

			stmt.setInt(1, id);
			affectedRows = stmt.executeUpdate();

		} catch (SQLException e) {
			throw new DatabaseExecption("Erroe db");

		}
		return affectedRows;
	}
	public void insert(String name) throws DatabaseExecption {
		String query = "INSERT INTO missions (name) VALUES (?)";
		
		try {
			Connection connection = DatabaseConnection.getConnection();
			PreparedStatement stmt = connection.prepareStatement(query);
			
			stmt.setString(1, name);
			stmt.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new DatabaseExecption("Erroe db");

		}
		
	}
	
	public int update(String name, int id) throws DatabaseExecption {
		String query = "UPDATE missions SET name= ? WHERE id=?";
		int affectedRows = 0;
		try {
			Connection connection = DatabaseConnection.getConnection();
			PreparedStatement stmt = connection.prepareStatement(query);
			
			stmt.setString(1, name);
			stmt.setInt(2, id);
			affectedRows = stmt.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new DatabaseExecption("Erroe db");

		}
		return affectedRows;
	}
}