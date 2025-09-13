package controller;

import java.util.concurrent.Semaphore;

import model.Racer;

public class Race {
	public Race() {
		super();
	}

	public void exec() {
		Semaphore mutexTeam1 = new Semaphore(1);
		Semaphore mutexTeam2 = new Semaphore(1);
		Semaphore mutexTeam3 = new Semaphore(1);
		Semaphore mutexTeam4 = new Semaphore(1);
		Semaphore mutexTeam5 = new Semaphore(1);
		Semaphore mutexTeam6 = new Semaphore(1);
		Semaphore mutexTeam7 = new Semaphore(1);
		Semaphore semaphore = new Semaphore(5);
		Semaphore mutexTerm = new Semaphore(1);

		Racer[] list = new Racer[14];

		for (int i = 0; i < 14; i++) {
			list[i] = new Racer();
			Car c;
			switch (i) {
			case 0:
			case 1:
				c = new Car(i, list, mutexTeam1, semaphore, mutexTerm);
				break;
			case 2:
			case 3:
				c = new Car(i, list, mutexTeam2, semaphore, mutexTerm);
				break;
			case 4:
			case 5:
				c = new Car(i, list, mutexTeam3, semaphore, mutexTerm);
				break;
			case 6:
			case 7:
				c = new Car(i, list, mutexTeam4, semaphore, mutexTerm);
				break;
			case 8:
			case 9:
				c = new Car(i, list, mutexTeam5, semaphore, mutexTerm);
				break;
			case 10:
			case 11:
				c = new Car(i, list, mutexTeam6, semaphore, mutexTerm);
				break;
			case 12:
			case 13:
				c = new Car(i, list, mutexTeam7, semaphore, mutexTerm);
				break;
			default:
				c = new Car(i, list, mutexTeam1, semaphore, mutexTerm);
			}
			c.start();
		}
	}
}
