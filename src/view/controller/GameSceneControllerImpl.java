package view.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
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
    private Label lifelabel;
    @FXML
    private Label damagelabel;
    @FXML
    private Label ratelabel;
    @FXML
    private Label shieldlabel;
    @FXML
    private Label killslabel;
    @FXML
    private Label scorelabel;
    @FXML
    private Label timelabel;

    @FXML
    @Override
    public void initialize() {
        final List<Label> labels = new ArrayList<>();

        labels.addAll(Arrays.asList(this.lifelabel, this.damagelabel, this.ratelabel, this.shieldlabel, this.killslabel,
                this.scorelabel, this.timelabel));

        new ViewRenderImpl(canvas, labels);
    }

    @Override
    public void startGameLoop() {
        // TODO Auto-generated method stub
    }
}
