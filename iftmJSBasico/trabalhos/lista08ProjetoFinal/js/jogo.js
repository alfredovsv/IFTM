//Declaração de váriaveis
let nroAleatorio = document.getElementById("nroAleatorio");
let temporizador;
let tempoDificuldade = 2000; //Setei inciamente como 2s
let totalPares = 0;
let nroTentativas = 0;
let nroAcertos = 0;
let nroErros = 0;

//Eventos
document.getElementById("btnPlay").addEventListener("click", function (){
    //chapa o play
    // setTimeout(play(), 1000);
    play();
});
document.getElementById("btnPause").addEventListener("click", pause);
document.getElementById("dificuldade").addEventListener("change", function (){
    //altera o tempo da dificuldade conforme alteração
    tempoDificuldade = document.getElementById("dificuldade").value;

    pause();

    //chama o play de novo para alterar o tempo
    //play();
});

//ao clicar no número vamos informar se é par ou impar
document.getElementById("nroAleatorio").addEventListener("click", function (e){

    //Qual foi o elemnento que diparou esse e evento
    //target é disparato
    //e é o evento
    e.target

    //priemiro vou pausar
    pause();

    //vou pegar o númeque que esta na tela, java script faz uma conversão implicita
    // (nroAleatorio.innerHTML % 2 == 0) ? alert("Núemro é PAR") : alert("Número é ÍMPAR");
    // ( e.target.innerHTML % 2 == 0) ? alert("Núemro é PAR") : alert("Número é ÍMPAR");
    jogo(e.target.innerHTML);

    play();
});

//Stop, para o jogo, exite o resultado e volta para tela de login
document.getElementById("btnStop").addEventListener("click", function (){

    //Pausa o jogo
    pause();

    let par = document.getElementById("nroTotalPares").innerText;
    let tentativas = document.getElementById("nroTentativas").innerText;
    let erros = document.getElementById("nroErros").innerText;
    let acertos = document.getElementById("nroAcertos").innerText;

     alertWifi(`Você acerto ${acertos} de ${par} números pares exibitos!`, false, 0, "", 30, "login.html");

})

//Funcções
function play () {
    //   nroAleatorio.innerHTML =  parseInt( (Math.random() * 100) + 1) ;

    //limpara o temporizador primeiro
     clearInterval(temporizador); 
  
    //Aletra o número a cada tempo
   temporizador = setInterval(function () {
        let num = parseInt( (Math.random() * 100) + 1);
        if(num % 2 == 0) {
            totalPares++;
            document.getElementById("nroTotalPares").innerHTML = totalPares;
        }
        nroAleatorio.innerHTML =  num ;
    }, tempoDificuldade);

}

function pause(){

    //Para o temporizador e limpa ele, fazendo parar a troca de números
    clearInterval(temporizador);
}

function jogo(numero){

    //incrmenta as tentativas
    nroTentativas++;
    //Infomar as tentativas no html
    document.getElementById("nroTentativas").innerHTML = nroTentativas;


    if (numero % 2 == 0){
        // alert("acerto, número é par");
       
        //incrementa os acertos
        nroAcertos++;

        //Infomar os acertos no html
        document.getElementById("nroAcertos").innerHTML = nroAcertos;

    }else{
        // alert("erro, número é impar");

        //incrementa os acertos
        nroErros++;

        //Infomar os erros no html
        document.getElementById("nroErros").innerHTML = nroErros;
    }


}