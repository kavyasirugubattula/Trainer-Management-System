
package com.demo.service;

import java.util.List;

import com.demo.exception.DuplicateTrainerException;
import com.demo.exception.InvalidCredentialsException;
import com.demo.exception.TrainerException;
import com.demo.exception.TrainerNotFoundException;
import com.demo.model.Trainer;

public interface TrainerService {

    boolean register(Trainer trainer) throws DuplicateTrainerException, TrainerException;

    Trainer login(String email, String password) throws InvalidCredentialsException, TrainerException;

    List<Trainer> getAllTrainers() throws TrainerException;

    Trainer getTrainerById(int id) throws TrainerNotFoundException, TrainerException;

    boolean updateTrainer(Trainer trainer) throws DuplicateTrainerException, TrainerNotFoundException, TrainerException;

    boolean deleteTrainer(int id) throws TrainerNotFoundException, TrainerException;

    boolean isEmailExist(String email, int excludeId) throws TrainerException;

    int getTotalTrainers() throws TrainerException;

    List<Trainer> searchTrainers(String keyword) throws TrainerException;

    Trainer findByEmail(String email) throws TrainerNotFoundException, TrainerException;
}
