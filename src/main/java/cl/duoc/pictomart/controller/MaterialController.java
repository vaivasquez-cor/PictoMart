package cl.duoc.pictomart.controller;

import cl.duoc.pictomart.model.Cliente;
import cl.duoc.pictomart.model.Lapiz;
import cl.duoc.pictomart.model.Material;
import cl.duoc.pictomart.model.Pintura;
import cl.duoc.pictomart.repository.MaterialRepository;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import org.controlsfx.control.action.Action;

import javax.swing.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;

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
    @FXML public ComboBox<String> comboBoxC;
    @FXML public ComboBox<String> comboBoxTm;
    @FXML public TextField textFieldMl;
    @FXML public ComboBox<String> comboBoxTipoP;
    @FXML public ComboBox<String> comboBoxTipoMina;
    @FXML public CheckBox checkEsAcuarelable;
    @FXML public ComboBox<String> comboBoxEstado;
    @FXML public Button buttonRegistrarM;
    @FXML public TableColumn<Material,String> tableColumnRut;
    @FXML public TableColumn<Material,String> tableColumnNombreC;
    @FXML public TableColumn<Material,String> tableColumnApellido;
    @FXML public TableColumn<Material,String> tableColumnCorreo;
    @FXML public TableColumn<Material,String> tableColumnDomicilio;
    @FXML public TableColumn<Material,LocalDate> tableColumnFechaO;
    @FXML public TableColumn<Material,String> tableColumnCodigo;
    @FXML public TableColumn<Material,String>  tableColumnNombre;
    @FXML public TableColumn<Material,String>  tableColumnMarca;
    @FXML public TableColumn<Material,String>  tableColumnCalidad;
    @FXML public TableColumn<Material,Double>  tableColumnPrecio;
    @FXML public TableColumn<Material,Integer>  tableColumnStock;
    @FXML public TableColumn<Material,String>  tableColumnEstado;
    @FXML public TableColumn<Material,String>  tableColumnTipo;
    @FXML public TableColumn<Material,String>  tableColumnMina;
    @FXML public TableColumn<Material,Boolean>  tableColumnEsAc;
    @FXML public TableColumn<Material,Integer>  tableColumnMl;
    @FXML public TableColumn<Material,String>  tableColumnTipoP;
    //@FXML public TreeTableView treeTableViewTabla;
    @FXML public TableView<Material> tableViewTablaMC;
    @FXML public RadioButton radioButtonTodos;
    @FXML public RadioButton radioButtonLapiz;
    @FXML public RadioButton radioButtonPintura;
    @FXML public TextField textFieldBuscarM;
    @FXML public Button buttonBuscarT;
    @FXML public Button buttonModificarM;
    @FXML public Button buttonEliminarM;
    @FXML public Button buttonListarT;
    @FXML public TextField textFieldAsigR;

    @FXML public TableColumn<Material,Double> tableColumnPrecioEnvio;
    @FXML public TextField textFieldCantidad;
    @FXML public Button comprarMaterial;
    @FXML public CheckBox checkEnvio;
    //@FXML public TableView tableViewTablaMC2;

    @FXML
    public void initialize(){
        cargarTabla();
        comboBoxC.getItems().addAll("PROFESIONAL","ESCOLAR");
        comboBoxTipoMina.getItems().addAll("CREMOSA","DURA");
        comboBoxTipoP.getItems().addAll("ACRILICO","OLEO");
        comboBoxTm.getItems().addAll("PINTURA","LAPIZ");
        comboBoxEstado.getItems().addAll("STOCK TIENDA","ENVIADO","RECIBIDO","SIN STOCK");
        comboBoxTipoMina.setDisable(true);
        checkEsAcuarelable.setDisable(true);
        textFieldMl.setDisable(true);
        comboBoxTipoP.setDisable(true);


        ToggleGroup tg = new ToggleGroup();
        this.radioButtonTodos.setToggleGroup(tg);
        this.radioButtonLapiz.setToggleGroup(tg);
        this.radioButtonPintura.setToggleGroup(tg);



        comboBoxTm.setOnAction(event -> {
            String tm= String.valueOf(comboBoxTm.getValue());
            if("LAPIZ".equals(tm)){
                comboBoxTipoMina.setDisable(false);
                checkEsAcuarelable.setDisable(false);
                textFieldMl.setDisable(true);
                comboBoxTipoP.setDisable(true);
                textFieldPrecio.setText(String.valueOf(Lapiz.PRECIO_BASE));
            } else if ("PINTURA".equals(tm)) {
                comboBoxTipoMina.setDisable(true);
                checkEsAcuarelable.setDisable(true);
                textFieldMl.setDisable(false);
                comboBoxTipoP.setDisable(false);
                textFieldPrecio.setText(String.valueOf(Pintura.PRECIO_BASE));
            }
        });
    }
    public void paleta(){
        if(radioButtonLapiz.isSelected()){

            String tipo=tableColumnTipo.getText();
            try {
                tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
                tableColumnNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
                tableColumnMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
                tableColumnCalidad.setCellValueFactory(new PropertyValueFactory<>("calidad"));
                tableColumnPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
                tableColumnStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
                tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
                tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));//
                tableColumnMina.setCellValueFactory(new PropertyValueFactory<>("mina"));
                tableColumnEsAc.setCellValueFactory(new PropertyValueFactory<>("esAcuarelable"));
                ObservableList<Cliente>data1=FXCollections.observableArrayList(new MaterialRepository().obtenerClientes());
                ObservableList<Material> data = FXCollections.observableArrayList(new MaterialRepository().obtenerMaterialesLapices());
                //tableViewTablaMC.setItems(data1);
                tableViewTablaMC.setItems(data);
            } catch (Exception ex) {
                mostrarMensaje(ex.getMessage());
            }
        } else if (radioButtonPintura.isSelected()) {

            tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
            tableColumnNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
            tableColumnMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
            tableColumnCalidad.setCellValueFactory(new PropertyValueFactory<>("calidad"));
            tableColumnPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
            tableColumnStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
            tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
            tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));//
            tableColumnMl.setCellValueFactory(new PropertyValueFactory<>("ml"));
            tableColumnTipoP.setCellValueFactory(new PropertyValueFactory<>("tipoP"));

            //
            ObservableList<Material> data = null;
            try {
                data = FXCollections.observableArrayList(new MaterialRepository().obtenerMaterialesPinturas());
            } catch (Exception ex) {
                mostrarMensaje(ex.getMessage());
            }
            //tableViewTablaMC.setItems(data1);
            tableViewTablaMC.setItems(data);

        } else if (radioButtonTodos.isSelected()) {

            cargarTabla();
        }
    }


    @FXML protected void comprarMaterial() {
        try {
            Material m = tableViewTablaMC.getSelectionModel().getSelectedItem();
            if (m == null) {
                mostrarMensaje("Seleccione un material en la tabla");
                return;
            }

            int cantidad = Integer.parseInt(textFieldCantidad.getText().trim());
            boolean conEnvio = checkEnvio.isSelected();
            m.validarCompra(cantidad, conEnvio);

            double unitario = conEnvio ? m.calcularCostoConEnvio() : m.getPrecio();

            if (new MaterialRepository().descontarStock(m.getCodigo(), cantidad)) {
                mostrarMensaje("Compra realizada. Total: " + (unitario * cantidad));
                textFieldCantidad.clear();
                cargarTabla();
            } else {
                mostrarMensaje("No se pudo realizar la compra");
            }
        } catch (NumberFormatException ex) {
            mostrarMensaje("Ingrese una cantidad válida");
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    public void cargarTabla(){
        try {
            tableColumnRut.setCellValueFactory(
                    d-> new SimpleStringProperty(d.getValue().getCliente().getRut()));
            tableColumnNombreC.setCellValueFactory(d-> new SimpleStringProperty(d.getValue().getCliente().getNombreC()));
            tableColumnApellido.setCellValueFactory(d-> new SimpleStringProperty(d.getValue().getCliente().getApellido()));
            tableColumnCorreo.setCellValueFactory(d-> new SimpleStringProperty(d.getValue().getCliente().getCorreo()));
            tableColumnDomicilio.setCellValueFactory(d-> new SimpleStringProperty(d.getValue().getCliente().getDomicilio()));
            tableColumnFechaO.setCellValueFactory(d-> new SimpleObjectProperty<>(d.getValue().getCliente().getFechaOrden()));

            tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
            tableColumnNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
            tableColumnMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
            tableColumnCalidad.setCellValueFactory(new PropertyValueFactory<>("calidad"));
            tableColumnPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
            tableColumnStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
            tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
            tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));//
            tableColumnMina.setCellValueFactory(new PropertyValueFactory<>("mina"));
            tableColumnEsAc.setCellValueFactory(new PropertyValueFactory<>("esAcuarelable"));
            tableColumnMl.setCellValueFactory(new PropertyValueFactory<>("ml"));
            tableColumnTipoP.setCellValueFactory(new PropertyValueFactory<>("tipoP"));

            //
            tableColumnPrecioEnvio.setCellValueFactory(d->new SimpleObjectProperty<>(d.getValue().calcularCostoConEnvio()));
            ObservableList<Cliente>data1=FXCollections.observableArrayList(new MaterialRepository().obtenerClientes());
            ObservableList<Material> data = FXCollections.observableArrayList(new MaterialRepository().obtenerMateriales());
            //tableViewTablaMC.setItems(data1);
            tableViewTablaMC.setItems(data);

        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    public void limpiarFormulario(){
        textFieldRut.clear();
                textFieldNombreC.clear();
                textFieldApellido.clear();
                textFieldCorreo.clear();
                textFieldDomicilio.clear();
                datePickerOrden.setValue(null);//o datepicker.getEditor().clear();
                textFieldCodigo.clear();
                textFieldNombre.clear();
                textFieldMarca.clear();
                textFieldPrecio.clear();
                textFieldStock.clear();
                comboBoxC.getSelectionModel().clearSelection();
                comboBoxEstado.getSelectionModel().clearSelection();
                //
                comboBoxTipoMina.getSelectionModel().clearSelection();
                checkEsAcuarelable.setSelected(false);
                //
                comboBoxTipoP.getSelectionModel().clearSelection();
                textFieldMl.clear();


    }

    public boolean AvisoEliminar(String codigo){
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmación de eliminación de Material");
        alerta.setHeaderText("¿Desea eliminar el Material de codigo:"+codigo+"?");
        alerta.setContentText("Esta acción borrará el registro de forma permanente.");
        Optional<ButtonType> respuesta = alerta.showAndWait();
        return respuesta.isPresent() && respuesta.get() == ButtonType.OK;
    }

    public void mostrarMensaje(String mensaje){
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.show();
    }

    @FXML protected void registrarMaterial(){
        try {
            if (textFieldCodigo.getText().isBlank() || textFieldNombre.getText().isBlank() || textFieldMarca.getText().isBlank()
            || comboBoxC.getValue()==null ||  textFieldStock.getText().isBlank()){
                labelMessage.setText("Complete todos los campos obligatorios");
                return;
            }
            String codigo=textFieldCodigo.getText().trim();
            String nombre=textFieldNombre.getText().trim();
            String marca=textFieldMarca.getText().trim();
            String calidad=comboBoxC.getValue();
            //double precio= Double.parseDouble(textFieldPrecio.getText());
            String estado=comboBoxEstado.getValue();


            int stock= Integer.parseInt(textFieldStock.getText().trim());
            if (stock<0){
                labelMessage.setText("stock no puede ser un numero negativo");
                return;
            }

            Cliente cliente=new Cliente();
            cliente.setRut(textFieldAsigR.getText().trim());

            String tipo=comboBoxTm.getValue();

            Material mat;
                if (tipo.equals("PINTURA")){
                if (codigo.length()!=3 && !codigo.startsWith("P")){
                    labelMessage.setText("Codigo para pintura empieza con P y tiene 3 digitos!");
                    return;
                }
                int ml= Integer.parseInt(textFieldMl.getText().trim());

                if(textFieldMl.getText().isBlank()){
                    labelMessage.setText("Ingrese cantidad de ml de la pintura");
                    return;
                }
                String tipoPintura=comboBoxTipoP.getValue();
                if (comboBoxTm.getValue()==null){
                    labelMessage.setText("Seleccione un tipo de pintura");
                    return;
                }

                //textFieldPrecio.setText(precio+"");
                mat=new Pintura(codigo,nombre,marca,calidad,0,stock,estado,tipo,cliente,ml,tipoPintura);

            } else if (tipo.equals("LAPIZ")) {
                if (codigo.length()!=4 &&  !codigo.startsWith("L")){
                    labelMessage.setText("Codigo para lapiz empieza con L y tiene 4 digitos!");
                    return;
                }

                String mina=comboBoxTipoMina.getValue();
                if (comboBoxTipoMina.getValue()==null){
                    labelMessage.setText("Ingrese tipo de mina");
                    return;
                }
                boolean esAcuarelable=checkEsAcuarelable.isSelected();

                mat=new Lapiz(codigo,nombre,marca,calidad,0,stock,estado,tipo,cliente, mina, esAcuarelable);

            }
                else{
                labelMessage.setText("Tipo de material no valido!");
                return;
            }mat.calcularPrecio();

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
        if (textFieldRut.getText().isBlank() ||textFieldNombreC.getText().isBlank() || textFieldApellido.getText().isBlank() || textFieldCorreo.getText().isBlank() || textFieldDomicilio.getText().isBlank()){
            labelMessage.setText("Complete todos los campos para continuar");
            return;
        }
        try {


            String rut= textFieldRut.getText();
            if (rut.length()!=9){
                labelMessage.setText("Rut tiene 9 digitos");
                return;
            }
            String nombreC=textFieldNombreC.getText();
            if (nombreC.length()>30){
                labelMessage.setText("Nombre no puede tener mas de 30 digitos");
                return;
            }
            String apellidoC=textFieldApellido.getText();
            if (apellidoC.length()>30){
                labelMessage.setText("Apellido no puede tener mas de 30 digitos");
                return;
            }
            String correo=textFieldCorreo.getText();
            if (correo.length()>320){
                labelMessage.setText("Correo no puede tener mas de 30 digitos");
                return;
            }
            String domicilio=textFieldDomicilio.getText();
            if (domicilio.length()>30){
                labelMessage.setText("Domicilio no puede tener mas de 30 digitos");
                return;
            }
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

    @FXML protected void modificarMaterial() {
        try {
            if (textFieldCodigo.getText().isBlank() || textFieldNombre.getText().isBlank() || textFieldMarca.getText().isBlank()
                    || comboBoxC.getValue() == null || textFieldPrecio.getText().isBlank() || textFieldStock.getText().isBlank()) {
                labelMessage.setText("Complete todos los campos obligatorios");
                return;
            }
            String codigo = textFieldCodigo.getText(); //no se puede editar el codigo
            textFieldCodigo.setDisable(true);
            String nombre = textFieldNombre.getText();
            String marca = textFieldMarca.getText();
            String calidad = comboBoxC.getValue();
            double precio = Double.parseDouble(textFieldPrecio.getText());
            if (precio < 0) {//eliminar
                labelMessage.setText("precio no puede ser menor a 0");
                return;
            }
            int stock = Integer.parseInt(textFieldStock.getText());
            if (stock < 0) {
                labelMessage.setText("stock no puede ser un numero negativo");
                return;
            }
            String estado=comboBoxEstado.getValue();
            List<String> orden=List.of("STOCK TIENDA","ENVIADO","RECIBIDO","SIN STOCK");
            String actual=new MaterialRepository().obtenerMaterial(codigo).getEstado();

            if(actual.equals("SIN STOCK") || orden.indexOf(estado)< orden.indexOf(actual)){
                mostrarMensaje("No se puede cambiar a un estado anterior");
                return;
            }



            Cliente cliente=new Cliente();

            cliente.setRut(textFieldAsigR.getText().trim());


            String tipo = comboBoxTm.getValue();
            Material mat;
            if (tipo.equals("PINTURA")) {
                if (codigo.length() != 3 && !codigo.startsWith("P")) {
                    labelMessage.setText("Codigo de pintura tiene que ser de 3 digitos y empezar con P");
                    return;
                }
                int ml = Integer.parseInt(textFieldMl.getText());
                if (textFieldMl.getText().isBlank()) {
                    labelMessage.setText("Ingrese cantidad de ml de la pintura");
                    return;
                }
                String tipoPintura = comboBoxTipoP.getValue();
                if (comboBoxTm.getValue() == null) {
                    labelMessage.setText("Seleccione un tipo de pintura");
                    return;
                }
                mat = new Pintura(codigo,nombre, marca, calidad, precio, stock, estado,tipo,cliente, ml, tipoPintura);

            } else if (tipo.equals("LAPIZ")) {
                if (codigo.length() != 4 && !codigo.startsWith("L")) {
                    labelMessage.setText("Codigo de lapiz tiene que ser de 4 digitos y empezar con LO");
                    return;
                }

                String mina = comboBoxTipoMina.getValue();
                if (comboBoxTipoMina.getValue() == null) {
                    labelMessage.setText("Ingrese tipo de mina");
                    return;
                }
                boolean esAcuarelable = checkEsAcuarelable.isSelected();

                mat = new Lapiz(codigo, nombre, marca, calidad, precio, stock,estado, tipo,cliente, mina, esAcuarelable);
            }else{
                labelMessage.setText("Tipo de material no valido!");
                return;
            }
            mat.calcularPrecio();
            boolean resp = new MaterialRepository().modificarMaterial(mat);
            if (resp) {
                mostrarMensaje("Material modificado");
                limpiarFormulario();
                cargarTabla();
            } else {
                mostrarMensaje("MATERIAL NO MODIFICADO!!!");
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());


        }
    }
    @FXML protected void eliminarMaterial() {
        try {

        /*if(textFieldCodigo.getText().isBlank()){
            labelMessage.setText("Seleccione un material a eliminar");
            return;
        }*/
            String codigo=tableViewTablaMC.getSelectionModel().getSelectedItem().getCodigo();
            if(codigo== null){
                mostrarMensaje("haga click en una fila de la tabla");
                return;
            }
            if (AvisoEliminar(codigo)) {
                boolean resp = new MaterialRepository().eliminarMaterial(codigo);
                if(resp){
                    mostrarMensaje("Material eliminado");
                    limpiarFormulario();
                    cargarTabla();
                }else{
                    mostrarMensaje("Material no eliminado!");
                }
            }

            }catch (Exception ex) {
                labelMessage.setText(ex.getMessage());
            }
        }

    @FXML protected void buscarMaterial() {
        if(textFieldBuscarM.getText().isBlank()){
            labelMessage.setText("Seleccione un codigo a buscar");
            return;
        }
        String codigo=textFieldBuscarM.getText();
        try {
            Material m = new MaterialRepository().obtenerMaterial(codigo);
            if(m==null){
                mostrarMensaje("MATERIAL NO EXISTE");
                return;
            }
            textFieldCodigo.setText(m.getCodigo());
            textFieldNombre.setText(m.getNombre());
            textFieldMarca.setText(m.getMarca());
            comboBoxC.setValue(m.getCalidad());
            textFieldPrecio.setText(m.getPrecio()+"");
            textFieldStock.setText(m.getStock()+"");
            comboBoxEstado.setValue(m.getEstado());
            textFieldAsigR.setText(m.getCliente().getRut());
            if (m instanceof Lapiz l){
                comboBoxTm.setValue("LAPIZ");
                comboBoxTipoMina.setValue(l.getMina());
                checkEsAcuarelable.setSelected(l.isEsAcuarelable());
            } else if (m instanceof Pintura p) {
                comboBoxTm.setValue("PINTURA");
                textFieldMl.setText(p.getMl()+"");
                comboBoxTipoP.setValue(p.getTipoP());
            }
            textFieldPrecio.setText(String.valueOf(m.getPrecio()));
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }


    }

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
