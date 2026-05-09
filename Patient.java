import java.io.Serializable;

public class Patient extends Person implements Serializable {

	private String ID;
	private String illness;
	private Room room;
	
	
	public Patient(String name, String surName, String iD, String illness, Room room) {
		super(name, surName);
		ID = iD;
		this.illness = illness;
		this.room = room;
	}


	
	//ID
	public String getID() {
		return ID;
	}


	// Illness
	public String getIllness() {
		return illness;
	}


	public void setIllness(String illness) {
		this.illness = illness;
	}


	
	//room
	public Room getRoom() {
		return room;
	}


	public void setRoom(Room room) {
		this.room = room;
	}
	
	
	
	
	
	
	

}
