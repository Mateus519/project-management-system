const API={base:'/api',token:localStorage.getItem('token'),
headers(){return {'Content-Type':'application/json','Authorization':this.token?'Bearer '+this.token:''}}};