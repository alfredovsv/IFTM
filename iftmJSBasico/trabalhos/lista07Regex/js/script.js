/**a) Data de nascimento:
OBS: Únicos formatos permitidos: dd/mm/aaaa ou dd/mm/aa. */
document.getElementById("btnValidarNascimento").addEventListener("click", function(){
    let nascimento = document.getElementById("txtDataNascimento").value;
    
    let padraoNascimento = /^\d{2}\/\d{2}\/(\d{4}|\d{2})$/;
    //Prof Dr Wilton, validei apenas tamanhos, não validei dia > 31 ou mes maior que 12

     document.getElementById("validacaoNascimento").innerText = padraoNascimento.test(nascimento) ? "Data nascimento correta!" : "Data de nascimento INCORRETA!";    

});

/**b) CPF (jMakWiFi):
OBS: Único formato permitido: xxx.xxx.xxx-xx. Onde x é um dígito. */
document.getElementById("btnCPF").addEventListener("click", function (){
    let cpf = document.getElementById("txtCPF").value;

    let padraoCPF = /^\d{3}\.\d{3}\.\d{3}\-\d{2}$/;

    document.getElementById("validacaoCPF").innerText = padraoCPF.test(cpf) ? "CPF correto!" : "CPF INCORRETO!"
})

/**c) Número de matrícula de um aluno:
OBS: Únicos formatos permitidos: IFTM-xxx/xxx-yy ou iftm-xxx/xxx-yy. Onde x é um
dígito e y um caracter alfanumérico (OBS: Não será permitido IfTm, IFtm, etc.) */
document.getElementById("btnMatricula").addEventListener("click", function (){
    let matricula = document.getElementById("txtMatricula").value;

    let padraoMatricula = /^(IFTM|iftm)\-\d{3}\/\d{3}\-\w{2}$/;

    document.getElementById("validacaoMatricula").innerText = padraoMatricula.test(matricula) ? "Matricula correto!" : "Matricula INCORRETO!"
})

/**d) Código de uma disciplina do IFTM (jMakWiFi):
OBS: Único formato permitido: MT-xx.xxx-IFTM. Onde x é um dígito e as letras do
padrão poderão ser tanto maiúsculas quanto minúsculas. */

document.getElementById("btnDisciplina").addEventListener("click", function (){
    let disciplina = document.getElementById("txtDisciplina").value;

    let padraoDisciplina = /^MT\-\d{2}\.\d{3}\-IFTM$/i;

    document.getElementById("validacaoDisciplina").innerText = padraoDisciplina.test(disciplina) ? "Disciplina correto!" : "Disciplina INCORRETO!"
})

/**e) Código de uma disciplina do IFTM (versão 2) (jMakWiFi):
 * OBS: Único formato permitido: MT-xx.xxx-IFTM. Onde x deverá um dígito, as letras
MT deverão ser maiúsculas e as letras IFTM poderão ser tanto maiúsculas quanto
minúsculas.
*/
document.getElementById("btnDisciplina1").addEventListener("click", function (){
    let disciplina = document.getElementById("txtDisciplina1").value;

    let padraoDisciplina = /^MT\-\d{2}\.\d{3}\-[Ii][Ff][Tt][Mm]$/;
    // Validar com professor Wilton se existe outra ma

    document.getElementById("validacaoDisciplina1").innerText = padraoDisciplina.test(disciplina) ? "Disciplina correto!" : "Disciplina INCORRETO!"
})

/**f) Código de uma disciplina do IFTM (versão 3):
OBS: Único formato permitido: MT-xx.xxx-IFTM. Onde x é um dígito e as letras do
padrão poderão ser tanto maiúsculas quanto minúsculas e entre as letras poderá haver no
máximo um espaço em branco. */
document.getElementById("btnDisciplina2").addEventListener("click", function (){
    let disciplina = document.getElementById("txtDisciplina2").value;

    let padraoDisciplina = /^M\s{0,1}T\-\d{2}\.\d{3}\-I\s{0,1}F\s{0,1}T\s{0,1}M$/i;


    document.getElementById("validacaoDisciplina2").innerText = padraoDisciplina.test(disciplina) ? "Disciplina correto!" : "Disciplina INCORRETO!"
})

/**g) Nome de campus do IFTM
OBS: Únicos formatos permitidos: IFTM campus Uberlândia ou IFTM campus
Uberlândia Centro. */

document.getElementById("btnCampus").addEventListener("click", function (){
    let campus = document.getElementById("txtCampus").value;

    let padraoCampus = /^IFTM\scampus\sUberlândia(\sCentro){0,1}$/;

    document.getElementById("validacaoCampus").innerText = padraoCampus.test(campus) ? "Campus correto!" : "Campus INCORRETO!"
})

