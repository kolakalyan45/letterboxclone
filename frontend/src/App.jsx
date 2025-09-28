import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import LoadingPage from './homepage/LoadingPage'
import NavBarPage from './homepage/NavBarPage'
import Footer from './homepage/Footer.Jsx'
import { useSelector } from 'react-redux'
import { data } from 'react-router-dom'
import Profile from './IndividualComponents/Profile'


function App() {

  const isauth = useSelector((data) => data.login.isAuthenticated);
 
  return (
    <>
  
    <NavBarPage  />
    <Profile  />
   
    <div className='mt-5 w-full flex items-center justify-center'>

    <Footer  />
    </div>
    </>
  )
}

export default App
