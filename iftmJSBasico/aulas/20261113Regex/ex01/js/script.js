document.getElementById("btnValidar").addEventListener("click", validar);

function validar(){

    //valida um digito em qualquer lugar
    //let padrao = /^\d/

    //valida exatamente 2 numeros
    //let padrao = /^\d\d^/

    //padrao para verifcar exatamente 11 núemros
    //let padrao =/d{11}/


    //let padrao = /^\d/;

    //Pdaão para validar um ddd de um número telefonico. Ex 034 OU 34
    //let padrao = /^\d{2,3}$/
    // /^ começa
    // d(2,3) de dois a 03 números
    // $ termina

    //No minimo dois
    //let padrao = /^\d{2,}/;

    //pode ter um núemro
    //let padrao = /^\d{0,1}$/

    //telefone 99238-8500 sem DDD
    //padrao = /^\d{5}-\d{4}$/

    //telefone celular ou fixo 3217-1928 ou 99238-8500 sem DDD
    //padrao = /^\d{4,5}-\d{4}$/

    //telefone 034 99238-8500 
    //padrao = /^\d{2,3} \d{4,5}-\d{4}$/ //Funciona colocar só espaço porém se precisar de 5 espaço fica feio, melhor \s
    //let padrao = /^\d{2,3}\s\d{4,5}-\d{4}$/

    //Parentese () é um elemento reservado (034) 99238-8500 
    //let padrao = /^\(\d{2,3}\)\s\d{4,5}-\d{4}$/

    //Colocar espaço opcional (034)99238-8500 
    //let padrao = /^\(\d{2,3}\)\s{0,1}\d{4,5}-\d{4}$/

    //CPF 099.885.836-64
    //let padrao = /^\d{3}\.\d{3}\.\d{3}\-\d{2}$/;

    //matriula IFTM-123 ou IFTM o pararenteses é nos if IFTM|IF|)
    //let padrao = /^(IFTM|IF)(-)\d{3}$/;

    //i no final igonere casesesitive
    //let padrao = /^(IFTM|IF)(-)\d{3}$/i;

    //aceita qualquer letra que esta entre colcheites e precisar
    //let padrao = /^[abcd]{2,8}$/

    //Padrão para verificar letras maiusculas e minusculas
    //let padrao = /^[A-Za-z]{2,8}$/
    //let padrao = /^[A-z]{2,8}$/

 
    //[^] negação
    //let padrao = /^[^A-z]{2,}$/

    //Expressão regular, que valida um expressão aritimetica
    //let padrao = /^\d{1,}[+\-*/]\d{1,}$/;
    //let padrao = /^\d{1,}(\+|\-|\*|\/)\d{1,}$/;
    //let padrao = /^\d{1,}[+\-*/]\d{1,}([+\-*/]\d{1,}){0,}$/;

    //Letra maiscula é a negação da letra minustuca
    //Exemplo abaixo valida 5 não números
    //let padrao = /^\D{5}$/

    //alfa número é letras e números
    //let padrao = /^\w{2,5}$/

    //simbolos especiais, ou negar todos os w, ou seja W
    //let padrao = /^\W{2,5}$/


    //zero ou 1
    //let padrao = /^\d{0,1}$/
    //let padrao = /^\d?$/

    //zero ou muitos
    //let padrao = /^\d{0,}$/
    let padrao = /^\d*/
    
    let texto = document.getElementById("txtInfo").value;

    if(padrao.test(texto)){
        alert("Validação ok")
    }else{
        alert("Dados invalidaos")
    }
}