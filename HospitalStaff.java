import java.io.Serializable;

public class HospitalStaff extends Person implements Serializable  {

		private String ID;
		private String role;
		
		
		public HospitalStaff(String name, String surName, String iD, String role) {
			super(name, surName);
			ID = iD;
			this.role = role;
		}


		// ID
		public String getID() {
			return ID;
		}


		public void setID(String iD) {
			ID = iD;
		}

		
		//Role
		public String getRole() {
			return role;
		}


		public void setRole(String role) {
			this.role = role;
		}
		
		
		
		

}
