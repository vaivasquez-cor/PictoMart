package cl.duoc.pictomart.controller;

import cl.duoc.pictomart.model.Cliente;
import cl.duoc.pictomart.model.Lapiz;
import cl.duoc.pictomart.model.Material;
import cl.duoc.pictomart.model.Pintura;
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
    @FXML public DatePicker datePickerOrden;
    @FXML public TextField textFieldRut;
    @FXML public Label labelMessage;
    @FXML public Button buttonRegistrarC;
    @FXML public ComboBox comboBoxC;
    @FXML public ComboBox comboBoxTm;
    @FXML public TextField textFieldMl;
    @FXML public ComboBox comboBoxTipoP;
    @FXML public ComboBox comboBoxTipoMina;
    @FXML public CheckBox checkEsAcuarelable;
    @FXML public ComboBox comboBoxEstado;
    @FXML public Button buttonRegistrarM;

    @FXML
    public void initialize(){
        comboBoxC.getItems().addAll("Profesional","Escolar");
        comboBoxTipoMina.getItems().addAll("Blanda","Dura");
        comboBoxTipoP.getItems().addAll("Acrilico","Oleo");
        comboBoxTm.getItems().addAll("Pintura","Lapiz");
        comboBoxEstado.getItems().addAll("Stock tienda","Enviado","Recibido","Sin stock");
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
            if (textFieldCodigo.getText().isBlank() || textFieldNombre.getText().isBlank() || textFieldMarca.getText().isBlank()
            || comboBoxC.getValue()==null || textFieldPrecio.getText().isBlank() || textFieldStock.getText().isBlank()){
                labelMessage.setText("Complete todos los campos obligatorios");
                return;
            }
            String codigo=textFieldCodigo.getText();
            String nombre=textFieldNombre.getText();
            String marca=textFieldMarca.getText();
            String calidad=comboBoxC.getValue()+"";
            double precio= Double.parseDouble(textFieldPrecio.getText());
            if (precio<0){//eliminar
                labelMessage.setText("precio no puede ser menor a 0");
                return;
            }
            int stock= Integer.parseInt(textFieldStock.getText());
            if (stock<0){
                labelMessage.setText("stock no puede ser un numero negativo");
                return;
            }

            Material mat = null;
            String tipo=comboBoxTm.getValue().toString();
            if (tipo.equals("Pintura")){
                if (codigo.length()!=3 && !codigo.startsWith("P")){
                    labelMessage.setText("Nooooo");
                    return;
                }
                int ml= Integer.parseInt(textFieldMl.getText());
                if(textFieldMl.getText().isBlank()){
                    labelMessage.setText("Ingrese cantidad de ml de la pintura");
                    return;
                }
                String tipoPintura=comboBoxTipoP.getValue()+"";
                if (comboBoxTm.getValue()==null){
                    labelMessage.setText("Seleccione un tipo de pintura");
                    return;
                }
                precio=2.500;
                if (tipoPintura.equals("Oleo")){
                    precio=precio*1.20;
                }
                if (ml>20){
                    precio=precio+((ml-20)*60);
                }
                textFieldPrecio.setText(precio+"");
                mat=new Pintura(codigo,nombre,marca,calidad,precio,stock,tipo,ml,tipoPintura);

            } else if (tipo.equals("Lapiz")) {
                if (codigo.length()!=4 &&  !codigo.startsWith("L")){
                    labelMessage.setText("Nooooo");
                    return;
                }

                String mina=comboBoxTipoMina.getValue()+"";
                if (comboBoxTipoMina.getValue()==null){
                    labelMessage.setText("Ingrese tipo de mina");
                    return;
                }
                boolean esAcuarelable=checkEsAcuarelable.isSelected();
                precio=1500;
                textFieldPrecio.setText("1500");
                if (esAcuarelable){
                    //se le suman 10%
                    precio=precio*1.10;
                }
                if (mina.equals("Dura")){
                    precio=precio-250;
                }else {
                    precio=precio+500;
                }
                textFieldPrecio.setText(precio+"");
                mat=new Lapiz(codigo,nombre,marca,calidad,precio,stock,tipo, mina, esAcuarelable);

            }
            //inicio codigo
            boolean resp = new MaterialRepository().agregarMaterial(mat);
            if(resp){
                mostrarMensaje("Material registrado");
                limpiarFormulario();
                cargarTabla();
            }else {
                mostrarMensaje("Material no registrado");
            }
        }catch (Exception ex) {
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
                mostrarMensaje("Cliente registrado");
                limpiarFormulario();
                cargarTabla();
            }else{
                mostrarMensaje("Cliente no registrado!!!");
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
