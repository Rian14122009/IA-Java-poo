package com.sgp.util;

public class Validacoespessoa {
    
    private Validacoespessoa(){

    }

    //nome
    
    public static boolean nomeValido(String nome){
        return !(nome == null ||
                 nome.trim().isEmpty() ||
                 nome.matches(".*\\d+.*")
        );
    }

    //mensagem de erro do nome

    public static String mensagemErroNome(String nome){
        if (nome == null ||nome.trim().isEmpty()){
            return "Erro: o nome nao pode ser vazio";            
        }else if (nome.matches(".*\\d+.*")){
            return "Erro: o nome nao pode conter numero";
        }
        return"";
    }
    
    //idade

    public static boolean idadeValida(int idade){
        return idade >= 0 && idade <= 150;
    }
    
    //mesagem de erro da idade

    public static String mensagemErroIdade(int idade){
        if(idade < 0){
            return "Erro: a idade nao pode ser negativa";
        }
        else if (idade > 150){
            return "Erro: idade invalida";
        }
    
    return "";  
    }

    //altura 

    public static boolean alturaValidade(double altura){
        return altura >= 0 && altura <= 2.5;    
    }

    //mesagem de erro idade 

    public static String mensagemErroAltura(double altura){
        if(altura < 0){
            return "Erro: a altura nao pode ser negativa";
        }
        else if (altura > 2.5){
            return "Erro: altura está na unidade de metros";
        }
    
    return"";
    }
}


