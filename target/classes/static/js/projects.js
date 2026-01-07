const Projects={
async load(){
const r=await fetch(API.base+'/projects',{headers:API.headers()});
const ps=await r.json();projectList.innerHTML='';
ps.forEach(p=>{const li=document.createElement('li');li.textContent=p.name+' ('+p.status+')';projectList.appendChild(li)});
},
async create(){
await fetch(API.base+'/projects',{method:'POST',headers:API.headers(),body:JSON.stringify({name:projectName.value})});
this.load();
}};
const projectList=document.getElementById('projectList');
const projectName=document.getElementById('projectName');