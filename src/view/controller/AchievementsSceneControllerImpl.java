package view.controller;

import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import model.data.Achievement;

/**
 * Implements the scene for achievements.
 */
public class AchievementsSceneControllerImpl extends AbstractSecondarySceneController
        implements AchievementsSceneController {

    @FXML
    private GridPane achievementsTable;

    @Override
    public final void setAchievements(final List<Achievement> achievements) {
        // create label for each achievement
        for (int i = 0; i < achievements.size(); i++) {
            final Achievement a = achievements.get(i);
            final Label level = new Label("Lvl " + a.getLevelAchievement());
            final Label name = new Label(String.valueOf(a.getType()));
            final Label value;
            if (a.getNextTargets().isPresent()) {
                value = new Label(a.getPlayerValue() + " / " + a.getNextTargets().get());
            } else {
                value = new Label("Completed");
            }
            // (node, columnIndex, rowIndex)
            this.achievementsTable.add(level, 1, i + 1);
            this.achievementsTable.add(name, 2, i + 1);
            this.achievementsTable.add(value, 3, i + 1);
        }
    }

}
