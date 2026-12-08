let qteClique = 0;

document.getElementById("btnMostrar").addEventListener("click", function (){
    let qteNome = localStorage.getItem("qteNome");
    qteClique++;

    document.getElementById("imgDado").src = `img/lado${qteNome}.png`;
    document.getElementById("qteClique").innerText = qteClique;
});