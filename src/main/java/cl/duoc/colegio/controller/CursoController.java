package cl.duoc.colegio.controller;

import cl.duoc.colegio.model.Curso;
import cl.duoc.colegio.model.Especialidad;
import cl.duoc.colegio.model.Humanista;
import cl.duoc.colegio.model.Profesor;
import cl.duoc.colegio.repository.CursoRepository;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.skin.ComboBoxListViewSkin;

import java.time.LocalDate;
import java.util.ArrayList;

public class CursoController {
    public Label labelTipo;
    public Label labelCodigo;
    public Label labelNombre;
    public Label labelEstado;
    public Label labelCantidadAlumnos;
    public Label labelProfesor;
    public Label labelFechaInicio;
    public Label labelFechaTermino;
    public Label labelEnsayosPaes;
    public Label labelEsDiurno;
    public Label labelEspecialidad;
    public Label labelAsignaturasPropias;
    public ComboBox<String> comboBoxTipo;
    public TextField textFieldCodigo;
    public TextField textFieldNombre;
    public ComboBox<String> comboBoxEstado;
    public TextField textFieldCantidadAlumnos;
    public ComboBox<String> comboBoxProfesor;
    public DatePicker datePickerFechaInicio;
    public DatePicker datePickerFechaTermino;
    public TextField textFieldEnsayosPaes;
    public CheckBox checkBoxEsDiurno;
    public TextField textFieldEspecialidad;
    public TextField textFieldAsignaturasPropias;
    public Button buttonAgregar;
    public Button buttonModificar;
    public Button buttonEliminar;
    public Button buttonBuscar;
    public Label labelMensaje;
    public TableView<Curso> tableViewCursos;
    public TableColumn<Curso,String> tableColumnCodigo;
    public TableColumn<Curso,String> tableColumnNombre;
    public TableColumn<Curso,String> tableColumnTipo;
    public TableColumn<Curso,String> tableColumnEstado;
    public TableColumn<Curso,String> tableColumnProfesor;
    public TableColumn<Curso,Integer> tableColumnPresupuesto;
    public Label labelCantidadCursos;
    public Label labelPresupuestoTotal;

    public void cargarTabla(){
        try {
            tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
            tableColumnNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
            tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
            tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
            tableColumnProfesor.setCellValueFactory(dato -> new SimpleStringProperty( dato.getValue().getProfesorJefe().getNombre() ));
            tableColumnPresupuesto.setCellValueFactory(dato -> new SimpleIntegerProperty( calcularPresupuesto(dato.getValue()) ).asObject());

            cursos = new CursoRepository().verCursos();
            ObservableList<Curso> data = FXCollections.observableArrayList( cursos );
            tableViewCursos.setItems(data);
            actualizarIndicadores();
        }catch (Exception ex){
            mostrarMensaje( ex.getMessage() );
        }
    }

    ArrayList<Curso> cursos = new ArrayList<>();

    @FXML
    public void initialize(){
        cargarTabla();
        comboBoxTipo.getItems().addAll("Humanista","Especialidad");
        comboBoxEstado.getItems().addAll("Semestre 1","Semestre 2","Vacaciones");
        cargarProfesores();
        comboBoxTipo.setOnAction(evento->{
            String tipo = comboBoxTipo.getValue();
            if("Humanista".equals(tipo)){
                textFieldEnsayosPaes.setDisable(false);
                checkBoxEsDiurno.setDisable(false);
                textFieldEspecialidad.setDisable(true);
                textFieldAsignaturasPropias.setDisable(true);
            }else if("Especialidad".equals(tipo)){
                textFieldEnsayosPaes.setDisable(true);
                checkBoxEsDiurno.setDisable(true);
                textFieldEspecialidad.setDisable(false);
                textFieldAsignaturasPropias.setDisable(false);
            }
        });
    }

