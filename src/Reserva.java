public class Reserva {
    private String nomeHospede;
    private int diasEstadia;
    private int numeroQuarto;

    public Reserva(String nomeHospede, int diasEstadia, int numeroQuarto) {
        this.nomeHospede = nomeHospede;
        this.diasEstadia = diasEstadia;
        this.numeroQuarto = numeroQuarto;
    }

    public String getNomeHospede() {
        return nomeHospede;
    }

    public int getDiasEstadia() {
        return diasEstadia;
    }

    @Override
    public String toString() {
        return "Quarto: " + numeroQuarto + "  |  Hóspede: " + nomeHospede + "  |  Dias: " + diasEstadia;
    }
}
