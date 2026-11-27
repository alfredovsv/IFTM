document.getElementById("btnCadastrar").addEventListener("click",function (){
    let username = document.getElementById("txtUsername").value;
    let senha = document.getElementById("txtSenha").value;
    let confirmarSenha = document.getElementById("txtConfirmarSenha").value;

    //Valida se username foi preenchido
    if (username == null || String(username).trim()=== ""){
        alert("Nome de usuário obrigatório!");
        return;
    }

    //Valida se Senhas foram preenchidas foi preenchido
    if (senha == null || String(senha).trim()=== "" || confirmarSenha == null || String(confirmarSenha).trim()=== ""){
        alert("Campos de senhas obrigatório!");
        return;
    }

    //Valida se a senhas são iguais
    if (senha != confirmarSenha){
        alert("Confirme os campos de senha, devem ser iguais!");
        return;
    }

    // TODO validar se usuário já foi cadastrado

    //--- MANIPULANDO LOCAL STORAGE
    let configJogo = JSON.parse(localStorage.getItem("configJogo"));

    //valida se já foi setado, caso não seta
    if (configJogo == null)
        configJogo = {listaUsuarios : []};

    //valida se usuário já existe
    for (i = 0; i < configJogo.listaUsuarios.length; i++){
        console.log(username);
        
        if(configJogo.listaUsuarios[i].username == username){
            alert("Usuário já cadastrado.");
            return;
        }
    }


    //Gravando dados
    user = {"username" : username, "senha" : senha}
    configJogo.listaUsuarios.push(user);
    localStorage.setItem("configJogo", JSON.stringify(configJogo));

    alert("Usuário cadastrado com sucesso!");


})