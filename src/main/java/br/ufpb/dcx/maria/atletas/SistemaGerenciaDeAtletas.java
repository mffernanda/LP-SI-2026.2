package br.ufpb.dcx.maria.atletas;

import java.util.List;

public interface SistemaGerenciaDeAtletas {
    public void cadastrarAtleta(String codigoAtleta, int idade, List<Telefone> telefones);
    public List<Atleta> pesquisarAtletasComIdadeEntre(int idadeInferior, int idadeSuperior);
    public int pesquisarMaiorIdadeDosAtletas();
    public void cadastrarTelefoneDeAtleta(String codigoAtleta, Telefone tel)
            throws AtletaNaoExisteException;
    public boolean apagarTelefoneDeAtleta(String codigoAtleta, Telefone tel);
}