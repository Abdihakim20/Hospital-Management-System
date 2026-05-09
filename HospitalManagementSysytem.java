
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;
import java.util.ArrayList;

public class HospitalManagementSysytem implements Serializable {
	private static Hospital hospital;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		
		  hospital = new Hospital("City Hospital", "123 Health St.");

	        SwingUtilities.invokeLater(() -> {
	            JFrame loginFrame = new JFrame("Hospital Management System - Login");
	            loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	            loginFrame.setSize(400, 200);
	            centerFrame(loginFrame);

	            JPanel panel = new JPanel();
	            panel.setLayout(new GridLayout(3, 2));

	            JLabel userLabel = new JLabel("Username:");
	            JTextField userField = new JTextField();

	            JLabel passLabel = new JLabel("Password:");
	            JPasswordField passField = new JPasswordField();

	            JButton loginButton = new JButton("Login");

	            loginButton.addActionListener(e -> {
	                // Placeholder authentication
	                String username = userField.getText();
	                String password = new String(passField.getPassword());

	                if (username.equals("admin") && password.equals("password")) {
	                    loginFrame.dispose();
	                    showMainMenu();
	                } else {
	                    JOptionPane.showMessageDialog(loginFrame, "Invalid credentials.", "Error", JOptionPane.ERROR_MESSAGE);
	                }
	            });

	            panel.add(userLabel);
	            panel.add(userField);
	            panel.add(passLabel);
	            panel.add(passField);
	            panel.add(new JLabel());
	            panel.add(loginButton);

	            loginFrame.add(panel);
	            loginFrame.setVisible(true);
	        });
		

	}
	
	 private static void showMainMenu() {
	        JFrame mainFrame = new JFrame("Hospital Management System - Main Menu");
	        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        mainFrame.setSize(600, 400);
	        centerFrame(mainFrame);

	        JPanel panel = new JPanel();
	        panel.setLayout(new GridLayout(6, 2)); // Adjusted layout for additional button

	        JButton addPatientButton = new JButton("Add Patient");
	        JButton viewPatientsButton = new JButton("View Patients");
	        JButton addStaffButton = new JButton("Add Staff");
	        JButton viewStaffButton = new JButton("View Staff");
	        JButton addFloorButton = new JButton("Add Floor");
	        JButton viewFloorsButton = new JButton("View Floors");
	        JButton addRoomButton = new JButton("Add Room");
	        JButton viewRoomsButton = new JButton("View Rooms");
	        JButton saveDataButton = new JButton("Save Data");
	        JButton loadDataButton = new JButton("Load Data");
	        JButton backButton = new JButton("Back");

	        // Add Room Action
	        addRoomButton.addActionListener(e -> {
	            String roomNumberStr = JOptionPane.showInputDialog(mainFrame, "Enter Room Number:");
	            String floorNumberStr = JOptionPane.showInputDialog(mainFrame, "Enter Floor Number for the Room:");

	            if (roomNumberStr != null && floorNumberStr != null && !roomNumberStr.isEmpty() && !floorNumberStr.isEmpty()) {
	                try {
	                    int roomNumber = Integer.parseInt(roomNumberStr);
	                    int floorNumber = Integer.parseInt(floorNumberStr);

	                    Floor floor = hospital.getFloors().stream()
	                            .filter(f -> f.getFloorNumber() == floorNumber)
	                            .findFirst()
	                            .orElse(null);

	                    if (floor != null) {
	                        if (hospital.getRooms().stream().anyMatch(r -> r.getRoomNumber() == roomNumber)) {
	                            JOptionPane.showMessageDialog(mainFrame, "Room already exists.", "Error", JOptionPane.ERROR_MESSAGE);
	                        } else {
	                            Room newRoom = new Room(roomNumber, 0, floor);
	                            hospital.addRoom(newRoom);
	                            JOptionPane.showMessageDialog(mainFrame, "Room added successfully.");
	                        }
	                    } else {
	                        JOptionPane.showMessageDialog(mainFrame, "Floor not found. Please check the floor number.", "Error", JOptionPane.ERROR_MESSAGE);
	                    }
	                } catch (NumberFormatException ex) {
	                    JOptionPane.showMessageDialog(mainFrame, "Invalid number format.", "Error", JOptionPane.ERROR_MESSAGE);
	                }
	            } else {
	                JOptionPane.showMessageDialog(mainFrame, "Input canceled or empty.", "Warning", JOptionPane.WARNING_MESSAGE);
	            }
	        });

	        // View Rooms Action
	        viewRoomsButton.addActionListener(e -> {
	            StringBuilder roomsInfo = new StringBuilder("List of Rooms:\n");
	            for (Room room : hospital.getRooms()) {
	                roomsInfo.append("Room Number: ").append(room.getRoomNumber())
	                         .append(", Floor: ").append(room.getFloor().getFloorNumber())
	                         .append("\n");
	            }
	            JOptionPane.showMessageDialog(mainFrame, roomsInfo.toString(), "Rooms Information", JOptionPane.INFORMATION_MESSAGE);
	        });

	        // Add Patient Action
	        addPatientButton.addActionListener(e -> {
	            String name = JOptionPane.showInputDialog(mainFrame, "Enter Patient's First Name:");
	            String surName = JOptionPane.showInputDialog(mainFrame, "Enter Patient's Surname:");
	            String id = JOptionPane.showInputDialog(mainFrame, "Enter Patient's ID:");
	            String illness = JOptionPane.showInputDialog(mainFrame, "Enter Patient's Illness:");
	            String roomNumberStr = JOptionPane.showInputDialog(mainFrame, "Enter Room Number for the Patient:");

	            if (name != null && surName != null && id != null && illness != null && roomNumberStr != null) {
	                try {
	                    int roomNumber = Integer.parseInt(roomNumberStr);
	                    Room assignedRoom = hospital.getRooms().stream()
	                            .filter(r -> r.getRoomNumber() == roomNumber)
	                            .findFirst()
	                            .orElse(null);

	                    if (assignedRoom != null) {
	                        Patient newPatient = new Patient(name, surName, id, illness, assignedRoom);
	                        hospital.addPatient(newPatient);
	                        JOptionPane.showMessageDialog(mainFrame, "Patient added successfully.");
	                    } else {
	                        JOptionPane.showMessageDialog(mainFrame, "Room not found. Please create the room first.", "Error", JOptionPane.ERROR_MESSAGE);
	                    }
	                } catch (NumberFormatException ex) {
	                    JOptionPane.showMessageDialog(mainFrame, "Invalid room number format.", "Error", JOptionPane.ERROR_MESSAGE);
	                }
	            } else {
	                JOptionPane.showMessageDialog(mainFrame, "Operation canceled.", "Warning", JOptionPane.WARNING_MESSAGE);
	            }
	        });

	        // View Patients Action
	        viewPatientsButton.addActionListener(e -> {
	            StringBuilder patientsInfo = new StringBuilder("List of Patients:\n");
	            for (Patient patient : hospital.getPatients()) {
	                patientsInfo.append("Name: ").append(patient.getName())
	                            .append(" ").append(patient.getSurName())
	                            .append(", Illness: ").append(patient.getIllness())
	                            .append(", Room: ").append(patient.getRoom() != null ? patient.getRoom().getRoomNumber() : "N/A")
	                            .append("\n");
	            }
	            JOptionPane.showMessageDialog(mainFrame, patientsInfo.toString(), "Patients Information", JOptionPane.INFORMATION_MESSAGE);
	        });
	        
	        
	     // Add Staff Action
	        addStaffButton.addActionListener(e -> {
	            String name = JOptionPane.showInputDialog(mainFrame, "Enter Staff's First Name:");
	            String surName = JOptionPane.showInputDialog(mainFrame, "Enter Staff's Surname:");
	            String id = JOptionPane.showInputDialog(mainFrame, "Enter Staff's ID:");
	            String role = JOptionPane.showInputDialog(mainFrame, "Enter Staff's Role:");

	            if (name != null && surName != null && id != null && role != null) {
	                HospitalStaff newStaff = new HospitalStaff(name, surName, id, role);
	                hospital.addStaff(newStaff);
	                JOptionPane.showMessageDialog(mainFrame, "Staff added successfully.");
	            } else {
	                JOptionPane.showMessageDialog(mainFrame, "Operation canceled.", "Warning", JOptionPane.WARNING_MESSAGE);
	            }
	        });

	        // View Staff Action
	        viewStaffButton.addActionListener(e -> {
	            StringBuilder staffInfo = new StringBuilder("List of Hospital Staff:\n");
	            for (HospitalStaff staff : hospital.getStaff()) {
	                staffInfo.append("Name: ").append(staff.getName())
	                         .append(" ").append(staff.getSurName())
	                         .append(", Role: ").append(staff.getRole())
	                         .append("\n");
	            }
	            JOptionPane.showMessageDialog(mainFrame, staffInfo.toString(), "Staff Information", JOptionPane.INFORMATION_MESSAGE);
	        });

	        // Add Floor Action
	        addFloorButton.addActionListener(e -> {
	            String floorNumberStr = JOptionPane.showInputDialog(mainFrame, "Enter Floor Number:");
	            String roomCountStr = JOptionPane.showInputDialog(mainFrame, "Enter Number of Rooms on this Floor:");

	            if (floorNumberStr != null && roomCountStr != null && !floorNumberStr.isEmpty() && !roomCountStr.isEmpty()) {
	                try {
	                    int floorNumber = Integer.parseInt(floorNumberStr);
	                    int roomCount = Integer.parseInt(roomCountStr);
	                    hospital.addFloor(new Floor(floorNumber, roomCount));
	                    JOptionPane.showMessageDialog(mainFrame, "Floor added successfully.");
	                } catch (NumberFormatException ex) {
	                    JOptionPane.showMessageDialog(mainFrame, "Invalid number format.", "Error", JOptionPane.ERROR_MESSAGE);
	                }
	            } else {
	                JOptionPane.showMessageDialog(mainFrame, "Input canceled or empty.", "Warning", JOptionPane.WARNING_MESSAGE);
	            }
	        });

	        // View Floors Action
	        viewFloorsButton.addActionListener(e -> {
	            StringBuilder floorsInfo = new StringBuilder("Hospital Floors:\n");
	            for (Floor floor : hospital.getFloors()) {
	                floorsInfo.append("Floor ").append(floor.getFloorNumber())
	                          .append(" with ").append(floor.getNumberOFRooms())
	                          .append(" rooms.\n");
	            }
	            JOptionPane.showMessageDialog(mainFrame, floorsInfo.toString(), "Floors Information", JOptionPane.INFORMATION_MESSAGE);
	        });


	        // Save Data Action
	        saveDataButton.addActionListener(e -> {
	            try {
	                String fileName = JOptionPane.showInputDialog(mainFrame, "Enter file name to save data:");
	                if (fileName != null && !fileName.isEmpty()) {
	                    hospital.saveToFile(fileName);
	                    JOptionPane.showMessageDialog(mainFrame, "Data saved successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
	                } else {
	                    JOptionPane.showMessageDialog(mainFrame, "Invalid file name.", "Error", JOptionPane.ERROR_MESSAGE);
	                }
	            } catch (IOException ex) {
	                JOptionPane.showMessageDialog(mainFrame, "Error saving data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
	            }
	        });
	        
	        // load from a file
	        loadDataButton.addActionListener(e -> {
	            try {
	                String fileName = JOptionPane.showInputDialog(mainFrame, "Enter file name to load data:");
	                if (fileName != null && !fileName.isEmpty()) {
	                    hospital = Hospital.loadFromFile(fileName);
	                    JOptionPane.showMessageDialog(mainFrame, "Data loaded successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
	                } else {
	                    JOptionPane.showMessageDialog(mainFrame, "Invalid file name.", "Error", JOptionPane.ERROR_MESSAGE);
	                }
	            } catch (IOException | ClassNotFoundException ex) {
	                JOptionPane.showMessageDialog(mainFrame, "Error loading data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
	            }
	        });


	        // Back Button Action
	        backButton.addActionListener(e -> mainFrame.dispose());

	        // Add buttons to the panel
	        panel.add(addPatientButton);
	        panel.add(viewPatientsButton);
	        panel.add(addStaffButton);
	        panel.add(viewStaffButton);
	        panel.add(addFloorButton);
	        panel.add(viewFloorsButton);
	        panel.add(addRoomButton);
	        panel.add(viewRoomsButton);
	        panel.add(saveDataButton);
	        panel.add(loadDataButton);
	        panel.add(backButton);

	        mainFrame.add(panel);
	        mainFrame.setVisible(true);
	    }

	    private static void centerFrame(JFrame frame) {
	        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
	        int x = (screenSize.width - frame.getWidth()) / 2;
	        int y = (screenSize.height - frame.getHeight()) / 2;
	        frame.setLocation(x, y);
	    }

}
