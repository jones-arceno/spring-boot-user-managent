const emailInput =document.getElementById("email");
const senhaInput = document.getElementById("senha");
const form = document.getElementById("cadastroform");
const nomeInput = document.getElementById("nome");

form.addEventListener ("submit", async (e) => {
e.preventDefault();

    const nome = nomeInput.value;
    const email = emailInput.value;
    const senha = senhaInput.value;

    const dados = {nome:nome, email:email, senha:senha};

    const corpo = JSON.stringify(dados);

   const resposta = await fetch("/register", { method: "POST",
    headers:{"content-TYPE":"application/json"}, body:corpo});

   if (resposta.status == 201){
       console.log("Cadastro efetuado com sucesso");
       window.location.href = "painel.html";
   } else if (resposta.status == 409){
       console.log("Email ja cadastro");
   }

});

