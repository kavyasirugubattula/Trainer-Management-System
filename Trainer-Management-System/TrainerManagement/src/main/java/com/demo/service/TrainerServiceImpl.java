
package com.demo.service;

import java.sql.SQLException;
import java.util.List;

import com.demo.dao.TrainerDAO;
import com.demo.dao.TrainerDAOImpl;
import com.demo.exception.DuplicateTrainerException;
import com.demo.exception.InvalidCredentialsException;
import com.demo.exception.TrainerException;
import com.demo.exception.TrainerNotFoundException;
import com.demo.model.Trainer;

public class TrainerServiceImpl implements TrainerService {
    TrainerDAO dao = new TrainerDAOImpl();
    private void validate(Trainer trainer, boolean register) throws TrainerException {
        if (trainer == null) {
            throw new TrainerException("Trainer details cannot be null");
        }
        if (trainer.getTrainerName() == null || trainer.getTrainerName().trim().length() < 3) {
            throw new TrainerException("Full name should be at least 3 characters");
        }
        if (trainer.getEmail() == null || !trainer.getEmail().trim().matches("[A-Za-z0-9+._-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}")) {
            throw new TrainerException("Please enter a valid email address");
        }
        if (register && (trainer.getPassword() == null || trainer.getPassword().length() < 8)) {
            throw new TrainerException("Password must have minimum 8 characters");
        }
        if (trainer.getContactNumber() == null || !trainer.getContactNumber().matches("[6-9][0-9]{9}")) {
            throw new TrainerException("Contact number must be valid");
        }
        if (trainer.getTechnicalSkills() == null || trainer.getTechnicalSkills().isBlank()) {
            throw new TrainerException("Technical skills are required");
        }
        if (trainer.getExperience() < 0 || trainer.getExperience() > 50) {
            throw new TrainerException("Experience must be between 0 and 50 years");
        }
        if (trainer.getQualification() == null || trainer.getQualification().isBlank()) {
            throw new TrainerException("Qualification is required");
        }
    }

    public boolean isDuplicateKey(Exception e) {
        Throwable current = e;
        while (current != null) {
            if (current instanceof SQLException) {
                SQLException sql = (SQLException) current;
                if ("23000".equals(sql.getSQLState())) {
                    return true;
                }
            }
            current = current.getCause();
        }
        return false;
    }

    @Override
    public boolean register(Trainer trainer) throws DuplicateTrainerException, TrainerException {
        try {
            validate(trainer, true);
            trainer.setEmail(trainer.getEmail().trim().toLowerCase());
            if (dao.findByEmail(trainer.getEmail()) != null) {
                throw new DuplicateTrainerException("Email already exists");
            }
            if (trainer.getRole() == null || trainer.getRole().isBlank()) {
                trainer.setRole("TRAINER");
            }
            return dao.register(trainer);
        }
        catch (DuplicateTrainerException e) {
            throw e;
        }
        catch (TrainerException e) {
            throw e;
        }
        catch (Exception e) {
            if (isDuplicateKey(e)) {
                throw new DuplicateTrainerException("Email is already registered");
            }
            throw new TrainerException("Registration failed", e);
        }
    }

    @Override
    public Trainer login(String email, String password) throws InvalidCredentialsException, TrainerException {
        try {
            if (email == null || password == null || email.isBlank() || password.isBlank()) {
                throw new InvalidCredentialsException("Please enter email and password");
            }
            Trainer trainer = dao.findByEmail(email.trim().toLowerCase());
            if (trainer == null || trainer.getPassword() == null || !password.equals(trainer.getPassword())) {
                throw new InvalidCredentialsException("Invalid email or password");
            }
            trainer.setPassword(null);
            return trainer;
        }
        catch (InvalidCredentialsException e) {
            throw e;
        }
        catch (Exception e) {
            throw new TrainerException("Login failed. Please try again.", e);
        }
    }

    @Override
    public List<Trainer> getAllTrainers() throws TrainerException {
        try {
            return dao.getAllTrainers();
        }
        catch (Exception e) {
            throw new TrainerException("Unable to fetch trainers", e);
        }
    }

    @Override
    public Trainer getTrainerById(int id) throws TrainerNotFoundException, TrainerException {
        try {
            Trainer trainer = dao.getTrainerById(id);
            if (trainer == null) {
                throw new TrainerNotFoundException("Trainer record not found");
            }
            return trainer;
        }
        catch (TrainerNotFoundException e) {
            throw e;
        }
        catch (Exception e) {
            throw new TrainerException("Unable to fetch trainer", e);
        }
    }

    @Override
    public boolean updateTrainer(Trainer trainer) throws DuplicateTrainerException, TrainerNotFoundException, TrainerException {
        try {
            validate(trainer, false);
            trainer.setEmail(trainer.getEmail().trim().toLowerCase());
            if (dao.isEmailExist(trainer.getEmail(), trainer.getTrainerId())) {
                throw new DuplicateTrainerException("This email belongs to another trainer");
            }
            if (!dao.updateTrainer(trainer)) {
                throw new TrainerNotFoundException("Trainer not found");
            }
            return true;
        }
        catch (DuplicateTrainerException e) {
            throw e;
        }
        catch (TrainerNotFoundException e) {
            throw e;
        }
        catch (TrainerException e) {
            throw e;
        }
        catch (Exception e) {
            if (isDuplicateKey(e)) {
                throw new DuplicateTrainerException("Email is already registered");
            }
            throw new TrainerException("Update failed", e);
        }
    }

    @Override
    public boolean deleteTrainer(int id) throws TrainerNotFoundException, TrainerException {
        try {
            if (!dao.deleteTrainer(id)) {
                throw new TrainerNotFoundException("Trainer not found");
            }
            return true;
        }
        catch (TrainerNotFoundException e) {
            throw e;
        }
        catch (Exception e) {
            throw new TrainerException("Deletion failed", e);
        }
    }

    @Override
    public boolean isEmailExist(String email, int excludeId) throws TrainerException {
        try {
            if (email == null || email.isBlank()) {
                throw new TrainerException("Email cannot be empty");
            }
            return dao.isEmailExist(email.trim().toLowerCase(), excludeId);
        }
        catch (TrainerException e) {
            throw e;
        }
        catch (Exception e) {
            throw new TrainerException("Unable to check email", e);
        }
    }

    @Override
    public int getTotalTrainers() throws TrainerException {
        try {
            return dao.getTotalTrainers();
        }
        catch (Exception e) {
            throw new TrainerException("Unable to fetch trainer count", e);
        }
    }

    @Override
    public List<Trainer> searchTrainers(String keyword) throws TrainerException {
        try {
            if (keyword == null || keyword.isBlank()) {
                throw new TrainerException("Search keyword cannot be empty");
            }
            return dao.searchTrainers(keyword.trim());
        }
        catch (TrainerException e) {
            throw e;
        }
        catch (Exception e) {
            throw new TrainerException("Unable to fetch trainer data", e);
        }
    }

    @Override
    public Trainer findByEmail(String email) throws TrainerNotFoundException, TrainerException {
        try {
            if (email == null || email.isBlank()) {
                throw new TrainerException("Email cannot be empty");
            }
            Trainer trainer = dao.findByEmail(email.trim().toLowerCase());
            if (trainer == null) {
                throw new TrainerNotFoundException("Trainer not found");
            }
            return trainer;
        }
        catch (TrainerNotFoundException e) {
            throw e;
        }
        catch (TrainerException e) {
            throw e;
        }
        catch (Exception e) {
            throw new TrainerException("Fetching trainer by email failed", e);
        }
    }
}
