package main;

import java.util.ArrayList;

public class Map {
	int[][] baseMap;
	int[][] extraMap;
	ArrayList<Room> rooms;
	
	public Map() {
		rooms = new ArrayList<Room>();
	}
	
	public int[][] getBaseMap() {
		return baseMap;
	}

	public void setBaseMap(int[][] baseMap) {
		this.baseMap = baseMap;
	}

	public int[][] getExtraMap() {
		return extraMap;
	}

	public void setExtraMap(int[][] extraMap) {
		this.extraMap = extraMap;
	}

	public ArrayList<Room> getRooms() {
		return rooms;
	}

	public void addRoom(Room r) {
		rooms.add(r);
	}

	public void setRooms(ArrayList<Room> rooms) {
		this.rooms = rooms;
	}
}