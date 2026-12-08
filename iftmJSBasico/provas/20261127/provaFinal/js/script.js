document.getElementById("btnExibir").addEventListener("click",function (){
    let nome = document.getElementById("txtNome").value;
    let inicias = "";
    let semAcentos = /^[A-z]{2,}$/;

    if (nome == null || nome == ""){
        alert("Nome deve ser diferente de vazio");
        return;
    }

    arrNome = nome.split(" ");
    

    for (i = 0; i < arrNome.length; i++){
        if (arrNome[i] == "" || arrNome[i] == null){
            alert("Entre os nomes deve conter apenas um espaço");
            return;
        }
        if (arrNome[i].length < 3){
            alert("O nome ou sobre nome deve ter pelo menos 3 caracteres");
            return;
        }

        //a primeira lebra MAICULO e demais minuscula para nome e/ou sobreno
        inicias += arrNome[i].charAt(0);
        if (arrNome[i].charAt(0) == arrNome[i].charAt(0).toLowerCase()){
            alert("Primeira letra do nome ou sobrenome deve ser MAIUSCULA");
            return;
        }

        for (y = 1; y < arrNome[i].length; y++){
            if (arrNome[i].charAt(y) == arrNome[i].charAt(y).toUpperCase()){
                alert("Somente a primeira letra do nome ou sobrenome pode ser MAIUSCULA");
                return;
            }

            // TODO verifica se tem acento
        }

        //Validação de acentos
        if (!semAcentos.test(arrNome[i])){
            alert("Nome e sobrenome não devem conter acentos");
            return;
        }

        // // valida se tem espaço a mais entre os nomes
        // if (arrNome[i].length != arrNome[i].trim().length){
        //     alert("Entre os nomes deve conter apenas um espaço");
        //     return;
        // }
    }

    if (arrNome.length > 6 || arrNome.length < 1){
        alert("Nome deve ter de 1 a 6 partes");
        return;
    }

    localStorage.setItem("inicias", inicias);
    localStorage.setItem("qteNome", arrNome.length);

    let mensagem = document.getElementById("resultado");
    let tempoAbertura = 3;
    setInterval(function ()  {
        if (tempoAbertura > 0){
            mensagem.innerHTML = `<span style="color: red;">${inicias}</span> é um prazer tê-lo conosco! Aguarde ${tempoAbertura} segundos`;
            tempoAbertura--;
        }else{
            window.location.assign("escolherPefil.html");
            // window.open("escolherPefil.html", "_self");
        }
        
       
    }, 1000);

    
});