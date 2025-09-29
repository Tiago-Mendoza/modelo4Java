package ex5;


public class ServicoCalendario {
    
    private DadosSemana dados = new DadosSemana();

    public String encontrarNomeDoDia(int numero) {
        String[] dias = dados.getDiasDaSemana();
        
        if (numero >= 0 && numero < dias.length) {
            return dias[numero];
        } else {
            return "Dia da semana inválido";
        }
    }
}