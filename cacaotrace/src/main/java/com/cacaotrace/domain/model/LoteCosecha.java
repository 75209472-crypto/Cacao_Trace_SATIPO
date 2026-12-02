package com.cacaotrace.domain.model;

import java.time.LocalDate;

public class LoteCosecha {

    private final Long id;
    private final String codigoLote;
    private final Long fincaId;
    private final String nombreFinca;
    private final String variedadCacao;
    private final LocalDate fechaCosecha;
    private final Double pesoBabaKg;
    private final Double pesoSecoKg;
    private final Double humedadPorcentaje;
    private final String estadoProceso;

    private LoteCosecha(Builder builder) {
        this.id = builder.id;
        this.codigoLote = builder.codigoLote;
        this.fincaId = builder.fincaId;
        this.nombreFinca = builder.nombreFinca;
        this.variedadCacao = builder.variedadCacao;
        this.fechaCosecha = builder.fechaCosecha;
        this.pesoBabaKg = builder.pesoBabaKg;
        this.pesoSecoKg = builder.pesoSecoKg;
        this.humedadPorcentaje = builder.humedadPorcentaje;
        this.estadoProceso = builder.estadoProceso;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Double calcularRendimientoSecado() {
        if (pesoBabaKg == null || pesoBabaKg == 0 || pesoSecoKg == null) {
            return 0.0;
        }
        return Math.round((pesoSecoKg / pesoBabaKg) * 10000.0) / 100.0;
    }

    public Long getId() { return id; }
    public String getCodigoLote() { return codigoLote; }
    public Long getFincaId() { return fincaId; }
    public String getNombreFinca() { return nombreFinca; }
    public String getVariedadCacao() { return variedadCacao; }
    public LocalDate getFechaCosecha() { return fechaCosecha; }
    public Double getPesoBabaKg() { return pesoBabaKg; }
    public Double getPesoSecoKg() { return pesoSecoKg; }
    public Double getHumedadPorcentaje() { return humedadPorcentaje; }
    public String getEstadoProceso() { return estadoProceso; }

    public static class Builder {
        private Long id;
        private String codigoLote;
        private Long fincaId;
        private String nombreFinca;
        private String variedadCacao;
        private LocalDate fechaCosecha;
        private Double pesoBabaKg;
        private Double pesoSecoKg;
        private Double humedadPorcentaje;
        private String estadoProceso = "FERMENTACION";

        public Builder id(Long id) { this.id = id; return this; }
        public Builder codigoLote(String codigoLote) { this.codigoLote = codigoLote; return this; }
        public Builder fincaId(Long fincaId) { this.fincaId = fincaId; return this; }
        public Builder nombreFinca(String nombreFinca) { this.nombreFinca = nombreFinca; return this; }
        public Builder variedadCacao(String variedadCacao) { this.variedadCacao = variedadCacao; return this; }
        public Builder fechaCosecha(LocalDate fechaCosecha) { this.fechaCosecha = fechaCosecha; return this; }
        public Builder pesoBabaKg(Double pesoBabaKg) { this.pesoBabaKg = pesoBabaKg; return this; }
        public Builder pesoSecoKg(Double pesoSecoKg) { this.pesoSecoKg = pesoSecoKg; return this; }
        public Builder humedadPorcentaje(Double humedadPorcentaje) { this.humedadPorcentaje = humedadPorcentaje; return this; }
        public Builder estadoProceso(String estadoProceso) { this.estadoProceso = estadoProceso; return this; }

        public LoteCosecha build() {
            if (fincaId == null) {
                throw new IllegalArgumentException("El lote debe estar asociado a una finca.");
            }
            if (pesoBabaKg == null || pesoBabaKg <= 0) {
                throw new IllegalArgumentException("El peso en baba debe ser mayor a cero.");
            }
            return new LoteCosecha(this);
        }
    }
}