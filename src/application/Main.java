package application;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;

public class Main extends Application
{
	Button btns[][] = new Button[6][7];
	int turn = 0;

	public static void main(String[] args)
	{
		launch(args);
	}

	@Override
	public void start(Stage stage) throws Exception
	{
		TilePane root = new TilePane();
		root.setStyle("-fx-background-color: burlywood;" + "-fx-padding: 10;" + "-fx-hgap: 5;" + "-fx-vgap: 5;"
				+ "-fx-pref-columns: 7;");
		for (int r = 0; r < btns.length; r++)
		{
			for (int c = 0; c < btns[r].length; c++)
			{
				Button b = btns[r][c] = new Button();
				b.setUserData(new Data(r, c, ' '));
				b.setText(r + ", " + c);
				b.setOnMouseEntered(e -> highlight(e, b));
				b.setOnMouseExited(e -> unHighlight(e, b));
				b.setOnAction(e -> action(e));
				b.setPrefSize(100, 100);
				b.setStyle("-fx-background-radius: 50%;" + "-fx-color: azure;");
				root.getChildren().add(b);
			}
		}

		Scene scene = new Scene(root);
		stage.setScene(scene);
		stage.setTitle("Connect 4");
		stage.show();
	}

	private void unHighlight(MouseEvent e, Button b)
	{
		keepButtonStyle(b, false);

		
	}

	private void highlight(MouseEvent e, Button b)
	{
		keepButtonStyle(b, true);
		
		
	}

	public void action(ActionEvent e)
	{
		Button clicked = (Button) e.getSource();
		Data d = (Data) clicked.getUserData();
		String boardData = "";
		int currentCol = d.getCol();
		int currentRow;
		for (currentRow = 5; currentRow >= 0; currentRow--)
		{
			Data btnData = (Data) btns[currentRow][currentCol].getUserData();
			if (btnData.getColor() == ' ')
			{// found lowest free button
//				btns[currentRow][currentCol].setDisable(true);
				
				if (turn % 2 == 1)
				{
					btnData.setColor('b');
					btns[currentRow][currentCol].setStyle("-fx-background-radius: 50%;" + "-fx-base: blue;");
				}
				else
				{
					btnData.setColor('r');
					btns[currentRow][currentCol].setStyle("-fx-background-radius: 50%;" + "-fx-base: red;");
				}
				break;
			}
		}

		if (currentRow >= 0)
		{	
			System.out.println("Location: " + currentRow + ", " + currentCol);
			// col is not full
			turn++;
			for (int i = 0; i < 7; i++)
			{
				// horizontal line
				Data btnData = (Data) btns[currentRow][i].getUserData();
				boardData += btnData.getColor();
			}
			boardData += "#";
			
			for (int i = 0; i < 6; i++)
			{
				// for vertical line
				Data btnData = (Data) btns[i][currentCol].getUserData();
				boardData += btnData.getColor();
			}
			boardData += "#";
			
			// for - diagonal (\)
			int sr = Math.max(0, currentRow - currentCol);
			int sc = Math.max(0, currentCol - currentRow);
			while (sr < 6 && sc < 7)
			{
				Data btnData = (Data) btns[sr][sc].getUserData();
				System.out.println(sr + "," + sc);
				boardData += btnData.getColor();
				sr++;
				sc++;
			}
			boardData += "#";
			System.out.println();
			
			// for + diagonal (/)
			sr = currentRow - Math.min(currentRow, 6 - currentCol);
			sc = Math.min(6, currentRow + currentCol);
			while (sr < 6 && sc > -1)
			{
				Data btnData = (Data) btns[sr][sc].getUserData();
				System.out.println(sr + "," + sc);
				boardData += btnData.getColor();
				sr++;
				sc--;
			}
			System.out.println(boardData);
		}
		if (boardData.contains("rrrr"))
		{
			new Alert(AlertType.INFORMATION, "Red Player Win!", ButtonType.OK).showAndWait();
			disabledAllButtons();
		}
		else if (boardData.contains("bbbb"))
		{
			new Alert(AlertType.INFORMATION, "Blue Player Win!", ButtonType.OK).showAndWait();
			disabledAllButtons();
		}
		else if (turn == 42) // after the 42nd move, all moves have been played
		{// there is no winner
			new Alert(AlertType.INFORMATION, "It is draw!", ButtonType.OK).showAndWait();
			disabledAllButtons();
		}
	}

	private void disabledAllButtons()
	{
		for (int r = 0; r < btns.length; r++)
		{
			for (int c = 0; c < btns[r].length; c++)
			{
				btns[r][c].setDisable(true);
				keepButtonStyle(btns[r][c], false);
				
			}
		}
	}
	
	private void keepButtonStyle(Button b, boolean isHighlighted)
	{
		String styleData = "-fx-background-radius: 50%;";
		if (isHighlighted)
		{
			styleData += "-fx-border-color: blue;" + "-fx-border-radius: 50;";
		}
		
		Data btnData = (Data) b.getUserData();
		if (btnData.getColor() == ' ')
		{
			styleData += "-fx-color: azure;";
		}
		else if (btnData.getColor() == 'b')
		{
			styleData += "-fx-color: blue;";
		}
		else if (btnData.getColor() == 'r')
		{
			styleData += "-fx-color: red;";
		}
		
		b.setStyle(styleData);
	}
	
	
	
	//TODO find most effecient way to check all nodes for a win, not just the one just placed

	
}
