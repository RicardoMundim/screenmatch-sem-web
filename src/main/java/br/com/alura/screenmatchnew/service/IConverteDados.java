package br.com.alura.screenmatchnew.service;

public interface IConverteDados {

    <T> T obterDados(String json, Class<T> classe);

}
