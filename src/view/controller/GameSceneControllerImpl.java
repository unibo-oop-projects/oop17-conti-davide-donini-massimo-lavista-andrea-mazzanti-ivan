package view.controller;


import java.util.HashMap;
import java.util.Map;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import view.render.ViewRenderImpl;

/**
 * 
 * Implements the game scene.
 *
 */
public class GameSceneControllerImpl implements GameSceneController {

    @FXML
    private Canvas canvas;

    @FXML
    private GridPane gridtable;

    private final Map<String, Label> labelmap = new HashMap<>();

    @FXML
    @Override
    public void initialize() {

        this.gridtable.getChildren().stream().forEach(node -> {
            if (node instanceof Label && node.getId() != null) {
                this.labelmap.put(node.getId(), (Label) node);
            }
        });

        new ViewRenderImpl(canvas, labelmap);
    }

    @Override
    public void startGameLoop() {
        // TODO Auto-generated method stub
    }
}
