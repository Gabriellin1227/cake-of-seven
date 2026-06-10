package br.com.cakeofseven.components;

public class EstacaoComponent {
    private String name;
    private int tipoEST; //1 massa, 2 cobertura, 3 topping
    private String[] itensDisp;
    private int xPos;

    public EstacaoComponent(String name, int tipoEST, String[] itensDisp, int xPos) {
        this.name = name;
        this.tipoEST = tipoEST;
        this.itensDisp = itensDisp;
        this.xPos = xPos;
    }

    public String getName() { return name; }
    public int getTipoEST() { return tipoEST; }
    public String[] getItensDisp() { return itensDisp; }
    public int getXPos() { return xPos; }
}
