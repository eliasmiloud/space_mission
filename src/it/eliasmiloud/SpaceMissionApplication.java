package it.eliasmiloud;

import java.nio.file.DirectoryNotEmptyException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import it.eliasmiloud.configs.DatabaseConnection;
import it.eliasmiloud.constants.MessageConstant;
import it.eliasmiloud.exeptions.DatabaseExecption;
import it.eliasmiloud.exeptions.EmptyResultException;
import it.eliasmiloud.exeptions.RecordNotFoundExeptions;
import it.eliasmiloud.models.Mission;
import it.eliasmiloud.services.MissionService;

public class SpaceMissionApplication {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		boolean isRunning = true;
		MissionService missionService = new MissionService();

		while (isRunning) {
			System.out.println("--MENU--");
			System.out.println("1) Visualizza Missioni:");
			System.out.println("2) Cancella Missione");
			System.out.println("3) Inserisci Missione");
			System.out.println("4) Modifica Missione");
			System.out.println("0) Esci");

			try {

				int choose = scanner.nextInt();
				scanner.nextLine();
				MissionService service = new MissionService();

				switch (choose) {
				case 1 -> {
					ArrayList<Mission> missions = new ArrayList<>();

					missions = service.getMissions();

					for (int i = 0; i < missions.size(); i++) {
						System.out.println(missions.get(i).toString());
					}

				}

				case 2 -> {

					System.out.println("Inserisci id missione da cancellare: ");

					int id = scanner.nextInt();

					scanner.nextLine();

					missionService.deleteById(id);
					System.out.println("Missione " + id + " cancellata con successo");

				}
				case 3 -> {
					System.out.println("inserisci il nome della missione");
					String name = scanner.nextLine();
					missionService.insert(name);
					System.out.println("Missione " + name + " inserita con successo");
				}
				case 4 -> {

					System.out.println("inserisci id della missione da modificare");
					int id = scanner.nextInt();
					scanner.nextLine();

					System.out.println("inserisci il nome della missione da modificare");
					String n = scanner.nextLine();

					missionService.update(n, id);
					System.out.println(String.format(MessageConstant.MISSION_UPDATE_OK, id, n));

				}
				case 0 -> {
					isRunning = false;
				}
				
				default -> System.out.println("Opzione non valida"); // solo se ho un opzione sola posso fare senza graffe
				
				} // chiude switch
			} // chiude il try
		 	  catch (RecordNotFoundExeptions | EmptyResultException | DatabaseExecption e) {
				System.out.println(e.getMessage());
			} 
			catch (InputMismatchException e) {
				System.out.println("Input non valido");
				scanner.nextLine();
			}
			
			catch (Exception e) {
				System.out.println("errore");
			}
		} // chiude il while
		scanner.close();
	} // chiude il main

}