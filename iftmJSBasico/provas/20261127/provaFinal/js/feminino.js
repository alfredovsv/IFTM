document.getElementById("btnBotao").addEventListener("click", function (){
    let num = parseInt( (Math.random() * 100) + 1);

    document.getElementById("numAleatorio").innerHTML = num;
});