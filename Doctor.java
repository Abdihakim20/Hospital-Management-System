import java.io.Serializable;

public class Doctor extends HospitalStaff implements Serializable {

    private String specialty;

	public Doctor(String name, String surName, String iD, String specialty) {
		super(name, surName, iD, "Doctor");
		this.specialty = specialty;
	}

	
	// specialty
	public String getSpecialty() {
		return specialty;
	}

	public void setSpecialty(String specialty) {
		this.specialty = specialty;
	}
	
	
    
    


}





