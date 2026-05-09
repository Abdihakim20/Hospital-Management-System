import java.io.Serializable;

public class Room implements Serializable  {

	private static final int maxNumberOfPatients = 4;

	private int roomNumber;
	private int numberOfPatients;
	private Floor floor;
	
	public Room(int roomNumber, int numberOfPatients, Floor floor) {
		
		if (numberOfPatients>maxNumberOfPatients || numberOfPatients<0) {
			System.out.println("The number of patients exceed the limit or Invalid");
		}
		else {
		this.roomNumber = roomNumber;
		
		this.numberOfPatients = numberOfPatients;
		this.floor = floor;
		}
	}



	// room number
	public int getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(int roomNumber) {
		this.roomNumber = roomNumber;
	}

	
	// floor
	public Floor getFloor() {
		return floor;
	}

	
	public void setFloor(Floor floor) {
		this.floor = floor;
	}



	// number of patients
	public int getNumberOfPatients() {
		return numberOfPatients;
	}

	public void setNumberOfPatients(int numberOfPatients) {
		if (numberOfPatients>maxNumberOfPatients || numberOfPatients<0) {
			System.out.println("The number of patients exceed the limit or Invalid");
		}
		
		this.numberOfPatients = numberOfPatients;
	}
	


	// get maximum number of patients
	public static int getMaxnumberofpatients() {
		return maxNumberOfPatients;
	}
	
	
	//check 
	public boolean isFull() {
		return maxNumberOfPatients==numberOfPatients;
	}
	
	
	
	


}



