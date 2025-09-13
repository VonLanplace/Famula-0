package model;

public class Racer {
	private String name;
	private String team;
	private int bestLap;

	public Racer() {
		super();
	}

	public Racer(int id) {
		this.setName(id);
		this.setTeam(id);
		this.bestLap = 0;
	}

	public void setBestLap(int bestLap) {
		this.bestLap = bestLap;
	}

	public int getBestLap() {
		return bestLap;
	}

	private void setName(int id) {
		switch (id) {
		case 0 -> this.name = "Max Verstappen";
		case 1 -> this.name = "Sergio Pérez";
		case 2 -> this.name = "Lewis Hamilton";
		case 3 -> this.name = "George Russell";
		case 4 -> this.name = "Charles Leclerc";
		case 5 -> this.name = "Carlos Sainz";
		case 6 -> this.name = "Lando Norris";
		case 7 -> this.name = "Oscar Piastri";
		case 8 -> this.name = "Fernando Alonso";
		case 9 -> this.name = "Lance Stroll";
		case 10 -> this.name = "Esteban Ocon";
		case 11 -> this.name = "Pierre Gasly";
		case 12 -> this.name = "Alexander Albon";
		case 13 -> this.name = "Logan Sargeant";
		default -> this.name = "Unknown Pilot";
		}
	}

	public String getName() {
		return name;
	}

	private void setTeam(int id) {
		switch (id) {
		case 0 -> this.team = "Red Bull Racing";
		case 1 -> this.team = "Red Bull Racing";
		case 2 -> this.team = "Mercedes";
		case 3 -> this.team = "Mercedes";
		case 4 -> this.team = "Ferrari";
		case 5 -> this.team = "Ferrari";
		case 6 -> this.team = "McLaren";
		case 7 -> this.team = "McLaren";
		case 8 -> this.team = "Aston Martin";
		case 9 -> this.team = "Aston Martin";
		case 10 -> this.team = "Alpine";
		case 11 -> this.team = "Alpine";
		case 12 -> this.team = "Williams";
		case 13 -> this.team = "Williams";
		default -> this.team = "Unknown Team";
		}
	}

	public String getTeam() {
		return team;
	}

	@Override
	public String toString() {
		int min = this.bestLap / 1000;
		int sec = min % 60;
		min /= 60;
		StringBuffer text = new StringBuffer();
		text.append(String.format("%02d", min)).append(":").append(String.format("%02d", sec)).append(" | ");
		text.append(this.team).append(" - ").append(this.name).append("|");
		return text.toString();
	}
}
