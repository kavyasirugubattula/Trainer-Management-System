
package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.demo.model.Trainer;
import com.demo.util.DBConnection;

public class TrainerDAOImpl implements TrainerDAO {

    @Override
    public boolean register(Trainer trainer) throws Exception {
        String sql = "insert into trainer(trainerName,email,technicalSkills,experience,contactNumber,qualification,password,role) values (?,?,?,?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, trainer.getTrainerName());
            ps.setString(2, trainer.getEmail());
            ps.setString(3, trainer.getTechnicalSkills());
            ps.setInt(4, trainer.getExperience());
            ps.setString(5, trainer.getContactNumber());
            ps.setString(6, trainer.getQualification());
            ps.setString(7, trainer.getPassword());
            ps.setString(8, trainer.getRole() == null ? "TRAINER" : trainer.getRole());

            return ps.executeUpdate() > 0;
        }
    }


	@Override
	public Trainer findByEmail(String email) throws Exception {
	    String sql = "select * from trainer where email=?";
	
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {
	
	        ps.setString(1, email);
	
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                Trainer trainer = mapTrainer(rs);
	                trainer.setPassword(rs.getString("password"));
	                return trainer;
	            }
	        }
	    }
	
	    return null;
	}


    private Trainer mapTrainer(ResultSet rs) throws SQLException {
        Trainer trainer = new Trainer();

        trainer.setTrainerId(rs.getInt("trainerId"));
        trainer.setTrainerName(rs.getString("trainerName"));
        trainer.setEmail(rs.getString("email"));
        trainer.setTechnicalSkills(rs.getString("technicalSkills"));
        trainer.setExperience(rs.getInt("experience"));
        trainer.setContactNumber(rs.getString("contactNumber"));
        trainer.setQualification(rs.getString("qualification"));
        trainer.setRole(rs.getString("role"));

        return trainer;
    }

    @Override
    public List<Trainer> getAllTrainers() throws Exception {
        List<Trainer> list = new ArrayList<>();
        String sql = "select * from trainer";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapTrainer(rs));
            }
        }
        return list;
    }

    @Override
    public Trainer getTrainerById(int id) throws Exception {
        String sql = "select * from trainer where trainerId=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapTrainer(rs);
                }
            }
        }
        return null;
    }

    @Override
    public boolean updateTrainer(Trainer trainer) throws Exception {
        String sql = "update trainer set trainerName=?,email=?,technicalSkills=?,experience=?,contactNumber=?,qualification=? where trainerId=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, trainer.getTrainerName());
            ps.setString(2, trainer.getEmail());
            ps.setString(3, trainer.getTechnicalSkills());
            ps.setInt(4, trainer.getExperience());
            ps.setString(5, trainer.getContactNumber());
            ps.setString(6, trainer.getQualification());
            ps.setInt(7, trainer.getTrainerId());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteTrainer(int id) throws Exception {
        String sql = "delete from trainer where trainerId=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean isEmailExist(String email, int excludeId) throws Exception {
        String sql = "select trainerId from trainer where email=? and trainerId<>?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setInt(2, excludeId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public int getTotalTrainers() throws Exception {
        String sql = "select count(*) from trainer";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 0;
    }

    @Override
    public List<Trainer> searchTrainers(String keyword) throws Exception {
        List<Trainer> trainers = new ArrayList<>();
        String sql = "select * from trainer where trainerName like ? or email like ? or technicalSkills like ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ps.setString(3, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    trainers.add(mapTrainer(rs));
                }
            }
        }
        return trainers;
    }
}
