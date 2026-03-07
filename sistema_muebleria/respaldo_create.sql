 

CREATE SEQUENCE public.cliente_id_cliente_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

CREATE SEQUENCE public.empleado_id_empleado_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

CREATE SEQUENCE public.mueble_id_mueble_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

CREATE SEQUENCE public.venta_id_venta_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

CREATE SEQUENCE public.detalle_venta_id_detalle_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;
 
CREATE TABLE public.cliente (
    id_cliente integer NOT NULL DEFAULT nextval('public.cliente_id_cliente_seq'),
    nombre character varying(100) NOT NULL,
    cedula character varying(15) NOT NULL,
    telefono character varying(20),
    direccion text,
    CONSTRAINT cliente_pkey PRIMARY KEY (id_cliente),
    CONSTRAINT cliente_cedula_key UNIQUE (cedula)
);

CREATE TABLE public.empleado (
    id_empleado integer NOT NULL DEFAULT nextval('public.empleado_id_empleado_seq'),
    nombre character varying(100) NOT NULL,
    cargo character varying(50),
    salario numeric(10,2),
    CONSTRAINT empleado_pkey PRIMARY KEY (id_empleado)
);

CREATE TABLE public.mueble (
    id_mueble integer NOT NULL DEFAULT nextval('public.mueble_id_mueble_seq'),
    nombre character varying(100) NOT NULL,
    tipo character varying(50),
    precio numeric(10,2) NOT NULL,
    stock integer NOT NULL,
    CONSTRAINT mueble_pkey PRIMARY KEY (id_mueble)
);

CREATE TABLE public.venta (
    id_venta integer NOT NULL DEFAULT nextval('public.venta_id_venta_seq'),
    id_cliente integer,
    id_empleado integer,
    fecha date DEFAULT CURRENT_DATE,
    total numeric(10,2),
    id_mueble integer,  -- Posible referencia directa a un mueble (aunque se use detalle)
    CONSTRAINT venta_pkey PRIMARY KEY (id_venta)
);

CREATE TABLE public.detalle_venta (
    id_detalle integer NOT NULL DEFAULT nextval('public.detalle_venta_id_detalle_seq'),
    id_venta integer,
    id_mueble integer,
    cantidad integer NOT NULL,
    subtotal numeric(10,2),
    CONSTRAINT detalle_venta_pkey PRIMARY KEY (id_detalle)
);

 

ALTER TABLE public.venta
    ADD CONSTRAINT venta_id_cliente_fkey FOREIGN KEY (id_cliente)
    REFERENCES public.cliente (id_cliente);

ALTER TABLE public.venta
    ADD CONSTRAINT venta_id_empleado_fkey FOREIGN KEY (id_empleado)
    REFERENCES public.empleado (id_empleado);

ALTER TABLE public.venta
    ADD CONSTRAINT fk_mueble FOREIGN KEY (id_mueble)
    REFERENCES public.mueble (id_mueble);

ALTER TABLE public.detalle_venta
    ADD CONSTRAINT detalle_venta_id_venta_fkey FOREIGN KEY (id_venta)
    REFERENCES public.venta (id_venta);

ALTER TABLE public.detalle_venta
    ADD CONSTRAINT detalle_venta_id_mueble_fkey FOREIGN KEY (id_mueble)
    REFERENCES public.mueble (id_mueble);


 
ALTER TABLE public.mueble
ADD COLUMN iva_porcentaje numeric(5,2) NOT NULL DEFAULT 0;
 
ALTER TABLE public.venta
DROP COLUMN id_mueble; 
ALTER TABLE public.venta
ADD COLUMN subtotal numeric(10,2) NOT NULL DEFAULT 0,
ADD COLUMN iva_total numeric(10,2) NOT NULL DEFAULT 0;
 
ALTER TABLE public.detalle_venta
ADD COLUMN iva_monto numeric(10,2) NOT NULL DEFAULT 0;
 

 
 

 