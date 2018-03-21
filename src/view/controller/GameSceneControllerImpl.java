package view.controller;

import java.util.HashMap;
import java.util.Map;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import view.RenderNodesImpl;

/**
 * 
 * Implements the game scene.
 *
 */
public class GameSceneControllerImpl extends AbstractSceneController implements GameSceneController {

    @FXML
    private Canvas canvas;

    @FXML
    private GridPane gridpane;

    private final Map<String, Label> gamedatalabelmap = new HashMap<>();

    @FXML
    private void initialize() {

        this.gridpane.getChildren().stream().filter(node -> node instanceof Label).filter(node -> node.getId() != null)
                .forEach(node -> this.gamedatalabelmap.put(node.getId(), (Label) node));

        RenderNodesImpl.getRenderNodesImpl().setCanvas(this.canvas);
        RenderNodesImpl.getRenderNodesImpl().setLabels(this.gamedatalabelmap);
    }

}