/**h) Telefone (jMakWiFi):
OBS: Único formato permitido: +yy(xx)xxxxx-xxxx. Onde x e y são dígitos. O y refere-
se ao código internacional de um país (DDI). */
document.getElementById("btnTelefone").addEventListener("click", function (){
    let telefone = document.getElementById("txtTelefone").value;

    let padraoTelefone = /^\+\d{2}\(\d{2}\)\d{5}\-\d{4}$/;

    document.getElementById("validacaoTelefone").innerText = padraoTelefone.test(telefone) ? "Telefone correto!" : "Telefone INCORRETO!"
})

/**i) Telefone (versão 2):
OBS: Únicos formatos permitidos: (xx)zyyyyy-wwww, onde “x” poderá ser de 2 a 3
dígitos, “z” um espaço em branco opcional, “y” de 4 a 5 dígitos e “w” 4 dígitos. */
document.getElementById("btnTelefone2").addEventListener("click", function (){
    let telefone = document.getElementById("txtTelefone2").value;

    let padraoTelefone = /^\(\d{2,3}\)\s{0,1}\d{4,5}\-\d{4}$/;

    document.getElementById("validacaoTelefone2").innerText = padraoTelefone.test(telefone) ? "Telefone correto!" : "Telefone INCORRETO!"
})

/**j) Altura de uma pessoa:
OBS: Únicos formatos permitidos: x,xz ou x.xz. Onde x e z são números e o caracter
separador do número inteiro da parte fracionária poderá ser um ponto ou uma vírgula (Ex:
1,3 ou 1.3). “z” é um número opcional. OBS: Intervalo permitido para a altura de uma
pessoa: [1.3, 2.5], ou seja, não serão permitidos números menores do que 1.3 e maiores do
que 2.5. Resolva toda essa solução utilizando expressão regular. */
document.getElementById("btnAltura").addEventListener("click", function (){
    let altura = document.getElementById("txtAltura").value;

    // let padraoAltura = /^[12](\.|\,)\d\d{0,1}$/;

    // //remove a vicula para validação
    // alturaDouble = altura.replace(",",".");

    // document.getElementById("validacaoAltura").innerText = padraoAltura.test(altura) && alturaDouble >= 1.3 && alturaDouble <= 2.5 ? "Altura correto!" : "Altura INCORRETO!"

    let padraoAltura = /^(1[.,][3-9]\d{0,1}|2[.,]([0-4]\d{0,1}|5[0]{0,1}))$/;

    document.getElementById("validacaoAltura").innerText = padraoAltura.test(altura) ? "Altura correto!" : "Altura INCORRETO!"
})

/**k) Faturamento anual de uma empresa:
OBS: O faturamento de uma empresa poderá variar de R$0,00 até R$999.999.999.999,99
(999 bilhões de reais). Exemplos: R$400,8; R$400,85; R$1.500,41; R$1.500,7;
R$5.601.478,10; R$10.524.478.967,70 */
document.getElementById("btnFaturamento").addEventListener("click", function (){
    let faturamento = document.getElementById("txtFaturamento").value;

    let padraoFaturamento = /^R\$\d{1,3}(\.\d{3}){0,3}\,\d{1,2}$/;

    //remove a vicula para validação e R$
    faturamentoDouble = faturamento.replaceAll(".","").replace(",",".").replace("R$","");

    document.getElementById("validacaoFaturamento").innerText = padraoFaturamento.test(faturamento) && faturamentoDouble >= 0 && faturamentoDouble <= 999999999999.99 ? "Faturamento correto!" : "Faturamento INCORRETO!"
    
})

/**l) Cronômetro (jMakWiFi):
OBS: Único formato permitido: HH:MM:SS:CC (HH: hora, MM: minuto, SS: segundo,
CC: centésimo de segundo). Valores permitidos para cada unidade de tempo: (HH>=00
&& HH<=23), (MM>=00 && MM<=59), (SS>=00 && SS<=59) e (CC>=00 &&
CC<=99). */
document.getElementById("btnCronometro").addEventListener("click", function (){
    let cronometro = document.getElementById("txtCronometro").value;

    let padraoCronometro = /^([01]\d|2[1-3]):[0-5]\d:[0-5]\d:\d{2}$/;

    document.getElementById("validacaoCronometro").innerText = padraoCronometro.test(cronometro) ? "Cronometro correto!" : "Cronometro INCORRETO!"
    
})