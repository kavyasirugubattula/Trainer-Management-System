package com.demo.model;

public class Trainer {
	private int trainerId;
	private String trainerName;
	private String email;
	private String technicalSkills;
	private int experience;
	private String password;
	private String contactNumber;
	private String qualification;
	private String role;
	public Trainer() {
		// TODO Auto-generated constructor stub
	}
	public Trainer(String trainerName, String email, String technicalSkills, int experience, String contactNumber,
			String qualification,String password) {
		super();
		this.trainerName = trainerName;
		this.email = email;
		this.technicalSkills = technicalSkills;
		this.experience = experience;
		this.contactNumber = contactNumber;
		this.qualification = qualification;
		this.password=password;
	}
	public int getTrainerId() {
		return trainerId;
	}
	public void setTrainerId(int trainerId) {
		this.trainerId = trainerId;
	}
	public String getTrainerName() {
		return trainerName;
	}
	public void setTrainerName(String trainerName) {
		this.trainerName = trainerName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getTechnicalSkills() {
		return technicalSkills;
	}
	public void setTechnicalSkills(String technicalSkills) {
		this.technicalSkills = technicalSkills;
	}
	public int getExperience() {
		return experience;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
	public String getQualification() {
		return qualification;
	}
	public void setQualification(String qualification) {
		this.qualification = qualification;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getPassword() {
		return password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	@Override
	public String toString() {
		return "Trainer [trainerId=" + trainerId + ", trainerName=" + trainerName + ", email=" + email
				+ ", technicalSkills=" + technicalSkills + ", experience=" + experience + ", password=" + password
				+ ", contactNumber=" + contactNumber + ", qualification=" + qualification + ", role=" + role + "]";
	}

}
