INSERT INTO estudiante (estu_id, estu_nombre, estu_apellido, estu_fecha_nacimiento, estu_genero)
VALUES (nextval('seq_estudiante'), 'Genessis', 'Molina', '2003-05-08', 'F');

INSERT INTO profesor (prof_id, prof_nombre, prof_apellido, prof_materia, prof_fecha_nacimiento, prof_genero,prof_sueldo,prof_pasatiempo)
VALUES (nextval('seq_profesor'), 'Alexandra', 'Morales', 'Historia', '1996-09-09', 'F', 1000, 'Dibujar');