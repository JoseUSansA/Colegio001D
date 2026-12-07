package cl.duoc.colegio.repository;

import cl.duoc.colegio.model.Curso;
import cl.duoc.colegio.model.Especialidad;
import cl.duoc.colegio.model.Humanista;
import cl.duoc.colegio.model.Profesor;
import cl.duoc.colegio.utils.Conexion;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class CursoRepository {
    private Connection localCone;

    public CursoRepository() {
    }

    public boolean agregarCurso(Curso c) throws SQLException {
        boolean resp = false;
        try{
            localCone = new Conexion().getCone();
            String sql = "INSERT INTO curso VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = localCone.prepareStatement(sql);
            ps.setString(1, c.getCodigo());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getEstado());
            ps.setDate(4, Date.valueOf(c.getFechaInicio()));
            ps.setDate(5, Date.valueOf(c.getFechaTermino()));
            ps.setInt(6, c.getCantidadAlumnos());
            ps.setString(7, c.getProfesorJefe().getRut());
            if(c instanceof Humanista h){
                ps.setString(8, "Humanista");
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.INTEGER);
                ps.setInt(11, h.getEnsayosPaes());
                ps.setBoolean(12, h.isEsDiurno());
            }else if(c instanceof Especialidad e){
                ps.setString(8, "Especialidad");
                ps.setString(9, e.getEspecialidad());
                ps.setInt(10, e.getAsignaturasPropias());
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.BOOLEAN);
            }
            int i = ps.executeUpdate();
            if(i==1){
                resp = true;
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }finally {
            localCone.close();
        }
        return resp;
    }

    public boolean agregarProfesor(Profesor p) throws SQLException {
        boolean resp = false;
        try{
            localCone = new Conexion().getCone();
            String sql = "INSERT INTO profesor VALUES(?,?,?,?)";
            PreparedStatement ps = localCone.prepareStatement(sql);
            ps.setString(1, p.getRut());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getEspecialidad());
            int i = ps.executeUpdate();
            if(i==1){
                resp = true;
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }finally {
            localCone.close();
        }
        return resp;
    }

    public boolean modificarCurso(Curso c) throws SQLException {
        boolean resp = false;
        try{
            localCone = new Conexion().getCone();
            String sql = "UPDATE curso SET nombre=?,estado=?,fecha_inicio=?,fecha_termino=?," +
                         "cantidad_alumnos=?,rut_profesor=?,tipo=?,especialidad=?,asignaturas_propias=?,ensayos_paes=?,es_diurno=? " +
                         "WHERE codigo=?";
            PreparedStatement ps = localCone.prepareStatement(sql);
            ps.setString(12, c.getCodigo());
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getEstado());
            ps.setDate(3, Date.valueOf(c.getFechaInicio()));
            ps.setDate(4, Date.valueOf(c.getFechaTermino()));
            ps.setInt(5, c.getCantidadAlumnos());
            ps.setString(6, c.getProfesorJefe().getRut());
            if(c instanceof Humanista h){
                ps.setString(7, "Humanista");
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.INTEGER);
                ps.setInt(10, h.getEnsayosPaes());
                ps.setBoolean(11, h.isEsDiurno());
            }else if(c instanceof Especialidad e){
                ps.setString(7, "Especialidad");
                ps.setString(8, e.getEspecialidad());
                ps.setInt(9, e.getAsignaturasPropias());
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.BOOLEAN);
            }
            int i = ps.executeUpdate();
            if(i==1){
                resp = true;
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }finally {
            localCone.close();
        }
        return resp;
    }

    public boolean modificarProfesor(Profesor p) throws SQLException {
        boolean resp = false;
        try{
            localCone = new Conexion().getCone();
            String sql = "UPDATE profesor SET nombre=?,telefono=?,especialidad=? WHERE rut=?";
            PreparedStatement ps = localCone.prepareStatement(sql);
            ps.setString(4, p.getRut());
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getTelefono());
            ps.setString(3, p.getEspecialidad());
            int i = ps.executeUpdate();
            if(i==1){
                resp = true;
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }finally {
            localCone.close();
        }
        return resp;
    }

    public boolean eliminarCurso(String codigo) throws SQLException {
        boolean resp = false;
            try{
                localCone = new Conexion().getCone();
                String sql = "DELETE FROM curso WHERE codigo=?";
                PreparedStatement ps = localCone.prepareStatement(sql);
                ps.setString(1, codigo);
                int i = ps.executeUpdate();
                if(i==1){
                    resp = true;
                }
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }finally {
                localCone.close();
            }
        return resp;
    }

    public boolean eliminarProfesor(String rut) throws SQLException {
        boolean resp = false;
        try{
            localCone = new Conexion().getCone();
            String sql = "DELETE FROM profesor WHERE rut=?";
            PreparedStatement ps = localCone.prepareStatement(sql);
            ps.setString(1, rut);
            int i = ps.executeUpdate();
            if(i==1){
                resp = true;
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }finally {
            localCone.close();
        }
        return resp;
    }

    public ArrayList<Profesor> verProfesores() throws SQLException {
        ArrayList<Profesor> profesores = new ArrayList<>();
        try {
            localCone = new Conexion().getCone();
            String sql = "SELECT * FROM profesor";
            PreparedStatement ps = localCone.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Profesor p;
                String rut = rs.getString(1);
                String nombre = rs.getString(2);
                String telefono = rs.getString(3);
                String especialidad = rs.getString(4);
                p = new Profesor(rut, nombre, telefono, especialidad);
                profesores.add(p);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }finally {
            localCone.close();
        }
        return profesores;
    }

    public Profesor verProfesor(String rutBuscar) throws SQLException {
        Connection coneProfe = null;
        Profesor p = null;
        try{
            coneProfe = new Conexion().getCone();
            String sql = "SELECT * FROM profesor WHERE rut=?";
            PreparedStatement ps = coneProfe.prepareStatement(sql);
            ps.setString(1, rutBuscar);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                String rut = rs.getString(1);
                String nombre = rs.getString(2);
                String telefono = rs.getString(3);
                String especialidad = rs.getString(4);
                p = new Profesor(rut, nombre, telefono, especialidad);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }finally {
            if(coneProfe!=null){
                coneProfe.close();
            }
        }
        return p;
    }

    public ArrayList<Curso> verCursos() throws SQLException {
        ArrayList<Curso> cursos = new ArrayList<>();
        try{
            localCone = new Conexion().getCone();
            String sql = "SELECT * FROM curso";
            PreparedStatement ps = localCone.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Curso c;
                String codigo = rs.getString("codigo");
                String nombre = rs.getString("nombre");
                String estado = rs.getString("estado");
                LocalDate fechaInicio = rs.getDate("fecha_inicio").toLocalDate();
                LocalDate fechaTermino = rs.getDate("fecha_termino").toLocalDate();
                int cantidadAlumnos = rs.getInt("cantidad_alumnos");
                String rutProfesor = rs.getString("rut_profesor");
                Profesor profesorJefe = verProfesor(rutProfesor);
                String tipo = rs.getString("tipo");
                if("Humanista".equals(tipo)){
                    int ensayosPaes = rs.getInt("ensayos_paes");
                    boolean esDiurno = rs.getBoolean("es_diurno");
                    c = new Humanista(codigo, nombre, estado, fechaInicio, fechaTermino, cantidadAlumnos, profesorJefe, ensayosPaes, esDiurno);
                    cursos.add(c);
                }else if("Especialidad".equals(tipo)){
                    int asignaturasPropias = rs.getInt("asignaturas_propias");
                    String especialidad = rs.getString("especialidad");
                    c = new Especialidad(codigo, nombre, estado, fechaInicio, fechaTermino, cantidadAlumnos, profesorJefe, especialidad, asignaturasPropias);
                    cursos.add(c);
                }
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }finally {
            localCone.close();
        }
        return cursos;
    }

    public Curso verCurso(String codigoBuscar) throws SQLException {
        Curso c = null;
        try {
            localCone = new Conexion().getCone();
            String sql = "SELECT * FROM curso WHERE codigo=?";
            PreparedStatement ps = localCone.prepareStatement(sql);
            ps.setString(1, codigoBuscar);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                String codigo = rs.getString("codigo");
                String nombre = rs.getString("nombre");
                String estado = rs.getString("estado");
                LocalDate fechaInicio = rs.getDate("fecha_inicio").toLocalDate();
                LocalDate fechaTermino = rs.getDate("fecha_termino").toLocalDate();
                int cantidadAlumnos = rs.getInt("cantidad_alumnos");
                String rutProfesor = rs.getString("rut_profesor");
                Profesor profesorJefe = verProfesor(rutProfesor);
                String tipo = rs.getString("tipo");
                if ("Humanista".equals(tipo)) {
                    int ensayosPaes = rs.getInt("ensayos_paes");
                    boolean esDiurno = rs.getBoolean("es_diurno");
                    c = new Humanista(codigo, nombre, estado, fechaInicio, fechaTermino, cantidadAlumnos, profesorJefe, ensayosPaes, esDiurno);
                } else if ("Especialidad".equals(tipo)) {
                    int asignaturasPropias = rs.getInt("asignaturas_propias");
                    String especialidad = rs.getString("especialidad");
                    c = new Especialidad(codigo, nombre, estado, fechaInicio, fechaTermino, cantidadAlumnos, profesorJefe, especialidad, asignaturasPropias);
                }
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        } finally {
            localCone.close();
        }
        return c;
    }
}
