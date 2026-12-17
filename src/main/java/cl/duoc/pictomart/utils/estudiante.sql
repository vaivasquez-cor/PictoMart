CREATE DATABASE pictomart;
USE pictomart;

CREATE TABLE CLIENTE(
                        RUT VARCHAR(9) PRIMARY KEY,
                        NOMBRE_CLIENTE VARCHAR(30) NOT NULL,
                        APELLIDO VARCHAR(30) NOT NULL,
                        CORREO VARCHAR(320) UNIQUE NOT NULL,
                        DOMICILIO VARCHAR(30) NOT NULL,
                        fechaOrden DATE NOT NULL
);

CREATE TABLE MATERIAL(
                         CODIGO VARCHAR(4) PRIMARY KEY,
                         NOMBRE VARCHAR(30) NOT NULL,
                         MARCA VARCHAR(30) NOT NULL,
                         CALIDAD VARCHAR(30) NOT NULL,
                         PRECIO INT NOT NULL,
                         STOCK INT NOT NULL,
                         ESTADO VARCHAR(30) NOT NULL,
                         TIPO VARCHAR(8) NOT NULL,
                         MINA VARCHAR(30),
                         ES_ACUARELABLE BOOLEAN,
                         ML INT,
                         TIPO_P VARCHAR(30),
                         FK_RUT_CLIENTE VARCHAR(9) NOT NULL,
                         CONSTRAINT CHK_ML CHECK (ML BETWEEN 20 AND 100),
                         CONSTRAINT FK_RUT_CLIENTE FOREIGN KEY (FK_RUT_CLIENTE) REFERENCES CLIENTE(RUT)
);

INSERT INTO CLIENTE VALUES ('123456789','LUCIA','CORDOVA','lucia@hotmail.com',
                            'Av. Concha y Toro 1340','2026-12-10');

INSERT INTO MATERIAL VALUES ('L123','AQUAMARINE','PRISMACOLOR','PROFESIONAL',
                             1650,5,'STOCK TIENDA','LAPIZ','CREMOSA',TRUE,NULL,NULL,'123456789');

INSERT INTO MATERIAL VALUES ('P12','CADMIO','WINSOR AND NEWTON','PROFESIONAL',
                             3000,6,'STOCK TIENDA','PINTURA',NULL,NULL,20,'OLEO','123456789');