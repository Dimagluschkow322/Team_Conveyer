package com.example.conveyer_;

import com.example.conveyer_.core.DataProcessor;
import com.example.conveyer_.core.FileUtils;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextArea dataTxtArea;
    @FXML
    private TextField result23TxtField;
    @FXML
    private TextField result5TxtField;
    @FXML
    private TextField n5TxtField;
    String[] data_str_array;
    @FXML
    protected void onLoadBtnClk()
    {
        String[] linesFromFile;
        linesFromFile = FileUtils.LoadFile(dataTxtArea);
        for (String line : linesFromFile)
            dataTxtArea.setText(dataTxtArea.getText()+" "+line);

    }
    @FXML
    protected void onOperate23BtnClk()
    {
        data_str_array = dataTxtArea.getText().split("\\s+");
        String resultStr = DataProcessor.ProcessPipelineVariant23(data_str_array);
        result23TxtField.setText(resultStr);
    }
    @FXML
    protected void onOperate5BtnClk()
    {
        data_str_array = dataTxtArea.getText().split("\\s+");
        int m = Integer.parseInt(n5TxtField.getText());
        String resultStr = DataProcessor.ProcessPipelineVariant5(data_str_array, m);
        result5TxtField.setText(resultStr);
    }
}
