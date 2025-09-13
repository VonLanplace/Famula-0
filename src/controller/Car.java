package controller;

import java.util.concurrent.Semaphore;

import model.Racer;

public class Car extends Thread {
	// private static int LAPTIME_MIN = 63000; // 1:03 min | 63 s
	// private static int LAPTIME_MAX = 110000; // 1:50 max | 110 s
	private static int LAPTIME_MIN = 1000; // 1 s
	private static int LAPTIME_MAX = 10000; // 5 s
	private static int NUM_LAPS = 3;
	private static int count = 0;

	private Semaphore mutexTeam;
	private Semaphore semaphore;
	private Semaphore mutexTerm;
	private int id;
	private static Racer[] list;
	private Racer racer;
	private int lapTime;

	public Car(int id, Racer[] list, Semaphore mutexTeam, Semaphore semaphore, Semaphore mutexTerm) {
		if (id < 0)
			id = 10000;
		this.id = id;
		this.racer = new Racer(id);
		this.lapTime = randomInt(LAPTIME_MIN, LAPTIME_MAX);
		this.racer.setBestLap(this.lapTime);
		Car.list = list;
		this.mutexTeam = mutexTeam;
		this.semaphore = semaphore;
		this.mutexTerm = mutexTerm;

	}

	public int randomInt(int min, int max) {
		return (int) ((Math.random() * (max - min + 1)) + min);
	}

	@Override
	public void run() {
		try {
			this.mutexTeam.acquire();
			go();
			Car.list[id] = this.racer;
		} catch (Exception e) {
			System.out.println(e.getMessage());
		} finally {
			this.mutexTeam.release();
		}
		count++;

		if (count >= 14) {
			end();
		}
	}

	private void printSafe() throws Exception {
		StringBuffer text = new StringBuffer();
		text.append(this.racer.getName()).append(" pilot for ").append(this.racer.getTeam());
		text.append(" did a ").append(this.lapTime / 1000).append("s lap!");
		try {
			this.mutexTerm.acquire();
			System.out.println(text.toString());
		} catch (Exception e) {
			throw e;
		} finally {
			this.mutexTerm.release();
		}
	}

	private void go() throws Exception {
		try {
			this.semaphore.acquire();
			for (int i = 0; i < NUM_LAPS; i++) {
				sleep(this.lapTime);
				printSafe();
				this.lapTime = randomInt(LAPTIME_MIN, LAPTIME_MAX);
				if (this.lapTime < racer.getBestLap()) {
					this.racer.setBestLap(this.lapTime);
				}
			}
		} catch (Exception e) {
			throw e;
		} finally {
			this.semaphore.release();
		}
	}

	private void end() {
		int size = list.length;
		for (int i = 0; i < size; i++) {
			for (int j = i + 1; j < size; j++) {
				if (list[i].getBestLap() > list[j].getBestLap()) {
					Racer aux = list[i];
					list[i] = list[j];
					list[j] = aux;
				}
			}
		}
		printList();
	}

	public void printList() {
		StringBuffer text = new StringBuffer("[");
		int size = list.length;
		for (int i = 0; i < size; i++) {
			text.append("\n\t");
			text.append(list[i].toString());
		}
		text.append("\n]");
		System.out.println(text.toString());
	}
}
