CREATE DATABASE parcial4_db;
USE parcial4_db;

CREATE TABLE categorias_producto (
  id_categoria INT PRIMARY KEY AUTO_INCREMENT,
  nombre_categoria VARCHAR(50)
);

INSERT INTO categorias_producto (nombre_categoria) VALUES
('Electrónica'),
('Oficina'),
('Hogar'),
('Alimentos'),
('Ropa'),
('Ferretería'),
('Limpieza'),
('Tecnología'),
('Papelería'),
('Bebidas');


CREATE TABLE productos (
  id_producto INT PRIMARY KEY AUTO_INCREMENT,
  id_categoria INT,
  cod_producto VARCHAR(50),
  nombre_producto VARCHAR(100),
  descripcion TEXT,
  precio_compra DECIMAL(12,2),
  precio_venta DECIMAL(12,2),
  unidad_medida VARCHAR(50),
  estado_producto ENUM ('activo', 'inactivo'),

  FOREIGN KEY (id_categoria)
  REFERENCES categorias_producto(id_categoria)
);

INSERT INTO productos
(id_categoria, cod_producto, nombre_producto, descripcion,
precio_compra, precio_venta, unidad_medida, estado_producto)
VALUES
(1,'P001','Laptop Dell','Laptop Core i5',600,750,'Unidad','activo'),
(1,'P002','Mouse Logitech','Mouse inalámbrico',10,18,'Unidad','activo'),
(2,'P003','Silla Oficina','Silla ergonómica',45,70,'Unidad','activo'),
(3,'P004','Mesa Comedor','Mesa de madera',120,180,'Unidad','activo'),
(4,'P005','Arroz 25lb','Saco de arroz',20,28,'Bolsa','activo'),
(5,'P006','Camisa Polo','Camisa algodón',12,22,'Unidad','activo'),
(6,'P007','Martillo','Martillo acero',8,15,'Unidad','activo'),
(7,'P008','Detergente','Detergente líquido',5,9,'Botella','activo'),
(8,'P009','Teclado Mecánico','Teclado RGB',35,60,'Unidad','activo'),
(9,'P010','Cuaderno','Cuaderno universitario',1.5,3,'Unidad','activo');



CREATE TABLE proveedores (
  id_proveedor INT PRIMARY KEY AUTO_INCREMENT,
  nombre_proveedor VARCHAR(100),
  nit VARCHAR(30),
  direccion VARCHAR(200),
  telefono VARCHAR(30),
  email VARCHAR(50),
  estado_proveedor ENUM ('activo', 'inactivo')
);

INSERT INTO proveedores
(nombre_proveedor, nit, direccion, telefono, email, estado_proveedor)
VALUES
('Distribuidora Central','1001','San Salvador','7000-0001','prov1@gmail.com','activo'),
('Importadora Tech','1002','Santa Ana','7000-0002','prov2@gmail.com','activo'),
('Office Supply','1003','San Miguel','7000-0003','prov3@gmail.com','activo'),
('Hogar Express','1004','La Libertad','7000-0004','prov4@gmail.com','activo'),
('Food Market','1005','Sonsonate','7000-0005','prov5@gmail.com','activo'),
('Moda SV','1006','Usulután','7000-0006','prov6@gmail.com','activo'),
('Ferretería Mundial','1007','Ahuachapán','7000-0007','prov7@gmail.com','activo'),
('Clean Products','1008','La Unión','7000-0008','prov8@gmail.com','activo'),
('Digital Store','1009','Chalatenango','7000-0009','prov9@gmail.com','activo'),
('Papelería Nacional','1010','Cuscatlán','7000-0010','prov10@gmail.com','activo');



CREATE TABLE detalles_de_proveedor (
  id_detalle_proveedor INT PRIMARY KEY AUTO_INCREMENT,
  id_proveedor INT,
  id_producto INT,
  precio_compra DECIMAL(12,2),
  tiempo_entrega_dias INT,

  FOREIGN KEY (id_proveedor)
  REFERENCES proveedores(id_proveedor),

  FOREIGN KEY (id_producto)
  REFERENCES productos(id_producto)
);

INSERT INTO detalles_de_proveedor
(id_proveedor, id_producto, precio_compra, tiempo_entrega_dias)
VALUES
(1,1,590,5),
(2,2,9,3),
(3,3,42,7),
(4,4,115,10),
(5,5,19,4),
(6,6,11,6),
(7,7,7,2),
(8,8,4,3),
(9,9,33,5),
(10,10,1,1);


CREATE TABLE bodegas (
  id_bodega INT PRIMARY KEY AUTO_INCREMENT,
  nombre_bodega VARCHAR(100),
  ubicacion VARCHAR(200),
  capacidad_max INT,
  estado_bodega ENUM ('activa', 'inactiva')
);

INSERT INTO bodegas
(nombre_bodega, ubicacion, capacidad_max, estado_bodega)
VALUES
('Bodega Central','San Salvador',5000,'activa'),
('Bodega Norte','Chalatenango',3000,'activa'),
('Bodega Sur','La Paz',2500,'activa'),
('Bodega Oriente','San Miguel',4000,'activa'),
('Bodega Occidente','Santa Ana',3500,'activa'),
('Bodega 6','Sonsonate',2000,'activa'),
('Bodega 7','La Unión',1800,'activa'),
('Bodega 8','Cuscatlán',2200,'activa'),
('Bodega 9','Usulután',2700,'activa'),
('Bodega 10','Ahuachapán',1500,'activa');


CREATE TABLE inventarios (
  id_inventario INT PRIMARY KEY AUTO_INCREMENT,
  id_producto INT,
  id_bodega INT,
  stock_actual INT,
  stock_minimo INT,
  stock_maximo INT,
  last_update DATETIME,
  comentarios TEXT,

  FOREIGN KEY (id_producto)
  REFERENCES productos(id_producto),

  FOREIGN KEY (id_bodega)
  REFERENCES bodegas(id_bodega)
);

INSERT INTO inventarios
(id_producto, id_bodega, stock_actual,
stock_minimo, stock_maximo, last_update, comentarios)
VALUES
(1,1,50,10,100,NOW(),'Stock estable'),
(2,2,80,15,150,NOW(),'Buen inventario'),
(3,3,25,5,60,NOW(),'Inventario medio'),
(4,4,12,3,40,NOW(),'Bajo stock'),
(5,5,100,20,200,NOW(),'Alta demanda'),
(6,6,45,10,90,NOW(),'Sin novedades'),
(7,7,60,12,120,NOW(),'Inventario correcto'),
(8,8,70,15,140,NOW(),'Producto de limpieza'),
(9,9,35,8,80,NOW(),'Tecnología'),
(10,10,150,30,300,NOW(),'Papelería');