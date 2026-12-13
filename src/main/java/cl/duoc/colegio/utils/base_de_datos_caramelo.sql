CREATE DATABASE colegio_caramelo;

USE colegio_caramelo;

# Parte que pude rescatar
CREATE TABLE colegio_caramelo.profesor (
    rut VARCHAR(10) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(9) NOT NULL,
    especialidad VARCHAR(50) NOT NULL,
    CONSTRAINT chk_telefono CHECK(telefono LIKE '9%')
);

# Parte del SQL exportado
CREATE TABLE colegio_caramelo.curso (
    codigo varchar(10) NOT NULL,
    nombre varchar(50) NOT NULL,
    estado varchar(50) NOT NULL,
    fecha_inicio date NOT NULL,
    fecha_termino date NOT NULL,
    cantidad_alumnos int(11) NOT NULL,
    rut_profesor varchar(10) NOT NULL,
    tipo varchar(50) NOT NULL,
    especialidad varchar(50) DEFAULT NULL,
    asignaturas_propias int(11) DEFAULT NULL,
    ensayos_paes int(11) DEFAULT NULL,
    es_diurno tinyint(1) DEFAULT NULL,
    CONSTRAINT FK_CURSO_PROFESOR FOREIGN KEY(rut_profesor) REFERENCES colegio_caramelo.profesor(rut),
    CONSTRAINT chk_codigo CHECK(codigo LIKE 'MEDIA-%'),
    CONSTRAINT chk_estado CHECK(estado IN ('Semestre 1', 'Semestre 2', 'Vacaciones')),
    CONSTRAINT chk_asignaturas CHECK(asignaturas_propias BETWEEN 1 AND 7),
    CONSTRAINT chk_ensayos CHECK(ensayos_paes BETWEEN 1 AND 10)
);

INSERT INTO colegio_caramelo.profesor VALUES('12345678-9', 'Paola Acevedo', '923454635', 'Matemáticas');
INSERT INTO colegio_caramelo.profesor VALUES('22345345-1', 'Marcelo Herrera', '919872836', 'Diseño gráfico');
INSERT INTO colegio_caramelo.profesor VALUES('16235097-0', 'Guillermo Altazar', '916452380', 'Lengua');