import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;
import java.util.ArrayList;
public class Hospital implements Serializable {

	 private String name;
	 private String address;
	 private ArrayList<Floor> floors;
	 private ArrayList<Patient> patients;
	 private ArrayList<HospitalStaff> staff;
	 private ArrayList<Room> rooms;
	 
	 
	public Hospital(String name, String address) {
	
		this.name = name;
		this.address = address;
		this.floors = new ArrayList<>();
		this.patients = new ArrayList<>();
		this.staff = new ArrayList<>();
		this.rooms = new ArrayList<>();
	    
	}

	//rooms
	public ArrayList<Room> getRooms() {
		return rooms;
	}


	public void addRoom(Room rooms) {
		this.rooms .add(rooms);
	}


	// patients
	public ArrayList<Patient> getPatients() {
		return patients;
	}


	public void addPatient(Patient p) {
		patients.add(p);
	}


	//hospital staff
	public ArrayList<HospitalStaff> getStaff() {
		return staff;
	}


	public void addStaff(HospitalStaff s) {
		staff.add(s);
	}


	
	//name
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}

	
	//address
	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	//floors
	public ArrayList<Floor> getFloors() {
		return floors;
	}


	public void addFloor(Floor floor) {
        floors.add(floor);
    }
	
	 public void saveToFile(String fileName) throws IOException {
	        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
	            out.writeObject(this);
	        }
	    }

	    public static Hospital loadFromFile(String fileName) throws IOException, ClassNotFoundException {
	        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
	            return (Hospital) in.readObject();
	        }
	    }

}














