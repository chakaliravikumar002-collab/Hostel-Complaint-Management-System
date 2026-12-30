package model;

import java.sql.Timestamp;

public class Staff {

	 private int staffId;
	    private String name;
	    private String email;
	    private String passwordHash;
	    private String phone;
	    private String specialization;
	    private Timestamp createdAt;

	    public Staff() {
	    }

	    public Staff(int staffId, String name, String email,
	                 String passwordHash, String phone,
	                 String specialization, Timestamp createdAt) {

	        this.staffId = staffId;
	        this.name = name;
	        this.email = email;
	        this.passwordHash = passwordHash;
	        this.phone = phone;
	        this.specialization = specialization;
	        this.createdAt = createdAt;
	    }

	    public int getStaffId() {
	        return staffId;
	    }

	    public void setStaffId(int staffId) {
	        this.staffId = staffId;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getPasswordHash() {
	        return passwordHash;
	    }

	    public void setPasswordHash(String passwordHash) {
	        this.passwordHash = passwordHash;
	    }

	    public String getPhone() {
	        return phone;
	    }

	    public void setPhone(String phone) {
	        this.phone = phone;
	    }

	    public String getSpecialization() {
	        return specialization;
	    }

	    public void setSpecialization(String specialization) {
	        this.specialization = specialization;
	    }

	    public Timestamp getCreatedAt() {
	        return createdAt;
	    }

	    public void setCreatedAt(Timestamp createdAt) {
	        this.createdAt = createdAt;
	    }
}
