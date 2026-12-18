# Modelo Entidad-Relación (3FN) - MG Motor

Versión en texto del diagrama (`MER_MGMotor.png`). GitHub y varios editores Markdown renderizan Mermaid.

```mermaid
erDiagram
    TIPO_VEHICULO ||--o{ VEHICULO : clasifica
    VEHICULO ||--o{ VENTA : "se vende en"
    CLIENTE ||--o{ VENTA : realiza

    TIPO_VEHICULO {
        INT id_tipo PK
        VARCHAR nombre_tipo UK
    }
    VEHICULO {
        VARCHAR codigo_unidad PK
        VARCHAR vin UK
        VARCHAR modelo
        INT anio
        VARCHAR color
        DECIMAL precio_base
        VARCHAR estado
        INT id_tipo FK
        VARCHAR carroceria
        VARCHAR transmision
        DECIMAL rendimiento
        VARCHAR traccion
        INT maletero_litros
        INT filas_asientos
        INT autonomia_km
        DECIMAL bateria_kwh
        VARCHAR tipo_cargador
    }
    CLIENTE {
        VARCHAR rut PK
        VARCHAR nombre
        VARCHAR correo
        VARCHAR telefono
    }
    VENTA {
        VARCHAR codigo_venta PK
        DATE fecha_venta
        VARCHAR medio_pago
        DECIMAL monto_final
        VARCHAR rut_cliente FK
        VARCHAR codigo_unidad FK
    }
```
