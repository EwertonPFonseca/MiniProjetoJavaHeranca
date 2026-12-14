public class LancamentoParcelado extends Lancamento {

  // Atributo exclusivo desta subclasse
  private final int parcelas;

  public LancamentoParcelado(String id,String descricao,double valorTotal,int parcelas){
    super(id, descricao,valorTotal);
    // Garante que parcelas seja no mínimo 1, evitando divisão por zero ou número negativo
    this.parcelas = Math.max(1,parcelas);
  }
 
  //Getter específico desta subclasse para expor o número de parcelas
  public int getParcelas(){return parcelas;}

  //Implementa o método abstrato getTipo() da classe mãe
  @Override
  public String getTipo(){
    return "PARCELADO";
  }

   // Sobrescreve o cálculo mensal com a regra própria de parcelamento
  @Override
  public double valorMes(){
    return getValorTotal() /parcelas;
  }
}
