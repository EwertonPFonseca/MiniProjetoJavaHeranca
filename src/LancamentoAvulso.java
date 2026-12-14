
// Declara que LancamentoAvulso herda atributos e métodos de Lancamento
public class LancamentoAvulso extends Lancamento{
  //Construtor que recebe os dados básicos de um lançamento avulso
  public  LancamentoAvulso(String id, String descricao,double valorTotal){
    //repassa os tres valores para o construtor da classe mãe (Lancamento)
    super(id,descricao,valorTotal);
  }

  //Indica ao compilador que estamos implementando o método abstrato da classe mãe
  @Override 
  public String getTipo(){
    return "AVULSO";

  }

  @Override
  public double valorMes(){
    return  getValorTotal();
  }


}
