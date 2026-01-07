const Auth={
async login(){
const email=emailInput.value;const password=passwordInput.value;
const r=await fetch(API.base+'/auth/login',{method:'POST',headers:API.headers(),body:JSON.stringify({email,password})});
const d=await r.json();localStorage.setItem('token',d.token);API.token=d.token;UI.projects();
},
async register(){
const email=emailInput.value;const password=passwordInput.value;
await fetch(API.base+'/auth/register',{method:'POST',headers:API.headers(),body:JSON.stringify({email,password})});
alert('Registered');
}};
const emailInput=document.getElementById('email');
const passwordInput=document.getElementById('password');