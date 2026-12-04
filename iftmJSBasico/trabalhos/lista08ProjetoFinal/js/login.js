document.getElementById("btnEntrar").addEventListener("click", function(){

    //Coleta usuário e senha. DESCATO, que aqui não fazer com conceitos de segurança, apenas uma forma academaica de validar se usuário existe no nosso localStorage.
    let username = document.getElementById("txtUsername").value;
    let senha = document.getElementById("txtSenha").value;

    //Corre os local storage e valida
    let configJogo = JSON.parse(localStorage.getItem("configJogo"));
    let listaUsuarios = configJogo.listaUsuarios;

    for (i = 0; i < listaUsuarios.length; i++){
        //Valida username se igual
        if (listaUsuarios[i].username.toLowerCase() == username.toLowerCase() ){
            //Valida senha, se igual vamos jogar, se não mensagem de erro
            if(listaUsuarios[i].senha == senha){
                 alertWifi(`Olá ${username.toUpperCase()}, vamos jogar!`, false, 0, "", 30, "jogo.html");
                 return;
            }else{
                alertWifi(`Senha incorreta, tente novamente!`, false, 0, "", 30, "");
            }
           
            
        }
    }

    //Se pecorrer o for e não achar o usuário
    alertWifi(`Esse usuário não existe. Que pena!`, false, 0, "", 30, "");
});