function openNav() {
    document.getElementById("myOverlay").style.width = "400px"; 
  }
  
  function closeNav() {
    document.getElementById("myOverlay").style.width = "0";
  }

opennav=false;

const button=document.querySelector('.checkbox');
button.addEventListener('click',()=>{
  if(!opennav)
  {
    openNav();
    opennav=true;
  }
  else
  {
    closeNav();
    opennav=false;
  }
})

window.onload()=function()
{
  opennav=false;

}



  