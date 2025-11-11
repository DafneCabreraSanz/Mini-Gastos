package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Gasto {
    private Integer id;
    private String concepto;
    private BigDecimal importe;
    private Categoria categoria;
    private int diaSemana;      // 1..7
    private LocalDate fechaAlta;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getConcepto() { return concepto; }
    public void setConcepto(String concepto) { this.concepto = concepto; }
    public BigDecimal getImporte() { return importe; }
    public void setImporte(BigDecimal importe) { this.importe = importe; }
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public int getDiaSemana() { return diaSemana; }
    public void setDiaSemana(int diaSemana) { this.diaSemana = diaSemana; }
    public LocalDate getFechaAlta() { return fechaAlta; }
    public void setFechaAlta(LocalDate fechaAlta) { this.fechaAlta = fechaAlta; }
}
