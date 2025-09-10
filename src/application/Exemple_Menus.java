package application;

import java.util.Arrays;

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
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/**
 * Classe principale démontrant l'utilisation des menus JavaFX
 * Laboratoire 3 - Menus et Dialogues
 * 
 * Fonctionnalités :
 * - Menu Affichage avec CheckMenuItem pour retour à la ligne
 * - Sous-menu pour taille de police avec RadioMenuItem
 * - Menu Aide avec dialogue d'information
 * 
 * @author Dominique Carmel-Tremblay
 * @version 1.0
 */
public class Exemple_Menus extends Application {
	
	/** Zone de texte principale de l'application */
	private TextArea txtContenu;

	/** Noms affichés dans les éléments de menu pour les tailles de police */
	String[] nomsPolices = { "Petite police (10px)", "Police normale (12px)", "Grande police (14px)" };
	
	/** Tailles de police correspondantes en pixels */
	Integer[] taillesPolices = { 10, 12, 14 };
	
	/** Tableau des RadioMenuItem pour les polices (permet identification dans l'EventHandler) */
	RadioMenuItem[] policeMnuItems = new RadioMenuItem[nomsPolices.length];
	
	/** Index de la police par défaut (Police normale = 12px) */
	final int policeDefaut = Arrays.asList(taillesPolices).indexOf(12);

	/**
	 * Crée le menu Affichage avec ses sous-éléments
	 * 
	 * @return Menu configuré avec CheckMenuItem et sous-menu taille
	 */
	private Menu creerMenuAffichage() {
		// Création du menu principal avec mnémonique Alt+A
		Menu menuAffichage = new Menu("_Affichage");

		// CheckMenuItem pour activer/désactiver le retour à la ligne automatique
		CheckMenuItem mnuItemRetourLigne = new CheckMenuItem("_Retour à la ligne");
		txtContenu.setWrapText(true);  // Activé par défaut
		mnuItemRetourLigne.setSelected(true);  // Coche visible par défaut

		// Gestionnaire d'événement pour le retour à la ligne
		mnuItemRetourLigne.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent e) {
				// Synchronise l'état de la TextArea avec la case cochée
				txtContenu.setWrapText(mnuItemRetourLigne.isSelected());
			}
		});

		// Création du sous-menu pour la taille de police
		Menu menuTaille = new Menu("Taille de police");

		// Groupe pour les RadioMenuItem (sélection exclusive)
		ToggleGroup groupePolice = new ToggleGroup();

		// Instance unique du gestionnaire d'événements pour tous les RadioMenuItem
		GestionPolice gestionPolice = new GestionPolice();

		// Création dynamique des RadioMenuItem pour chaque taille de police
		for (int i = 0; i < nomsPolices.length; i++) {
			int index = i;  // Variable pour éviter problème de capture dans closure
			
			// Création du RadioMenuItem avec le nom de la police
			RadioMenuItem police = new RadioMenuItem(nomsPolices[i]);
			police.setToggleGroup(groupePolice);  // Ajout au groupe exclusif
			policeMnuItems[i] = police;  // Stockage pour identification ultérieure

			// Debug : affichage des valeurs pour vérification
			System.out.println("i: " + i + " defaut: " + policeDefaut);
			
			// Sélection de la police par défaut (Police normale 12px)
			if (i == policeDefaut) {
				police.setSelected(true);
			}
			
			// Association du gestionnaire d'événement
			police.setOnAction(gestionPolice);

			// === MÉTHODE ALTERNATIVE : EventHandler anonyme individuel ===
			// Cette approche crée un EventHandler séparé pour chaque RadioMenuItem
			// Inconvénient : répétition de code, problème de capture de variable
//			police.setOnAction(new EventHandler<ActionEvent>() {
//
//				@Override
//				public void handle(ActionEvent e) {
//					Font police = txtContenu.getFont();
//					txtContenu.setFont(Font.font(police.getFamily(), taillesPolices[index]));
//
//				}
//			});

			// Ajout du RadioMenuItem au sous-menu
			menuTaille.getItems().add(police);
		}

		// === MÉTHODE ALTERNATIVE : Création manuelle de chaque RadioMenuItem ===
		// Cette approche crée chaque RadioMenuItem individuellement
		// Avantage : plus explicite, Inconvénient : code répétitif, moins maintenable
		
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

		// === MÉTHODE ALTERNATIVE : Gestionnaire unique assigné manuellement ===
		// Cette approche assigne le même gestionnaire à chaque RadioMenuItem créé manuellement
