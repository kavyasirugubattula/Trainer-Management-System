package com.demo.dao;

import java.util.List;

import com.demo.model.Trainer;

public interface TrainerDAO {
	boolean register(Trainer trainer ) throws Exception;

	Trainer findByEmail(String email) throws Exception;

	List<Trainer> getAllTrainers() throws Exception;

	Trainer getTrainerById(int id) throws Exception;

	boolean updateTrainer(Trainer trainer) throws Exception;

	boolean deleteTrainer(int id) throws Exception;

	boolean isEmailExist(String email,int excludeId) throws Exception;

	int getTotalTrainers() throws Exception;

	List<Trainer> searchTrainers(String keyword) throws Exception;

}
