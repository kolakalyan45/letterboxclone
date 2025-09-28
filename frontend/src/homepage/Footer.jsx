import React from 'react'
import "./Cssfiles/LoadingPage.css"
const Footer = () => {
  return (
    <div className='content-wrap footer_wrap p-5 sm:justify-evenly justify-between' style={{background:" rgb(35, 35, 35)"}}>
           <div className='-mt-2'>
                 <h3 >
          <span style={{color:"orange"}}>Cine</span>
          Mate
      </h3>
          <span  >Track your movies </span>
           <span className='block'>Share your thoughts</span>
           </div>
           <div>
            <h4 className='font-bold'>Navigations</h4>
             <ul>
                <li>Films</li>
                <li>Lists</li>
                <li>Profile</li>   
             </ul>   
           </div>
           <div className=''>
             <h4 className='font-bold'>Profiles</h4>
             <ul className='flex  sm:flex-row gap-2'>
<li><i style={{fontSize:"20px"}} class="fa-brands fa-linkedin"></i></li>
             <li ><i style={{fontSize:"20px"}} class="fa-brands fa-github ml-3" ></i></li>
             </ul>
             
           </div>
    </div>
  )
}

export default Footer