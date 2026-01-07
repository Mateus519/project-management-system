const UI={
auth(){authSection.classList.remove('hidden');projectsSection.classList.add('hidden')},
projects(){authSection.classList.add('hidden');projectsSection.classList.remove('hidden');Projects.load()}
};
const authSection=document.getElementById('auth');
const projectsSection=document.getElementById('projects');