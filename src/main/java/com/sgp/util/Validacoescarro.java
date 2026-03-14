package com.sgp.util;

public class Validacoescarro{
    
    private Validacoescarro(){

    }

    //marca
    
    public static boolean marcaValido(String marca){
        return !(marca == null ||
                 marca.trim().isEmpty() ||
                 marca.matches(".*\\d+.*")
        );
    }

    //mensagem de erro do marca

    public static String mensagemErroMarca(String marca){
        if (marca == null ||marca.trim().isEmpty()){
            return "Erro: a marca nao pode ser vazio";            
        }else if (marca.matches(".*\\d+.*")){
            return "Erro: a marca nao pode conter numero";
        }
        return"";
    }
    
    //modelo

    public static boolean modeloValido(String modelo){
        return !(modelo == null ||
                 modelo.trim().isEmpty()
        );
    }
    
    //mesagem de erro da modelo

    public static String mensagemErroModelo(String modelo){
        if (modelo == null ||modelo.trim().isEmpty()){
            return "Erro: o modelo nao pode ser vazio";            
        }

    return "";  
    }

    //ano 

    public static boolean anoValidade(double ano){
        return ano >= 1886 && ano <= 2035;
    }

    //mesagem de erro ano 

    public static String mensagemErroAno(double ano){
        if(ano < 1886){
            return "Erro: o ano nao pode ser antes de 1886";
        }
        else if (ano > 2035){
            return "Erro: o ano esta muito alto";
        }
    
    return"";
    }
}