/* Author: Wade Eckert
 * Course: CSD 420 - Advanced Java Programming
 * Professor: Professor Darrell Payne
 * Assignment: Module 1.3 - Random Card Display
 * Date: November 30, 2026
 *
 * Description:
 * This program displays four randomly selected cards from a standard
 * deck of 52 cards. A BorderPane organizes the window, and an HBox
 * arranges the card images horizontally. Lambda expressions handle
 * the Refresh button action and the display of each selected card.
 */

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class EckertFourCards extends Application {

    // Define the deck size and the number of cards displayed at one time.
    private static final int DECK_SIZE = 52;
    private static final int NUMBER_OF_CARDS = 4;

    // Hold the card images in a horizontal row with 15 pixels between them.
    private final HBox cardPane = new HBox(15);

    @Override
    public void start(Stage primaryStage) {

        // Center the cards and provide space around the card display.
        cardPane.setAlignment(Pos.CENTER);
        cardPane.setPadding(new Insets(20));

        // Use a lambda expression to refresh the cards when clicked.
        Button refreshButton = new Button("Refresh");
        refreshButton.setOnAction(event -> displayRandomCards());

        // Center the button in its own horizontal container.
        HBox buttonPane = new HBox(refreshButton);
        buttonPane.setAlignment(Pos.CENTER);
        buttonPane.setPadding(new Insets(0, 0, 15, 0));

        // Place the cards in the center and the button below them.
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));
        root.setCenter(cardPane);
        root.setBottom(buttonPane);

        // Configure and display the application window.
        Scene scene = new Scene(root, 520, 260);
        primaryStage.setTitle("Random Card Display");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Display the initial four cards without requiring a button click.
        displayRandomCards();
    }

    // Helper method to select and display four random cards from the deck.
    private void displayRandomCards() {

        // Represent the 52 card filenames using the numbers 1 through 52.
        List<Integer> cardNumbers = new ArrayList<>();

        for (int number = 1; number <= DECK_SIZE; number++) {
            cardNumbers.add(number);
        }

        // Randomize the order. Each number appears only once in the list.
        Collections.shuffle(cardNumbers);

        // Prepare the new views before replacing the current display.
        List<ImageView> cardViews = new ArrayList<>();

        try {

            // Select indices 0 through 3 and process each with a lambda.
            cardNumbers.subList(0, NUMBER_OF_CARDS).forEach(cardNumber -> {

                // Build the relative path to the selected card image.
                String imagePath = "cards/" + cardNumber + ".png";

                // Convert the file path to a URI string, handling spaces
                // correctly, and load the picture data into an Image.
                Image image = new Image(new File(imagePath).toURI().toString());

                // Image loading errors are available through isError().
                if (image.isError()) {
                    throw new IllegalArgumentException(
                        "Unable to load card image: " + imagePath,
                        image.getException()
                    );
                }

                // Create the visual component that displays the image.
                ImageView cardView = new ImageView(image);

                // Set the display width while preserving the card's shape.
                cardView.setFitWidth(100);
                cardView.setPreserveRatio(true);

                // Add this view to the new group of four cards.
                cardViews.add(cardView);
            });

            // Replace the previous cards after all four images load.
            cardPane.getChildren().setAll(cardViews);

        // Provides a user-friendly error message if any card image fails to load.
        } catch (IllegalArgumentException exception) {

            // Explain the loading problem and keep any existing cards.
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Card Image Error");
            alert.setHeaderText("The selected card images could not be loaded.");
            alert.setContentText(
                exception.getMessage()
                + "\n\nEnsure cards/1.png through cards/52.png exist "
                + "and run the program from the folder containing cards."
            );
            alert.showAndWait();
        }
    }

    public static void main(String[] args) {

        // Launch JavaFX, which calls the start() method.
        launch(args);
    }
}