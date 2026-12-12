package cl.duoc.pictomart.controller;

import cl.duoc.pictomart.model.Cliente;
import cl.duoc.pictomart.model.Material;
import cl.duoc.pictomart.repository.MaterialRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.Date;

public class MaterialController {
    @FXML public TextField textFieldNombreC;
    @FXML public TextField textFieldApellido;
    @FXML public TextField textFieldCorreo;
    @FXML public TextField textFieldDomicilio;
    @FXML public TextField textFieldCodigo;
    @FXML public TextField textFieldNombre;
    @FXML public TextField textFieldMarca;
    @FXML public TextField textFieldStock;
    @FXML public TextField textFieldPrecio;
    @FXML public TextField textField;
    @FXML public DatePicker datePickerOrden;
    @FXML public TextField textFieldRut;
    @FXML public Label labelMessage;
    @FXML public Button buttonRegistrarC;
    @FXML public ComboBox comboBoxC;
    @FXML public ComboBox comboBoxTm;

    @FXML
    public void initialize(){

    }
    public void cargarTabla(){

    }

    public void limpiarFormulario(){}

    public void mostrarMensaje(String mensaje){
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.show();
    }

    @FXML protected void registrarMaterial(){
        try {
            //if textfield nombre es blank....
            String codigo=textFieldCodigo.getText();
            String nombre=textFieldNombre.getText();
            String marca=textFieldMarca.getText();
            String calidad=comboBoxC.getValue()+"";
            double precio= Double.parseDouble(textFieldPrecio.getText());
            int stock= Integer.parseInt(textFieldStock.getText());

            Material mt;
            String tipo=comboBoxTm.getValue().toString();
            if (tipo.equals("Pintura")){


        } catch (Exception ex) {
            labelMessage.setText(ex.getMessage());
        }




    }
    @FXML protected void registrarCliente(){
        try {
            if (textFieldNombre.getText().isBlank() || textFieldApellido.getText().isBlank() || textFieldCorreo.getText().isBlank() || textFieldDomicilio.getText().isBlank()){
                labelMessage.setText("Complete todos los campos para continuar");
                return;
            }

            String rut= textFieldRut.getText();
            String nombreC=textFieldNombreC.getText();
            String apellidoC=textFieldApellido.getText();
            String correo=textFieldCorreo.getText();
            String domicilio=textFieldDomicilio.getText();
            LocalDate fechaOrden=datePickerOrden.getValue();

            Cliente cl;
            cl=new Cliente(rut,nombreC,apellidoC,correo,domicilio,fechaOrden);


            boolean resp = new MaterialRepository().agregarCliente(cl);
            if(resp){
                mostrarMensaje("TRANSPORTE REGISTRADO");
                limpiarFormulario();
                cargarTabla();
            }else{
                mostrarMensaje("TRANSPORTE NO REGISTRADO");
            }



        } catch (Exception ex) {
            labelMessage.setText(ex.getMessage());
        }
    }
    @FXML protected void modificarMaterial() {}

    @FXML protected void eliminarMaterial() {}

    @FXML protected void buscarMaterial() {}

    @FXML protected void listarTodoTMateriales() {
        /* ↓ Inicio de su código ↓ */
        cargarTabla();
        /* ↑ Fin de su código ↑ */
    }

    @FXML protected void limpiar() {
        /* ↓ Inicio de su código ↓ */
        limpiarFormulario();
        /* ↑ Fin de su código ↑ */
    }

}
