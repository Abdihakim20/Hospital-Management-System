import java.io.Serializable;

public class Floor implements Serializable {

	 private int floorNumber;
	 private int NumberOFRooms;
	 
	 
	public Floor(int floorNumber, int numberOFRooms) {
		
		this.floorNumber = floorNumber;
		this.NumberOFRooms = numberOFRooms;
	}


	public int getFloorNumber() {
		return floorNumber;
	}


	public void setFloorNumber(int floorNumber) {
		this.floorNumber = floorNumber;
	}


	public int getNumberOFRooms() {
		return NumberOFRooms;
	}


	
	
	 
	 

}


