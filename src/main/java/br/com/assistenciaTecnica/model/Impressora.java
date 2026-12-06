package br.com.assistenciaTecnica.model;
import java.time.LocalDate;

public class Impressora {

    private int id;
    private String marca;
    private String modelo;
    private LocalDate dataGarantia;
    private String numeroSerie;
    private String tipoPosse;

    public Impressora() {
    }

    public Impressora(int id, String marca, String modelo, LocalDate dataGarantia, String numeroSerie, String tipoPosse) {

        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.dataGarantia = dataGarantia;
        this.numeroSerie = numeroSerie;
        this.tipoPosse = tipoPosse;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public LocalDate getDataGarantia() {
        return dataGarantia;
    }

    public void setDataGarantia(LocalDate dataGarantia) {
        this.dataGarantia = dataGarantia;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public String getTipoPosse() {
        return tipoPosse;
    }

    public void setTipoPosse(String tipoPosse) {
        this.tipoPosse = tipoPosse;
    }

    public boolean verificarGarantia() {
        return !LocalDate.now().isAfter(dataGarantia);
    }
}