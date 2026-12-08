inicias = localStorage.getItem("inicias");

document.getElementById("msgInicial").innerHTML = `${inicias}, qual o seu perfil?`;


document.getElementById("btnVisualizar").addEventListener("click", function (){
    let sexo = document.getElementById("txtSexo").value;
    if(sexo == "selecione"){
        alert ("Selecione um dos perfis: masculino ou feminino");
        return;
    }

    if(sexo == "feminino"){
        window.location.assign("feminino.html");
        // window.open("feminino.html", "_self");

    }

    if(sexo == "masculino"){
        window.location.assign("masculino.html");
        // window.open("masculino.html", "_self");
    }
});