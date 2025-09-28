import React, { useEffect, useState } from 'react'
import './Cssfiles/Navbar.css'
import FormPage from './Logins';
import { useSelector } from 'react-redux';
import { data } from 'react-router-dom';

const NavBarPage = () => {
  const [menuopen, setmenuopen] = useState(false);
 
  const [searchbar, setsearchbar] = useState(false)

  const [showForm, setshowForm] = useState(false);
  const [index, setindex] = useState("");

  const isauth = useSelector((data) => data.login.isAuthenticated);
  
  
  return (
       <>
    <div className=' navbar  flex  flex-wrap md:flex-nowrap w-full  lg:flex-row  items-center justify-evenly gap-0   md:justify-center  lg:gap-5  md:gap-5' style={{background:" #1A1A1A"}}>
     <div>
      <h3 style={{marginBottom:"5px"}}>
          <span style={{color:"orange"}}>Cine</span>
          Mate
      </h3>
     </div>
     <div>
         <button className='md:hidden self-end' onClick={() =>{
setmenuopen(!menuopen)
setsearchbar(false);
         }  }>
        {menuopen == false ?<i class="fa-solid fa-bars lis"></i> : <i class="fa-solid fa-x lis"></i> }
          </button>
           <button className='md:hidden ml-5' onClick={() =>{
setsearchbar(!searchbar)
setmenuopen(false)
           } }>
       <i class="fa-solid fa-magnifying-glass lis"></i>
          </button>
         
     </div>
     
      <div
 className={`${
          menuopen ? 'block' : 'hidden'
        } w-full md:flex md:w-auto items-center gap-6 text-white`}
      >
       <ul className='flex md:flex-row sections justify-evenly mb-3 md:mb-0 flex-col  items-center md:justify-between md:gap-10 gap-5' >
           <li>Films</li>
           <li>Lists</li>
           <li>Blogs</li>
           {isauth == true ? <>
                <li>Profile</li>
           </> : <>
           
           
           <li onClick={() =>{
            setshowForm(!showForm);
            setindex(1);
           } }>Login</li>
           <li onClick={() => {
              setshowForm(!showForm);
            setindex(2);
           }}>Create Account</li>
           </>}
       </ul>
     </div>
<div  className ={`search ${searchbar ? ' w-full items-center  flex mb-2 mt-2 justify-center' : 'hidden'} md:inline` }>
  <input type='text' className='lg:w-50 lg:h-' placeholder='search anything '  />
</div>
     
  
    </div>
     {showForm && <FormPage  setshowForm={setshowForm} index={index} showForm={showForm} setindex={setindex}/>}
  
     </>
  )
}

export default NavBarPage