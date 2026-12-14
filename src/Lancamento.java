
// Define a classe base abstrata: serve de molde comum e não pode ser instanciada
//diretamente com "new Lancamento()"
public abstract class Lancamento {
  
  //atributo imutáveis (final) que guarda as informações de cada lançamento
  private final String id;
  private final String descricao;
  private final double valorTotal;

  // Construtor chamado pelas classes filhas (via super) para inicializar os atributos comuns
  public  Lancamento(String id,String descricao, double valorTotal){
    this.id=id;
    this.descricao = descricao;
    this.valorTotal=valorTotal;
  }

   // Método público de leitura (getter) para acessar o id fora da classe
  public String getId() {return id;}
  public  String getDescricao() {return descricao;}
  public double getValorTotal() {return  valorTotal;}

  // Método abstrato: obriga cada classe filha a informar qual é o seu tipo em texto
  public abstract String getTipo();
  // Método abstrato: obriga cada classe filha a definir sua própria regra de cálculo mensal
  public abstract double valorMes();

}