    @FXML
    public void agregarCurso() {
        try{
            if(comboBoxTipo.getValue()==null){
                labelMensaje.setText("Debe seleccionar tipo!");
                return;
            }
            if(comboBoxEstado.getValue()==null){
                labelMensaje.setText("Debe seleccionar estado!");
                return;
            }
            if(comboBoxProfesor.getValue()==null){
                labelMensaje.setText("Debe seleccionar profesor jefe!");
                return;
            }

            Curso c;
            String codigo = textFieldCodigo.getText();
            String nombre = textFieldNombre.getText();
            String estado = comboBoxEstado.getValue();
            LocalDate fechaInicio = datePickerFechaInicio.getValue();
            LocalDate fechaTermino = datePickerFechaTermino.getValue();
            int cantidadAlumnos = Integer.parseInt(textFieldCantidadAlumnos.getText());
            Profesor profesorJefe = new CursoRepository().verProfesor( comboBoxProfesor.getValue() );

            String tipo = comboBoxTipo.getValue();
            if(tipo.equals("Humanista")){
                int ensayosPaes = Integer.parseInt(textFieldEnsayosPaes.getText());
                boolean esDiurno = checkBoxEsDiurno.isSelected();
                c = new Humanista(codigo,nombre,estado,fechaInicio,fechaTermino,cantidadAlumnos,profesorJefe,ensayosPaes,esDiurno);
            }else{
                String especialidad = textFieldEspecialidad.getText();
                int asignaturasPropias = Integer.parseInt(textFieldAsignaturasPropias.getText());
                c = new Especialidad(codigo,nombre,estado,fechaInicio,fechaTermino,cantidadAlumnos,profesorJefe,especialidad,asignaturasPropias);
            }

            boolean resp = new CursoRepository().agregarCurso(c);
            if(resp){
                cargarTabla();
                mostrarMensaje("CURSO AGREGADO.");
                limpiar();
            }else{
                mostrarMensaje("CURSO NO AGREGADO.");
            }
        } catch (NumberFormatException ex){
            labelMensaje.setText( "Debe ingresar números para campos numéricos." );
        } catch (Exception ex) {
            labelMensaje.setText( ex.getMessage() );
        }
    }

    @FXML
    public void eliminarCurso() {
        try{
            Curso c = tableViewCursos.getSelectionModel().getSelectedItem();
            if(c==null){
                labelMensaje.setText("Debe seleccionar un curso!");
                return;
            }
            boolean resp = new CursoRepository().eliminarCurso( c.getCodigo() );
            if(resp){
                cargarTabla();
                limpiar();
                mostrarMensaje("CURSO ELIMINADO.");
            }else{
                mostrarMensaje("CURSO NO EXISTE.");
            }
        }catch (Exception ex){
            labelMensaje.setText( ex.getMessage() );
        }
    }

    @FXML
    public void buscarCurso() {
        try{
            String codigo = textFieldCodigo.getText();
            Curso c = new CursoRepository().verCurso(codigo);
            if(c==null){
                labelMensaje.setText("Curso no existe!");
                return;
            }
            String tipo = c.getClass().getSimpleName();
            comboBoxTipo.setValue( tipo );
            textFieldCodigo.setText( c.getCodigo() );
            textFieldNombre.setText( c.getNombre() );
            comboBoxEstado.setValue( c.getEstado() );
            textFieldCantidadAlumnos.setText( c.getCantidadAlumnos()+"" );
            comboBoxProfesor.setValue( c.getProfesorJefe().getRut() );
            datePickerFechaInicio.setValue( c.getFechaInicio() );
            datePickerFechaTermino.setValue( c.getFechaTermino() );
            if(c instanceof Humanista h){
                textFieldEnsayosPaes.setText( h.getEnsayosPaes()+"" );
                checkBoxEsDiurno.setSelected( h.isEsDiurno() );
            }else if(c instanceof Especialidad e){
                textFieldEspecialidad.setText( e.getEspecialidad() );
                textFieldAsignaturasPropias.setText( e.getAsignaturasPropias()+"" );
            }
        }catch (Exception ex){
            labelMensaje.setText( ex.getMessage() );
        }
    }

