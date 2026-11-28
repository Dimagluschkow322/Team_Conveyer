package com.example.conveyer_;

import com.example.conveyer_.core.DataProcessor;
import com.example.conveyer_.core.FileUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.paint.Paint;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.util.HashMap;

public class Controller {
    HashMap<Integer, Integer> clickCounts;
    @FXML
    private TextArea dataTxtArea;
    @FXML
    private TextField result23TxtField;
    @FXML
    private TextField result5TxtField;
    @FXML
    private TextField n5TxtField;
    @FXML
    private Label ChangesSavedLbl;
    String[] data_str_array;
    @FXML
    public void initialize()
    {
        clickCounts = FileUtils.ExcelReadStatistics();

    }
    @FXML
    protected void onLoadBtnClk()
    {
        dataTxtArea.setText("");
        String[] linesFromFile;
        linesFromFile = FileUtils.LoadFile(dataTxtArea);
        for (String line : linesFromFile)
            dataTxtArea.setText(dataTxtArea.getText()+" "+line);

    }
    @FXML
    protected void onLoadExcelBtnClk()
    {
        dataTxtArea.setText("");
        dataTxtArea.setText(FileUtils.ExcelReadRows(dataTxtArea));
    }
    @FXML
    protected void onOperate23BtnClk()
    {
        data_str_array = dataTxtArea.getText().split("\\s+");
        String resultStr = DataProcessor.ProcessPipelineVariant23(data_str_array);
        result23TxtField.setText(resultStr);
        clickCounts.put(23, clickCounts.get(23) + 1);
    }
    @FXML
    protected void onOperate5BtnClk()
    {
        data_str_array = dataTxtArea.getText().split("\\s+");
        int m = Integer.parseInt(n5TxtField.getText());
        String resultStr = DataProcessor.ProcessPipelineVariant5(data_str_array, m);
        result5TxtField.setText(resultStr);
        clickCounts.put(5, clickCounts.get(5) + 1);
    }

    @FXML
    public void goToStatistics(ActionEvent e) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/conveyer_/Statistics.fxml"));
        Parent root = loader.load();
        StatisticsController secondController = loader.getController();
        secondController.setMyData(clickCounts);
        switchScene(e, root,"Статистика");


    }
    private void switchScene(ActionEvent e, Parent root, String title)
    {
        Stage stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
        stage.setTitle(title);
        stage.setScene(new Scene(root, 650, 481));
    }
    @FXML
    public void saveStatistics()
    {
        FileUtils.ExcelWriteStatistics(clickCounts, dataTxtArea);
        //подтверждение сохранения
        ChangesSavedLbl.setVisible(true);
        Paint curPaint = ChangesSavedLbl.getTextFill();
        Color curColor = (Color) curPaint;
        if (curColor==Color.GREEN)
        ChangesSavedLbl.setTextFill(Color.BLUE);
        else
            ChangesSavedLbl.setTextFill(Color.GREEN);
    }

}
