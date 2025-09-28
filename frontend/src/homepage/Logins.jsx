import React, { useEffect } from 'react'
import "./Cssfiles/Logins.css"
import { useForm } from 'react-hook-form';
import PostApicall from '../apicalls/PostApicall';
import { useDispatch, useSelector } from 'react-redux';

import { useState } from 'react';
import { LoginUser } from '../ReduxToolkit/LoginSlice';
import { useNavigate } from 'react-router-dom';

const FormPage = (props) => {

  useEffect(() => {
  document.body.style.overflow = 'hidden'; 
  return () => {
    document.body.style.overflow = 'auto'; 
  };
}, []);


  return (
    <>
       <div className='login_overlay' >
        <div className='flex items-center justify-center w-full h-full '>
                <div className='form_box -top-20 sm:top-0 relative' style={{background:"#212121"}}>
                 <div className="flex flex-row items-center justify-center  border-b-2 h-12" >
  <div onClick={() => props.setindex(1)} className={`w-50  ${props.index == 1  ? "active":"cursor-pointer "} flex items-center font-bold justify-center h-full border-r-1`}>
    <p>Login</p>
  </div>

 

  <div onClick={() => props.setindex(2)} className={`w-50 ${props.index == 2 ? "active":"cursor-pointer "} flex items-center font-bold justify-center h-full `}>
    <p>Create Account</p>
  </div>
                   </div>
                   {props.index == 1 ? <Login setShowForm={props.setshowForm}  showForm={props.showForm}/> : <Signin  setShowForm={props.setshowForm}  showForm={props.showForm}/>}
                    
                </div>
        </div>

       </div>
    
    </>
  )
}

export default FormPage

