package application;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Exemple_Menus extends Application {
	private TextArea txtContenu;

	String[] nomsPolices = { "Petite police (10px)", "Police normale (12px)", "Grande police (14px)" };
	int[] taillesPolices = { 10, 12, 14 };
	RadioMenuItem[] policeMnuItems = new RadioMenuItem[nomsPolices.length];

	private Menu creerMenuAffichage() {
		Menu menuAffichage = new Menu("_Affichage"); // Alt+A

		CheckMenuItem mnuItemRetourLigne = new CheckMenuItem("_Retour à la ligne");
		txtContenu.setWrapText(true);
		mnuItemRetourLigne.setSelected(true);

		mnuItemRetourLigne.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent e) {
				txtContenu.setWrapText(mnuItemRetourLigne.isSelected());
			}
		});

		Menu menuTaille = new Menu("Taille de police");

		ToggleGroup groupePolice = new ToggleGroup();

		GestionPolice gestionPolice = new GestionPolice();
		
		for (int i = 0; i < nomsPolices.length; i++) {
			int index = i;
			RadioMenuItem police = new RadioMenuItem(nomsPolices[i]);
			police.setToggleGroup(groupePolice);
			policeMnuItems[i] = police;
			police.setOnAction(gestionPolice);
			
//			police.setOnAction(new EventHandler<ActionEvent>() {
//
//				@Override
//				public void handle(ActionEvent e) {
//					Font police = txtContenu.getFont();
//					txtContenu.setFont(Font.font(police.getFamily(), taillesPolices[index]));
//
//				}
//			});
			
			menuTaille.getItems().add(police);

		}

//		petitePolice.setOnAction(new EventHandler<ActionEvent>() {
//
//			@Override
//			public void handle(ActionEvent e) {
//				Font police = txtContenu.getFont();
//				txtContenu.setFont(Font.font(police.getFamily(), 10));
//			}
//		});

//		RadioMenuItem policeNormale = new RadioMenuItem("Police normale (12px)");
//		policeNormale.setToggleGroup(groupePolice);
//		policeNormale.setSelected(true);

//		policeNormale.setOnAction(new EventHandler<ActionEvent>() {
//
//			@Override
//			public void handle(ActionEvent e) {
//				Font police = txtContenu.getFont();
//				txtContenu.setFont(Font.font(police.getFamily(), 12));
//			}
//		});

//		RadioMenuItem grandePolice = new RadioMenuItem("Grande police (14px)");
//		grandePolice.setToggleGroup(groupePolice);

//		grandePolice.setOnAction(new EventHandler<ActionEvent>() {
//
//			@Override
//			public void handle(ActionEvent e) {
//				Font police = txtContenu.getFont();
//				txtContenu.setFont(Font.font(police.getFamily(), 14));
//			}
//		});

//		GestionPolice gestionPolice = new GestionPolice();
//
//		petitePolice.setOnAction(gestionPolice);
//		policeNormale.setOnAction(gestionPolice);
//		grandePolice.setOnAction(gestionPolice);
//
//		menuTaille.getItems().addAll(petitePolice, policeNormale, grandePolice);

		menuAffichage.getItems().addAll(mnuItemRetourLigne, new SeparatorMenuItem(), menuTaille);

		return menuAffichage;
	}

	private Menu creerMenuAide() {
		Menu menuAide = new Menu("Aide");
		
		MenuItem menuAPropos = new MenuItem("A propos");
		
		menuAPropos.setOnAction(new EventHandler<ActionEvent>() {
			
			@Override
			public void handle(ActionEvent e) {
				Alert aPropos = new Alert(Alert.AlertType.INFORMATION);
				aPropos.setTitle("A propos");
				aPropos.setHeaderText("Laboratoire 3");
				aPropos.setContentText("Démonstration du laboratoire 3 avec des menus et dialogues");
				aPropos.showAndWait();
			}
		});
		
		menuAide.getItems().add(menuAPropos);
		
		return menuAide;
	}

	private MenuBar creerMenuBar() {

		MenuBar barreMenu = new MenuBar();

		// Menu Affichage
		Menu menuAffichage = creerMenuAffichage();

		// Menu Aide
		Menu menuAide = creerMenuAide();

		barreMenu.getMenus().addAll(menuAffichage, menuAide);
		return barreMenu;
	}

	@Override
	public void start(Stage primaryStage) {
		try {
			BorderPane root = new BorderPane();

			// Zone de texte au centre
			txtContenu = new TextArea();
			txtContenu.setPromptText("Tapez votre texte ici...");
			txtContenu.setPrefSize(600, 400);

			// Création de la barre de menu
			MenuBar menuBar = creerMenuBar();

			root.setTop(menuBar);
			root.setCenter(txtContenu);

			Scene scene = new Scene(root, 400, 400);
			primaryStage.setScene(scene);
			primaryStage.setTitle("Exemple menu JavaFX");
			primaryStage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	class GestionPolice implements EventHandler<ActionEvent> {

		@Override
		public void handle(ActionEvent e) {

			System.out.println(e.getSource());
			
			for (int i=0; i < policeMnuItems.length;i++) {
				if (policeMnuItems[i] == e.getSource()) {
					Font police = txtContenu.getFont();
					txtContenu.setFont(Font.font(police.getFamily(), taillesPolices[i]));
				}
			}
		}

	}

	public static void main(String[] args) {
		launch(args);
	}
}
