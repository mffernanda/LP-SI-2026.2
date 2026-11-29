package br.ufpb.dcx.maria.sistemadejogos;
import java.util.ArrayList;
import java.util.List;

public class SistemaDeJogos implements SistemaControleDeJogos{
    private List <Jogo> jogos;

    public SistemaDeJogos(){
        this.jogos = new ArrayList<>();
    }

    @Override
    public void cadastrarJogo(String codigoJogo, String nomeJogo, double precoJogo, String categoriaJogo, boolean jogoDisponivel)throws JogoJaExisteException {
        if(!JogoJaExisteException(codigoJogo)){
            Jogo j = new Jogo(codigoJogo, nomeJogo, precoJogo, categoriaJogo, jogoDisponivel);
            this.jogos.add(j);
        } else{
            throw new JogoJaExisteException(nomeJogo + " já está cadastrado no sistema");
        }
    }
    public List <Jogo> pesquisarJogosPorCategoria (String categoriaJogo)




}