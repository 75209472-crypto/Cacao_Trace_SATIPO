package com.cacaotrace.domain.model;

public class Finca {

    private final Long id;
    private final String codigoFinca;
    private final String nombre;
    private final String productor;
    private final String distrito;
    private final Double hectareas;
    private final String certificacion;
    private final boolean activa;

    private Finca(Builder builder) {
        this.id = builder.id;
        this.codigoFinca = builder.codigoFinca;
        this.nombre = builder.nombre;
        this.productor = builder.productor;
        this.distrito = builder.distrito;
        this.hectareas = builder.hectareas;
        this.certificacion = builder.certificacion;
        this.activa = builder.activa;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Long getId() { return id; }
    public String getCodigoFinca() { return codigoFinca; }
    public String getNombre() { return nombre; }
    public String getProductor() { return productor; }
    public String getDistrito() { return distrito; }
    public Double getHectareas() { return hectareas; }
    public String getCertificacion() { return certificacion; }
    public boolean isActiva() { return activa; }

    public static class Builder {
        private Long id;
        private String codigoFinca;
        private String nombre;
        private String productor;
        private String distrito;
        private Double hectareas;
        private String certificacion;
        private boolean activa = true;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder codigoFinca(String codigoFinca) { this.codigoFinca = codigoFinca; return this; }
        public Builder nombre(String nombre) { this.nombre = nombre; return this; }
        public Builder productor(String productor) { this.productor = productor; return this; }
        public Builder distrito(String distrito) { this.distrito = distrito; return this; }
        public Builder hectareas(Double hectareas) { this.hectareas = hectareas; return this; }
        public Builder certificacion(String certificacion) { this.certificacion = certificacion; return this; }
        public Builder activa(boolean activa) { this.activa = activa; return this; }

        public Finca build() {
            if (nombre == null || nombre.isBlank()) {
                throw new IllegalArgumentException("El nombre de la finca es obligatorio.");
            }
            if (hectareas == null || hectareas <= 0) {
                throw new IllegalArgumentException("Las hectáreas deben ser mayores a cero.");
            }
            return new Finca(this);
        }
    }
}