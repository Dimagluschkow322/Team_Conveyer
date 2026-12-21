package com.example.conveyer_;

import com.example.conveyer_.core.*;
import com.example.conveyer_.core.ObserverModule.*;

import com.example.conveyer_.core.TransformModule.Variant23Executer;
import com.example.conveyer_.core.TransformModule.Variant5Executer;
import com.example.conveyer_.core.ValidatorModule.IValidable;
import com.example.conveyer_.core.ValidatorModule.RangeValidator;
import com.example.conveyer_.core.ValidatorModule.TypeValidator;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Controller {


    @FXML
    private TextArea dataTxtArea;
    @FXML
    private TextField result23TxtField;
    @FXML
    private TextField result5TxtField;
    @FXML
    private TextField n5TxtField;
    @FXML
    private Label ValidLbl;
    Variant23Executer variant23Executer;
    Variant5Executer variant5Executer;
    Subject dataStore23;
    Subject dataStore5;
    String[] data_str_array;
    @FXML
    public void initialize()
    {
        dataStore23 = new DataStore23();
        dataStore5 = new DataStore5();
        variant23Executer = new Variant23Executer((DataStore23) dataStore23);
        variant5Executer = new Variant5Executer((DataStore5) dataStore5);
        List<Subject> dataStores = new ArrayList<>();
        dataStores.add(dataStore23);
        dataStores.add(dataStore5);
        for (int i=0;i<dataStores.size();i++)
        {
            dataStores.get(i).setData(new ArrayList<>(List.of(1,2,2)));
        }
        dataStore5.setN(1);
        for (int i=0;i<dataStores.size();i++)
        {
            dataStores.get(i).notifyObservers();
        }
        dataTxtArea.textProperty().addListener((obs, oldText, newText) ->
        {
            data_str_array = dataTxtArea.getText().split("\\s+");
            List<Integer> data_int_array = TypeParser.ToIntList(data_str_array);
            for (int i=0;i<dataStores.size();i++)
            {
                dataStores.get(i).setData(data_int_array);
                dataStores.get(i).notifyObservers();
            }
        });
        n5TxtField.textProperty().addListener((obs, oldText, newText) ->
        {
            Integer n_int = Integer.parseInt(n5TxtField.getText());
            dataStore5.setN(n_int);
            dataStore5.notifyObservers();
        });
    }
    @FXML
    protected void onLoadBtnClk()
    {

    }
    @FXML
    protected void onLoadExcelBtnClk()
    {

    }
    @FXML
    protected void onValidBtnClk()
    {
        List<IValidable> validators = new ArrayList<>();
        validators.add(new TypeValidator());
        validators.add(new RangeValidator());
        data_str_array = dataTxtArea.getText().split("\\s+");
        boolean isValid = validators.get(0).validate(data_str_array);
        for (int i=1;i<validators.size();i++)
        {
            isValid = isValid && validators.get(i).validate(data_str_array);
        }
        if (isValid)
        {
            ValidLbl.setText("Данные валидны");
            ValidLbl.setVisible(true);
            Color textColor = (Color) ValidLbl.getTextFill();
            if (textColor==Color.BLACK)
            {
                ValidLbl.setTextFill(Color.VIOLET);
            }
            else
            {
                ValidLbl.setTextFill(Color.BLACK);
            }

        }

        else
        {
            ValidLbl.setText("Данные не валидны");
            ValidLbl.setVisible(true);
            Color textColor = (Color) ValidLbl.getTextFill();
            if (textColor==Color.BLACK)
            {
                ValidLbl.setTextFill(Color.VIOLET);
            }
            else
            {
                ValidLbl.setTextFill(Color.BLACK);
            }
        }

    }
    @FXML
    protected void onOperate23BtnClk()
    {
        String resultStr = variant23Executer.ProcessPipeline();
        result23TxtField.setText(resultStr);
        List<Integer> resultList = variant23Executer.getResultList();
        dataStore23.setResult(resultList);

    }
    @FXML
    protected void onOperate5BtnClk()
    {
        String resultStr = variant5Executer.ProcessPipeline();
        result5TxtField.setText(resultStr);
        List<Integer> resultList = variant5Executer.ProcessVariant();
        dataStore23.setResult(resultList);
    }
    @FXML
    protected void onStatistics5BtnClk()
    {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("Statistics5.fxml"));
            Parent root = loader.load();
            Statistics5Controller controller = loader.getController();
            controller.setDataStore(dataStore5);

            Stage stage = new Stage();
            stage.setTitle("Статистика — Вариант 5");
            stage.setScene(new Scene(root));
            stage.setOnHidden(e -> controller.cleanup());
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    protected void onStatistics23BtnClk()
    {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("Statistics23.fxml"));
            Parent root = loader.load();
            Statistics23Controller controller = loader.getController();
            controller.setDataStore(dataStore23);

            Stage stage = new Stage();
            stage.setTitle("Статистика — Вариант 23");
            stage.setScene(new Scene(root));
            stage.setOnHidden(e -> controller.cleanup());
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }




}
