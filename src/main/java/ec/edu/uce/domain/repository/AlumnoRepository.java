package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Materia;

public interface AlumnoRepository {

    public void crear (Alumno alumno);

    public Alumno buscarPorId (Integer id);

}
