package com.catastro.model;


public class Predio {

    private String npn;        
    private String municipio;
    private String direccion;
    private String ficha;

    public Predio(String npn, String municipio, String direccion, String ficha) {
        this.npn = npn;
        this.municipio = municipio;
        this.direccion = direccion;
        this.ficha = ficha;
    }

    public String getNpn()        { return npn; }
    public String getMunicipio()  { return municipio; }
    public String getDireccion()  { return direccion; }
    public String getFicha()      { return ficha; }

    public String getCampo(int columna) {
        switch (columna) {
            case 0: return npn;
            case 1: return municipio;
            case 2: return direccion;
            case 3: return ficha;
            default: return npn;
        }
    }

    public String[] toArray() {
        return new String[]{ npn, municipio, direccion, ficha };
    }
}
