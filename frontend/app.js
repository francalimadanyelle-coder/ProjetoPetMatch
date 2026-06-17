const API="http://localhost:8080";

function cadastrar(){
fetch(API+"/users/register",{method:"POST",headers:{"Content-Type":"application/json"},
body:JSON.stringify({
nome:nome.value,
email:email.value,
preferenciaEspecie:especie.value,
preferenciaPorte:porte.value,
preferenciaIdadeMax:idadeMax.value
})})
.then(r=>r.json())
.then(u=>{
localStorage.setItem("user",JSON.stringify(u));
window.location="dashboard.html";
});
}

function listarAnimais(){
fetch(API+"/animals")
.then(r=>r.json())
.then(data=>{
lista.innerHTML=data.map(a=>`<div class="card"><h3>${a.nome}</h3><p>${a.descricao}</p></div>`).join("")
})
}

function carregarMatches(){
const user=JSON.parse(localStorage.getItem("user"));
fetch(API+"/match/"+user.id)
.then(r=>r.json())
.then(data=>{
matches.innerHTML=data.map(m=>`<div class="card"><h3>${m.animal.nome}</h3><p>${m.score}%</p></div>`).join("")
})
}

function irDenuncia(){window.location="denuncia.html"}

function enviarDenuncia(){
const user=JSON.parse(localStorage.getItem("user"));
const form=new FormData();
form.append("cidade",cidade.value);
form.append("tipo",tipo.value);
form.append("data",data.value);
form.append("descricao",descricao.value);
form.append("contato",contato.value);
form.append("userId",user.id);
form.append("foto",foto.files[0]);

fetch(API+"/denuncias/upload",{method:"POST",body:form})
.then(()=>alert("Denúncia enviada"));
}

function carregarStatus(){
const user=JSON.parse(localStorage.getItem("user"));
fetch(API+"/denuncias/user/"+user.id)
.then(r=>r.json())
.then(data=>{
status.innerHTML=data.map(d=>`<div class="card"><p>${d.descricao}</p><b>${d.status}</b></div>`).join("")
})
}