//		GestionPolice gestionPolice = new GestionPolice();
//
//		petitePolice.setOnAction(gestionPolice);
//		policeNormale.setOnAction(gestionPolice);
//		grandePolice.setOnAction(gestionPolice);
//
//		menuTaille.getItems().addAll(petitePolice, policeNormale, grandePolice);

		// Assemblage final du menu Affichage
		menuAffichage.getItems().addAll(mnuItemRetourLigne, new SeparatorMenuItem(), menuTaille);

		return menuAffichage;
	}

	/**
	 * Crée le menu Aide avec dialogue "À propos"
	 * 
	 * @return Menu Aide configuré
	 */
	private Menu creerMenuAide() {
		// Création du menu Aide
		Menu menuAide = new Menu("Aide");

		// MenuItem pour afficher les informations de l'application
		MenuItem menuAPropos = new MenuItem("A propos");
		
		// Ajouter touche de raccourci rapide
		menuAPropos.setAccelerator(KeyCombination.keyCombination("CTRL+Shift+A"));

		// Gestionnaire d'événement pour afficher le dialogue d'information
		menuAPropos.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent e) {
				// Création et configuration du dialogue Alert
				Alert aPropos = new Alert(Alert.AlertType.INFORMATION);
				aPropos.setTitle("A propos");
				aPropos.setHeaderText("Laboratoire 3");
				aPropos.setContentText("Démonstration du laboratoire 3 avec des menus et dialogues");
				
				// Affichage modal du dialogue
				aPropos.showAndWait();
			}
		});

		// Ajout du MenuItem au menu
		menuAide.getItems().add(menuAPropos);

		return menuAide;
	}

	/**
	 * Crée la barre de menu principale de l'application
	 * 
	 * @return MenuBar complète avec tous les menus
	 */
	private MenuBar creerMenuBar() {
		// Création de la barre de menu
		MenuBar barreMenu = new MenuBar();

		// Création des menus individuels
		Menu menuAffichage = creerMenuAffichage();
		Menu menuAide = creerMenuAide();

		// Ajout des menus à la barre
		barreMenu.getMenus().addAll(menuAffichage, menuAide);
		return barreMenu;
	}

	/**
	 * Point d'entrée principal de l'application JavaFX
	 * Configure l'interface utilisateur et affiche la fenêtre
	 * 
	 * @param primaryStage Fenêtre principale de l'application
	 */
	@Override
	public void start(Stage primaryStage) {
		try {
			// Layout principal de l'application
			BorderPane root = new BorderPane();

			// Création et configuration de la zone de texte centrale
			txtContenu = new TextArea();
			txtContenu.setPromptText("Tapez votre texte ici...");
			txtContenu.setPrefSize(600, 400);

			// Création de la barre de menu
			MenuBar menuBar = creerMenuBar();

			// Positionnement des composants dans le BorderPane
			root.setTop(menuBar);      // Barre de menu en haut
			root.setCenter(txtContenu); // Zone de texte au centre

			// Configuration de la scène et de la fenêtre
			Scene scene = new Scene(root, 400, 400);
			primaryStage.setScene(scene);
			primaryStage.setTitle("Exemple menu JavaFX");
			primaryStage.show();
			
		} catch (Exception e) {
			// Affichage des erreurs éventuelles dans la console
			e.printStackTrace();
		}
	}

	/**
	 * Classe interne pour gérer les événements des RadioMenuItem de police
	 * 
	 * Avantages de cette approche :
	 * - Un seul gestionnaire pour tous les RadioMenuItem
	 * - Évite le problème de capture de variable dans les boucles
	 * - Code plus maintenable et réutilisable
	 * - Identification dynamique du RadioMenuItem source
	 */
	class GestionPolice implements EventHandler<ActionEvent> {

		/**
		 * Traite les événements de sélection des RadioMenuItem de police
		 * Identifie le RadioMenuItem sélectionné et applique la taille correspondante
		 * 
		 * @param e Événement contenant la source (RadioMenuItem cliqué)
		 */
		@Override
		public void handle(ActionEvent e) {

			// Recherche du RadioMenuItem dans le tableau pour identifier l'index
			for (int i = 0; i < policeMnuItems.length; i++) {
				if (policeMnuItems[i] == e.getSource()) {
					// RadioMenuItem trouvé : application de la nouvelle taille
					Font police = txtContenu.getFont();  // Récupération police actuelle
					// Création nouvelle police avec même famille mais nouvelle taille
					txtContenu.setFont(Font.font(police.getFamily(), taillesPolices[i]));
					break;  // Sortie de boucle une fois trouvé (optimisation)
				}
			}
		}
	}

	/**
	 * Point d'entrée du programme Java
	 * 
	 * @param args Arguments de ligne de commande (non utilisés)
	 */
	public static void main(String[] args) {
		// Lancement de l'application JavaFX
		launch(args);
	}
}