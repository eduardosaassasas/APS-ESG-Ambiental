import java.util.ArrayList;
import java.util.List;

abstract class Indicador {
    protected String nome;
    protected double valorBase;

    public Indicador(String nome, double valorBase) {
        this.nome = nome;
        this.valorBase = valorBase;
    }

    public abstract double calcularImpacto();
}

class IndicadorCO2 extends Indicador {
    private double fatorEmissao = 0.85; //

    public IndicadorCO2(double consumoLitros) {
        super("Emissões de Carbono", consumoLitros);
    }

    @Override
    public double calcularImpacto() {
        return this.valorBase * fatorEmissao;
    }
}

class IndicadorRuido extends Indicador {
    private int limiteDB = 70;

    public IndicadorRuido(double decibeis) {
        super("Poluição Sonora", decibeis);
    }

    public boolean verificarAlerta() {
        return this.valorBase > limiteDB;
    }

    @Override
    public double calcularImpacto() {
        return this.valorBase; // 
    }
}

class Meta {
    private String descricao;
    private double valorAlvo;
    private String prazo;

    public Meta(String descricao, double valorAlvo, String prazo) {
        this.descricao = descricao;
        this.valorAlvo = valorAlvo;
        this.prazo = prazo;
    }

    public void validarSMART() {
        if (prazo != null && valorAlvo > 0) {
            System.out.println("Meta SMART validada: " + descricao);
        }
    }
}

public class SistemaESG {
    public static void main(String[] args) {
        System.out.println("--- SISTEMA DE MONITORAMENTO AMBIENTAL ESG ---");

      
        IndicadorCO2 emissao = new IndicadorCO2(1000); 
        IndicadorRuido ruido = new IndicadorRuido(85);

      
        Meta metaCO2 = new Meta("Reduzir emissões", 15.0, "31/12/2026");
        metaCO2.validarSMART();

      
        System.out.println("Impacto de CO2: " + emissao.calcularImpacto() + " tCO2e");
        System.out.println("Alerta de Ruído Crítico: " + ruido.verificarAlerta());
    }
}