export const Login = (props) => {
  console.log( props);
   const {
    register,
    watch,
    getValues,
    setFocus,
    handleSubmit,
    setError,
    formState: { errors },
  } = useForm({
    defaultValues: {
      email: "",
      password: "",
    },
  });
  const data = useSelector((data) => data.login);
 
  const [forgot, setforgot] = useState(false);
  const dispatch= useDispatch();
const onSubmit = async (data) => {

   try {
         const obj = {
          url:"/api/auth/login",
          payload:data
         }

        
        const respo = await dispatch(LoginUser(obj)).unwrap();
         props.setShowForm(!props.showForm);
      

   } catch (error) {
       setError("password",{
        type:"manual",
        message:"Password is wrong"
       })
       setFocus("password");
       setforgot(true);
     
   }

}
console.log(forgot);
    return(
        <>
        
        <form onSubmit={handleSubmit(onSubmit)} className='flex flex-col items-center justify-evenly gap-1' style={{width:"400px",height:"300px"}}>
          <div className='flex items-start flex-col w-8/10'>
           <label htmlFor='emaillable'>
            Email
           </label>
          <input style={{fontSize:"15px"}} id='emaillable'  {...register("email", { required: "Email is required",
            minLength:{
              value:5,
              message:"Please enter valid email"
            },
            pattern:{
              value:/^[^\s@]+@[^\s@]+\.[^\s@]+$/,
             message:"Please enter valid email"
            }
           })}   placeholder='enter your email'  
           className='bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full p-1.5 dark:bg-gray-700 dark:border-gray-600 dark:placeholder-gray-400 dark:text-white dark:focus:ring-blue-500 dark:focus:border-blue-500'
           />
          
            {errors.email && <span style={{ color: "red" }}>{errors.email.message}</span>}
          </div>
          <div className='flex items-start flex-col w-8/10'>
              <label htmlFor='passwordlabel'>
            Password
           </label>

          <input id='passwordlabel' type='password' {...register("password",{
            required:"Password is required",
            minLength:{
              value:4,
              message:"Please enter a valid password"
            }
          })} placeholder='enter your password'
            className='bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full p-1.5 dark:bg-gray-700 dark:border-gray-600 dark:placeholder-gray-400 dark:text-white dark:focus:ring-blue-500 dark:focus:border-blue-500'
         style={{fontSize:"15px"}}
          />
          {errors.password && <span style={{ color: "red" }}>{errors.password.message}</span>}
     {forgot && <button className='text-blue-400 underline cursor-pointer'>Forgot password?</button>}
          </div>
          <div className='flex flex-row items-center justify-evenly gap-10'>
<button type="button" class="focus:outline-none cursor-pointe text-white bg-red-700 hover:bg-red-800 focus:ring-4 focus:ring-red-300 font-medium rounded-lg text-sm px-5 py-2.5 me-2 mb-2 dark:bg-red-600 dark:hover:bg-red-700 dark:focus:ring-red-900" onClick={() => props.setShowForm(!props.showForm)}>Cancel</button>

          <button  type="submit" className="focus:outline-none cursor-pointe text-white bg-green-700 hover:bg-green-800 focus:ring-4 focus:ring-green-300 font-medium rounded-lg text-sm px-5 py-2.5 me-2 mb-2 dark:bg-green-600 dark:hover:bg-green-700 dark:focus:ring-green-800">Login</button>
          </div>
              
        </form>
        
        </>
    )
}
export const Signin = (props) => {
      const {
    register,
    watch,
    getValues,
    setValue,
    setError,
    handleSubmit,
    setFocus,
    formState: { errors },
  } = useForm({
    defaultValues: {
      email: "",
      userName:"",
      password: "",
    },
  });

  const [Mailcon, setMailcon] = useState(false);
   
  const signinData = useSelector((data) => data.Signin);
 
     console.log(signinData);
 const onSubmit = async (data) => {
  try {
    const pa = {
        url:"/api/auth/create",
        payload:data
      }
   
      const result = await PostApicall(pa); // ✅ behaves like a real Promise
         setMailcon(true);
  } catch (error) {
      if(error.code == 400){
            setError("email",{
              type:"manual",
              message:error.message
            })
            setFocus("email");
          
      }else{
         setError("userName",{
              type:"manual",
              message:error.message
            })
            setFocus("userName");
      }
  }
   
 }
    return(
        <>
        {Mailcon ? <div className='flex items-center justify-center h-8/10'>
            <p className='w-8/10'>We've sent a verification email to your registered email address.
Please click the activation link in that email to verify your account.
⚠️ The link will expire in 10 minutes, so don't wait too long!</p>
          </div> : 
           <form onSubmit={handleSubmit(onSubmit)} className='flex flex-col items-center justify-evenly gap-1' style={{width:"400px",height:"300px"}}>
          <div className='flex items-start flex-col w-8/10'>
           <label htmlFor='emaillable'>
            Email
           </label>
          <input style={{fontSize:"15px"}} id='emaillable'  {...register("email", { required: "Email is required",
            minLength:{
              value:5,
              message:"Please enter valid email"
            },
            pattern:{
              value:/^[^\s@]+@[^\s@]+\.[^\s@]+$/,
             message:"Please enter valid email"
            }
           })}   placeholder='enter your email'  
           className='bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full p-1.5 dark:bg-gray-700 dark:border-gray-600 dark:placeholder-gray-400 dark:text-white dark:focus:ring-blue-500 dark:focus:border-blue-500'
           />
          
            {errors.email && <span style={{ color: "red" }}>{errors.email.message}</span>}
         
          </div>
           <div className='flex items-start flex-col w-8/10'>
           <label htmlFor='emaillable'>
            userName
           </label>
          <input type='text' style={{fontSize:"15px"}} id='emaillable'  {...register("userName", { required: "userName is required",
            minLength:{
              value:5,
              message:"Please enter valid userName"
            },
           
           })}   placeholder='enter your userName'  
           className='bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full p-1.5 dark:bg-gray-700 dark:border-gray-600 dark:placeholder-gray-400 dark:text-white dark:focus:ring-blue-500 dark:focus:border-blue-500'
           />
          
            {errors.userName && <span style={{ color: "red" ,fontSize:"14px"}} >{errors.userName.message}</span>}
          </div>
          <div className='flex items-start flex-col w-8/10'>
              <label htmlFor='passwordlabel'>
            Password
           </label>

          <input id='passwordlabel' type='password' {...register("password",{
            required:"Password is required",
            minLength:{
              value:4,
              message:"Please enter a valid password"
            }
          })} placeholder='enter your password'
            className='bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full p-1.5 dark:bg-gray-700 dark:border-gray-600 dark:placeholder-gray-400 dark:text-white dark:focus:ring-blue-500 dark:focus:border-blue-500'
         style={{fontSize:"15px"}}
          />
          {errors.password && <span style={{ color: "red" }}>{errors.password.message}</span>}
          </div>

          <div className='flex flex-row items-center justify-evenly gap-20'>
<button type="button" class="focus:outline-none cursor-pointer text-white bg-red-700 hover:bg-red-800 focus:ring-4 focus:ring-red-300 font-medium rounded-lg text-sm px-5 py-2.5 me-2 mb-2 dark:bg-red-600 dark:hover:bg-red-700 dark:focus:ring-red-900" onClick={() => props.setShowForm(!props.showForm)}>Cancel</button>
       <button  type="submit" className="focus:outline-none cursor-pointe text-white bg-green-700 hover:bg-green-800 focus:ring-4 focus:ring-green-300 font-medium rounded-lg text-sm px-5 py-2.5 me-2 mb-2 dark:bg-green-600 dark:hover:bg-green-700 dark:focus:ring-green-800">Login</button>
          </div>
              
        </form>
          }
       
        
        </>
    )
}

const caluculategross = () => {

  let pricese= 0;
  const ib = {};
  ib.forEach(element => {

   if(element.className = "PriceB1"){
    console.log(element)
   }
    
  });
}