    @FXML
    public void modificarCurso() {
        try{
            if(comboBoxTipo.getValue()==null){
                labelMensaje.setText("Debe seleccionar tipo!");
                return;
            }
            if(comboBoxEstado.getValue()==null){
                labelMensaje.setText("Debe seleccionar estado!");
                return;
            }
            if(comboBoxProfesor.getValue()==null){
                labelMensaje.setText("Debe seleccionar profesor jefe!");
                return;
            }

            Curso c;
            String codigo = textFieldCodigo.getText();
            String nombre = textFieldNombre.getText();
            String estado = comboBoxEstado.getValue();
            LocalDate fechaInicio = datePickerFechaInicio.getValue();
            LocalDate fechaTermino = datePickerFechaTermino.getValue();
            int cantidadAlumnos = Integer.parseInt(textFieldCantidadAlumnos.getText());
            Profesor profesorJefe = new CursoRepository().verProfesor( comboBoxProfesor.getValue() );

            String tipo = comboBoxTipo.getValue();
            if(tipo.equals("Humanista")){
                int ensayosPaes = Integer.parseInt(textFieldEnsayosPaes.getText());
                boolean esDiurno = checkBoxEsDiurno.isSelected();
                c = new Humanista(codigo,nombre,estado,fechaInicio,fechaTermino,cantidadAlumnos,profesorJefe,ensayosPaes,esDiurno);
            }else{
                String especialidad = textFieldEspecialidad.getText();
                int asignaturasPropias = Integer.parseInt(textFieldAsignaturasPropias.getText());
                c = new Especialidad(codigo,nombre,estado,fechaInicio,fechaTermino,cantidadAlumnos,profesorJefe,especialidad,asignaturasPropias);
            }

            boolean resp = new CursoRepository().modificarCurso(c);
            if(resp){
                cargarTabla();
                mostrarMensaje("CURSO MODIFICADO.");
                limpiar();
            }else{
                mostrarMensaje("CURSO NO EXISTE.");
            }
        } catch (NumberFormatException ex){
            labelMensaje.setText( "Debe ingresar números para campos numéricos." );
        } catch (Exception ex) {
            labelMensaje.setText( ex.getMessage() );
        }
    }

    //R4: si el profesor jefe tiene 3 o más cursos, el presupuesto bajasad un 10%:
    public int calcularPresupuesto(Curso c){
        int cantidad = 0;
        for(Curso curso : cursos){
            if(curso.getProfesorJefe().getRut().equals( c.getProfesorJefe().getRut() )){
                cantidad++;
            }
        }
        int presupuesto = c.calcularPresupuestoMensual();
        if(cantidad>=3){
            presupuesto = (int)(presupuesto * 0.9);
        }
        return presupuesto;
    }

    //I4: cantidad de cursos y suma del presupuesto:
    public void actualizarIndicadores(){
        int total = 0;
        for(Curso c : cursos){
            total += calcularPresupuesto(c);
        }
        labelCantidadCursos.setText("Cursos registrados: " + cursos.size());
        labelPresupuestoTotal.setText("Presupuesto total: $" + total);
    }

    //método auxiliares:
    public void cargarProfesores(){
        try {
            for(Profesor p : new CursoRepository().verProfesores()){
                comboBoxProfesor.getItems().add( p.getRut() );
            }
        }catch (Exception ex){
            mostrarMensaje( ex.getMessage() );
        }
    }

    public void limpiar(){
        comboBoxTipo.setValue(null);
        comboBoxTipo.setSkin(new ComboBoxListViewSkin<>(comboBoxTipo));
        comboBoxEstado.setValue(null);
        comboBoxEstado.setSkin(new ComboBoxListViewSkin<>(comboBoxEstado));
        comboBoxProfesor.setValue(null);
        comboBoxProfesor.setSkin(new ComboBoxListViewSkin<>(comboBoxProfesor));
        textFieldCodigo.clear();
        textFieldNombre.clear();
        textFieldCantidadAlumnos.clear();
        datePickerFechaInicio.setValue(null);
        datePickerFechaInicio.getEditor().clear();
        datePickerFechaTermino.setValue(null);
        datePickerFechaTermino.getEditor().clear();
        textFieldEnsayosPaes.clear();
        checkBoxEsDiurno.setSelected(false);
        textFieldEspecialidad.clear();
        textFieldAsignaturasPropias.clear();
        labelMensaje.setText("-");

        textFieldEnsayosPaes.setDisable(true);
        checkBoxEsDiurno.setDisable(true);
        textFieldEspecialidad.setDisable(true);
        textFieldAsignaturasPropias.setDisable(true);
    }

    public void mostrarMensaje(String mensaje){
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Información");
        alerta.setContentText(mensaje);
        alerta.show();
    }

}
