import React from 'react'
import coverpage from '../assets/coverpage.jpg'
import trending from '../assets/og.jpg'
import './Cssfiles/LoadingPage.css'

import { useState } from 'react'
import { useDispatch, useSelector } from 'react-redux'

const LoadingPage = () => {
  let sample = [{
    views:"130k",
    likes:"200k"
  },
  {
    views:"150k",
    likes:"100k"
  },
  {
    views:"190k",
    likes:"140k"
  },
  {
    views:"130k",
    likes:"200k"
  },
 ]
 
 const [trendhover, settrendhover] = useState("-1");
 console.log(trendhover)
 const data = useSelector((data) => data.login);
 console.log(data);
 const dispatch = useDispatch();
 const ay = {
    token :"dweuifokblfiokvcl",
    role:"Admin"
 };


  return (
  <>
    <div className='w-full  gap-1 grid grid-cols-2 w-full mx-auto h-full'>
     <div className=' col-span-2 bg-red-596 relative'>
       

        <img  src={coverpage} className='w-full  opacity-25 ' style={{objectFit:"cover"}} />
         <div className='absolute inset-0 flex flex-col justify-center items-center text-white gap-4'>
  <div className='text-center font-bold center-sec'>
    <h3>Record. Remember. Recommend.</h3>
    <h3>All in one place</h3>
  </div>
 <div className='statbtn '>  
                  <button  style={{cursor:"pointer"}}>
                Get-Start
              </button>


  </div>
</div>


     </div>
      <div className='col-span-2 gap-10 w-full' onMouseLeave={() => settrendhover("-1")}>
        <div>
        <h4 className='font-bold mt-1 ml-1 '>Trending Movies</h4>
        </div>
         <div  className="flex flex-nowrap mx-5  justify-evenly flex-row items-center gap-3">
    {sample.map((e, index) => (
      <div key={index} className='w-1/4 relative ' onMouseEnter={() => settrendhover(index)}>
        <img src={trending} className='w-full  border-[4px] rounded-xl rounded-sm border-transparent hover:border-[#00B4D8] transition-all duration-300' />
          <div className='hidden sm:inline'>

         <ul className={`${trendhover != index ? 'hidden' :' '}    absolute overlay m-10 gap-5 inset-0 flex justify-center flex-col items-center justify-center text-white` }>
    <li className=' flex flex-col items-center'>
    <h2 class="fa-solid fa-eye  " style={{color:"#FFD700"}} ></h2>
    <span>{e.views}</span>
    </li>
    <li className='text-base flex items-center flex-col'>

    <h2 class="fa-solid fa-heart " style={{color:" #ff854c"}}></h2>
      <span>{e.likes}</span>
    </li>
  </ul>
  </div>
      </div>

    ))}
  </div>
     </div>
      <div className='col-span-2 mt-1 grid gap-6 grid-cols-6 '>
        <div className='sm:col-span-4 col-span-6  h-auto flex flex-col '>
         <div >
            <h4 className='text-black ml-2 mb-1'>Popular reviews in  week </h4>
         </div>
          <ul className='flex flex-col border-t-1 border-stone-150 justify-evenly gap-2'>
             <li className='myborder border-stone-150   w-full pt-2 h-auto flex flex-row  gap-1'>
              <div className='w-2/10 flex item-center justify-center '>
                 <img   src={trending} className='w-full img_hover rounded-md object-cover' style={{width:"70px",height:"105px"}}/>
              </div>
              <div className='w-8/10 ml-2'>
                <div className='flex flex-row items-center'>
                     <h4  className='font-bold   truncate max-w-[80%] align-middle'>They Call him OG </h4>
                     <span className='ml-2'>2025</span>
                </div>
                <div className='mt-2 flex flex-row gap-1 items-center'>
                    <img class="w-8 h-8 rounded-full object-cover" src={trending} alt="Rounded avatar" style={{width:"24px",height:"24px"}}></img>
                     <small className='font-bold   truncate max-w-[80%] align-middle'>Kalyan__45 </small>
                     <li>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                     </li>
                </div>
              <div className="mt-2 max-h-[200px] overflow-hidden">
  <h6 className="font-light line-clamp-3">
    Lorem ipsum, dolor sit amet consectetur adipisicing elit. Nihil, porro doloribus accusamus, maiores nostrum sint sed nulla nemo numquam ratione suscipit dolores, rem impedit similique at totam? Consequatur, culpa delectus! Lorem ipsum dolor sit amet consectetur adipisicing elit. Culpa dolores, explicabo mollitia similique nemo eligendi rerum in ad suscipit at, iure, magnam itaque dolore cumque. Nihil quod tempora illo recusandae?
  </h6>
              </div>

                <div className='mt-2'>
                 <i class="fa-solid fa-heart"></i> <small>1733849 Likes</small>
                  
                </div>
                
              </div>   

             </li>
             <li className='myborder border-stone-150   w-full pt-2 h-auto flex flex-row  gap-1'>
              <div className='w-2/10 flex item-center justify-center '>
                 <img   src={trending} className='w-full img_hover rounded-md object-cover' style={{width:"70px",height:"105px"}}/>
              </div>
              <div className='w-8/10 ml-2'>
                <div className='flex flex-row items-center'>
                     <h4  className='font-bold   truncate max-w-[80%] align-middle'>They Call him OG </h4>
                     <span className='ml-2'>2025</span>
                </div>
                <div className='mt-2 flex flex-row gap-1 items-center'>
                    <img class="w-8 h-8 rounded-full object-cover" src={trending} alt="Rounded avatar" style={{width:"24px",height:"24px"}}></img>
                     <small className='font-bold   truncate max-w-[80%] align-middle'>Kalyan__45 </small>
                     <li>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                     </li>
                </div>
              <div className="mt-2 max-h-[200px] overflow-hidden">
  <h6 className="font-light line-clamp-3">
    Lorem ipsum, dolor sit amet consectetur adipisicing elit. Nihil, porro doloribus accusamus, maiores nostrum sint sed nulla nemo numquam ratione suscipit dolores, rem impedit similique at totam? Consequatur, culpa delectus! Lorem ipsum dolor sit amet consectetur adipisicing elit. Culpa dolores, explicabo mollitia similique nemo eligendi rerum in ad suscipit at, iure, magnam itaque dolore cumque. Nihil quod tempora illo recusandae?
  </h6>
              </div>

                <div className='mt-2'>
                 <i class="fa-solid fa-heart"></i> <small>1733849 Likes</small>
                  
                </div>
                
              </div>   

             </li> <li className='myborder border-stone-150   w-full pt-2 h-auto flex flex-row  gap-1'>
              <div className='w-2/10 flex item-center justify-center '>
                 <img   src={trending} className='w-full img_hover rounded-md object-cover' style={{width:"70px",height:"105px"}}/>
              </div>
              <div className='w-8/10 ml-2'>
                <div className='flex flex-row items-center'>
                     <h4  className='font-bold   truncate max-w-[80%] align-middle'>They Call him OG </h4>
                     <span className='ml-2'>2025</span>
                </div>
                <div className='mt-2 flex flex-row gap-1 items-center'>
                    <img class="w-8 h-8 rounded-full object-cover" src={trending} alt="Rounded avatar" style={{width:"24px",height:"24px"}}></img>
                     <small className='font-bold   truncate max-w-[80%] align-middle'>Kalyan__45 </small>
                     <li>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                     </li>
                </div>
              <div className="mt-2 max-h-[200px] overflow-hidden">
  <h6 className="font-light line-clamp-3">
    Lorem ipsum, dolor sit amet consectetur adipisicing elit. Nihil, porro doloribus accusamus, maiores nostrum sint sed nulla nemo numquam ratione suscipit dolores, rem impedit similique at totam? Consequatur, culpa delectus! Lorem ipsum dolor sit amet consectetur adipisicing elit. Culpa dolores, explicabo mollitia similique nemo eligendi rerum in ad suscipit at, iure, magnam itaque dolore cumque. Nihil quod tempora illo recusandae?
  </h6>
              </div>

                <div className='mt-2'>
                 <i class="fa-solid fa-heart"></i> <small>1733849 Likes</small>
                  
                </div>
                
              </div>   

             </li> <li className='myborder border-stone-150   w-full pt-2 h-auto flex flex-row  gap-1'>
              <div className='w-2/10 flex item-center justify-center '>
                 <img   src={trending} className='w-full img_hover rounded-md object-cover' style={{width:"70px",height:"105px"}}/>
              </div>
              <div className='w-8/10 ml-2'>
                <div className='flex flex-row items-center'>
                     <h4  className='font-bold   truncate max-w-[80%] align-middle'>They Call him OG </h4>
                     <span className='ml-2'>2025</span>
                </div>
                <div className='mt-2 flex flex-row gap-1 items-center'>
                    <img class="w-8 h-8 rounded-full object-cover" src={trending} alt="Rounded avatar" style={{width:"24px",height:"24px"}}></img>
                     <small className='font-bold   truncate max-w-[80%] align-middle'>Kalyan__45 </small>
                     <li>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                     </li>
                </div>
              <div className="mt-2 max-h-[200px] overflow-hidden">
  <h6 className="font-light line-clamp-3">
    Lorem ipsum, dolor sit amet consectetur adipisicing elit. Nihil, porro doloribus accusamus, maiores nostrum sint sed nulla nemo numquam ratione suscipit dolores, rem impedit similique at totam? Consequatur, culpa delectus! Lorem ipsum dolor sit amet consectetur adipisicing elit. Culpa dolores, explicabo mollitia similique nemo eligendi rerum in ad suscipit at, iure, magnam itaque dolore cumque. Nihil quod tempora illo recusandae?
  </h6>
              </div>

                <div className='mt-2'>
                 <i class="fa-solid fa-heart"></i> <small>1733849 Likes</small>
                  
                </div>
                
              </div>   

             </li> <li className='myborder border-stone-150   w-full pt-2 h-auto flex flex-row  gap-1'>
              <div className='w-2/10 flex item-center justify-center '>
                 <img   src={trending} className='w-full img_hover rounded-md object-cover' style={{width:"70px",height:"105px"}}/>
              </div>
              <div className='w-8/10 ml-2'>
                <div className='flex flex-row items-center'>
                     <h4  className='font-bold   truncate max-w-[80%] align-middle'>They Call him OG </h4>
                     <span className='ml-2'>2025</span>
                </div>
                <div className='mt-2 flex flex-row gap-1 items-center'>
                    <img class="w-8 h-8 rounded-full object-cover" src={trending} alt="Rounded avatar" style={{width:"24px",height:"24px"}}></img>
                     <small className='font-bold   truncate max-w-[80%] align-middle'>Kalyan__45 </small>
                     <li>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                     </li>
                </div>
              <div className="mt-2 max-h-[200px] overflow-hidden">
  <h6 className="font-light line-clamp-3">
    Lorem ipsum, dolor sit amet consectetur adipisicing elit. Nihil, porro doloribus accusamus, maiores nostrum sint sed nulla nemo numquam ratione suscipit dolores, rem impedit similique at totam? Consequatur, culpa delectus! Lorem ipsum dolor sit amet consectetur adipisicing elit. Culpa dolores, explicabo mollitia similique nemo eligendi rerum in ad suscipit at, iure, magnam itaque dolore cumque. Nihil quod tempora illo recusandae?
  </h6>
              </div>

                <div className='mt-2'>
                 <i class="fa-solid fa-heart"></i> <small>1733849 Likes</small>
                  
                </div>
                
              </div>   

             </li> <li className='myborder border-stone-150   w-full pt-2 h-auto flex flex-row  gap-1'>
              <div className='w-2/10 flex item-center justify-center '>
                 <img   src={trending} className='w-full img_hover rounded-md object-cover' style={{width:"70px",height:"105px"}}/>
              </div>
              <div className='w-8/10 ml-2'>
                <div className='flex flex-row items-center'>
                     <h4  className='font-bold   truncate max-w-[80%] align-middle'>They Call him OG </h4>
                     <span className='ml-2'>2025</span>
                </div>
                <div className='mt-2 flex flex-row gap-1 items-center'>
                    <img class="w-8 h-8 rounded-full object-cover" src={trending} alt="Rounded avatar" style={{width:"24px",height:"24px"}}></img>
                     <small className='font-bold   truncate max-w-[80%] align-middle'>Kalyan__45 </small>
                     <li>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                     </li>
                </div>
              <div className="mt-2 max-h-[200px] overflow-hidden">
  <h6 className="font-light line-clamp-3">
    Lorem ipsum,
  </h6>
              </div>

                <div className='mt-2'>
                 <i class="fa-solid fa-heart"></i> <small>1733849 Likes</small>
                  
                </div>
                
              </div>   

             </li> <li className='myborder border-stone-150   w-full pt-2 h-auto flex flex-row  gap-1'>
              <div className='w-2/10 flex item-center justify-center '>
                 <img   src={trending} className='w-full img_hover rounded-md object-cover' style={{width:"70px",height:"105px"}}/>
              </div>
              <div className='w-8/10 ml-2'>
                <div className='flex flex-row items-center'>
                     <h4  className='font-bold   truncate max-w-[80%] align-middle'>They Call him OG </h4>
                     <span className='ml-2'>2025</span>
                </div>
                <div className='mt-2 flex flex-row gap-1 items-center'>
                    <img class="w-8 h-8 rounded-full object-cover" src={trending} alt="Rounded avatar" style={{width:"24px",height:"24px"}}></img>
                     <small className='font-bold   truncate max-w-[80%] align-middle'>Kalyan__45 </small>
                     <li>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                      <i class="fa-solid fa-star" style={{color:"#ffed4c"}}></i>
                     </li>
                </div>
              <div className="mt-2 max-h-[200px] overflow-hidden">
  <h6 className="font-light line-clamp-3">
    Lorem ipsum, dolor sit amet consectetur adipisicing elit. Nihil, porro doloribus accusamus, maiores nostrum sint sed nulla nemo numquam ratione suscipit dolores, rem impedit similique at totam? Consequatur, culpa delectus! Lorem ipsum dolor sit amet consectetur adipisicing elit. Culpa dolores, explicabo mollitia similique nemo eligendi rerum in ad suscipit at, iure, magnam itaque dolore cumque. Nihil quod tempora illo recusandae?
  </h6>
              </div>

                <div className='mt-2'>
                 <i class="fa-solid fa-heart"></i> <small>1733849 Likes</small>
                  
                </div>
                
              </div>   

             </li>
            
          </ul>   
        </div>
       <div className='sm:col-span-2 ml-2 mt-4 sm:ml-10 col-span-6 flex flex-col gap-2'>
        <div className='flex flex-row justify-between myborder'>
           <h6 className=''> Trending Lists</h6>

           <small>More</small>
        </div>
        <ul className='flex flex-col '>
            <li className='myborder flex flex-col gap-1 w-full h-auto  p-2'>
              <div className="w-full h-auto listimages mt-2  " >

                 <ul className='flex flex-row w-full h-full overflow-hidden hoverstyle'>
                  <li className='' style={{marginRight:"0px"}}> <img src={trending} /></li>

                  <li className=''> <img src={trending} /></li>
                  <li className=''> <img src={trending} /></li>

                  <li className=''> <img src={trending} /></li>
                <li className=''> <img src={trending} /></li>
                 </ul>
                
              </div>

                  <div className="mt-2 max-h-[200px] overflow-hidden">
  <h6 className="font-bold line-clamp-3" style={{lineHeight:"1"}}>
   New York Times’ 100 Best Movies of the 21st Century
  </h6>
              </div>
                  <div className='mt-1 eachtrendlist'>
                        <div className='flex flex-wrap gap-1 items-center'>
                             <img class="w-8 h-8 inline  rounded-full object-cover" src={trending} alt="Rounded avatar" style={{width:"18px",height:"18px"}}></img>
                     <span className='   truncate max-w-[80%] align-middle'>Kalyan__45 </span>
                        <span className='ml-6'>
                              <span >1000 Films</span>
                              <span className='ml-3'>❤️Likes</span>
                              <span className='ml-3'>😒184</span>
                        </span>
                        </div>
                         
                  </div>
            </li>
             <li className='myborder flex flex-col gap-1 w-full h-auto  p-2'>
              <div className="w-full h-auto listimages mt-2  " >

                 <ul className='flex flex-row w-full h-full overflow-hidden hoverstyle'>
                  <li className='' style={{marginRight:"0px"}}> <img src={trending} /></li>

                  <li className=''> <img src={trending} /></li>
                  <li className=''> <img src={trending} /></li>

                  <li className=''> <img src={trending} /></li>
                <li className=''> <img src={trending} /></li>
                 </ul>
                
              </div>

                  <div className="mt-2 max-h-[200px] overflow-hidden">
  <h6 className="font-bold line-clamp-3" style={{lineHeight:"1"}}>
   New York Times’ 100 Best Movies of the 21st Century
  </h6>
              </div>
                  <div className='mt-1 eachtrendlist'>
                        <div className='flex flex-wrap gap-1 items-center'>
                             <img class="w-8 h-8 inline  rounded-full object-cover" src={trending} alt="Rounded avatar" style={{width:"18px",height:"18px"}}></img>
                     <span className='   truncate max-w-[80%] align-middle'>Kalyan__45 </span>
                        <span className='ml-6'>
                              <span >1000 Films</span>
                              <span className='ml-3'>❤️Likes</span>
                              <span className='ml-3'>😒184</span>
                        </span>
                        </div>
                         
                  </div>
            </li>
             <li className='myborder flex flex-col gap-1 w-full h-auto  p-2'>
              <div className="w-full h-auto listimages mt-2  " >

                 <ul className='flex flex-row w-full h-full overflow-hidden hoverstyle'>
                  <li className='' style={{marginRight:"0px"}}> <img src={trending} /></li>

                  <li className=''> <img src={trending} /></li>
                  <li className=''> <img src={trending} /></li>

                  <li className=''> <img src={trending} /></li>
                <li className=''> <img src={trending} /></li>
                 </ul>
                
              </div>

                  <div className="mt-2 max-h-[200px] overflow-hidden">
  <h6 className="font-bold line-clamp-3" style={{lineHeight:"1"}}>
   New York Times’ 100 Best Movies of the 21st Century
  </h6>
              </div>
                  <div className='mt-1 eachtrendlist'>
                        <div className='flex flex-wrap gap-1 items-center'>
                             <img class="w-8 h-8 inline  rounded-full object-cover" src={trending} alt="Rounded avatar" style={{width:"18px",height:"18px"}}></img>
                     <span className='   truncate max-w-[80%] align-middle'>Kalyan__45 </span>
                        <span className='ml-6'>
                              <span >1000 Films</span>
                              <span className='ml-3'>❤️Likes</span>
                              <span className='ml-3'>😒184</span>
                        </span>
                        </div>
                         
                  </div>
            </li>
             <li className='myborder flex flex-col gap-1 w-full h-auto  p-2'>
              <div className="w-full h-auto listimages mt-2  " >

                 <ul className='flex flex-row w-full h-full overflow-hidden hoverstyle'>
                  <li className='' style={{marginRight:"0px"}}> <img src={trending} /></li>

                  <li className=''> <img src={trending} /></li>
                  <li className=''> <img src={trending} /></li>

                  <li className=''> <img src={trending} /></li>
                <li className=''> <img src={trending} /></li>
                 </ul>
                
              </div>

                  <div className="mt-2 max-h-[200px] overflow-hidden">
  <h6 className="font-bold line-clamp-3" style={{lineHeight:"1"}}>
   New York Times’ 100 Best Movies of the 21st Century
  </h6>
              </div>
                  <div className='mt-1 eachtrendlist'>
                        <div className='flex flex-wrap gap-1 items-center'>
                             <img class="w-8 h-8 inline  rounded-full object-cover" src={trending} alt="Rounded avatar" style={{width:"18px",height:"18px"}}></img>
                     <span className='   truncate max-w-[80%] align-middle'>Kalyan__45 </span>
                        <span className='ml-6'>
                              <span >1000 Films</span>
                              <span className='ml-3'>❤️Likes</span>
                              <span className='ml-3'>😒184</span>
                        </span>
                        </div>
                         
                  </div>
            </li>
        </ul>
         <div>
          
        </div>
         <div className='mt-5'>
             <div className='flex flex-row justify-between myborder '>
                <span>
                  Popular Reviewers
                  </span>   
                   <span className='mr-2'>
                  More
                  </span>   
             </div>
             <div className='w-full mt-2'>
                <ul className='flex flex-col gap-1 items-center'>
                   <li className='mt-2 flex flex-row items-center '>
                    <div className=''>
  <img class="   rounded-full object-cover" src={trending} alt="Rounded avatar" style={{width:"50px",height:"50px",objectFit:"cover"}}></img>
                    </div>
                    <div className='ml-2 flex-row flex md:flex-col'>
                       <span className='   truncate max-w-[80%] align-middle'>Kalyan__45 </span>
                       <span>
                          <span style={{fontSize:"10px"}} className='ml-2'>1000 films</span>
                          <span style={{fontSize:"10px"}} className='ml-2'>1000 reviews</span>
                       </span>

                    </div>
                   </li>
                   <li className='mt-2 flex flex-row items-center '>
                    <div className=''>
  <img class="   rounded-full object-cover" src={trending} alt="Rounded avatar" style={{width:"50px",height:"50px",objectFit:"cover"}}></img>
                    </div>
                    <div className='ml-2 flex-row flex md:flex-col'>
                       <span className='   truncate max-w-[80%] align-middle'>Kalyan__45 </span>
                       <span>
                          <span style={{fontSize:"10px"}} className='ml-2'>1000 films</span>
                          <span style={{fontSize:"10px"}} className='ml-2'>1000 reviews</span>
                       </span>

                    </div>
                   </li>
                    <li className='mt-2 flex flex-row items-center '>
                    <div className=''>
  <img class="   rounded-full object-cover" src={trending} alt="Rounded avatar" style={{width:"50px",height:"50px",objectFit:"cover"}}></img>
                    </div>
                    <div className='ml-2 flex-row flex md:flex-col'>
                       <span className='   truncate max-w-[80%] align-middle'>Kalyan__45 </span>
                       <span>
                          <span style={{fontSize:"10px"}} className='ml-2'>1000 films</span>
                          <span style={{fontSize:"10px"}} className='ml-2'>1000 reviews</span>
                       </span>

                    </div>
                   </li>
                    <li className='mt-2 flex flex-row items-center '>
                    <div className=''>
  <img class="   rounded-full object-cover" src={trending} alt="Rounded avatar" style={{width:"50px",height:"50px",objectFit:"cover"}}></img>
                    </div>
                    <div className='ml-2 flex-row flex md:flex-col'>
                       <span className='   truncate max-w-[80%] align-middle'>Kalyan__45 </span>
                       <span>
                          <span style={{fontSize:"10px"}} className='ml-2 sm:ml-0'>1000 films</span>
                          <span style={{fontSize:"10px"}} className='ml-2  '>1000 reviews</span>
                       </span>

                    </div>
                   </li>
                </ul>
             </div>
        </div>

     
     
       </div>
   
    
     </div>
      
   
    </div>
    
  </>
  )
}

export default LoadingPage