import React from 'react'
import og from '../assets/og.jpg';
import "../Cssfiles/Profile.css";
const Profile = () => {
  return (
    <>
       <div className='w-full  mt-5'>
          <div className='flex md:flex-row flex-col items-center gap-2 justify-start w-full profile_content ' >
                <div style={{width:"100px"}}>
                   <img src={og}  style={{width:"100px",height:"100px",borderRadius:"50%" , objectFit:"cover"}}  />
                </div>
                <div className='w-5/10 ml-5'>
                
                          <div className='flex flex-row items-center gap-10'>
                              <h4 className='font-bold line-clamp-1 max-w-80 '>Kalyan__45</h4>
                              <button type="button" class="text-white mt-2 bg-blue-500 hover:bg-blue-800 focus:ring-4 focus:ring-blue-300 font-medium rounded-lg text-sm px-5 py-1 me-2 mb-2 dark:bg-blue-600 dark:hover:bg-blue-700 focus:outline-none dark:focus:ring-blue-800">Follow</button>
                          </div>
                        
                               <div>
                                <div>

                                   <p>Films are not a just films its </p>
                                </div>
                                <div>
                                      <span>Hyderabad</span>
                                      <span>open.spotify.com</span>
                                </div>
                               </div>
                                 
                         
                
                </div>
                <div>
                    <ul  className='flex flex-row'>
                                        <li>
                                            699
                                            <span>Films</span>
                                        </li>
                                        <li>
                                               150
                                            <span>this yeaar</span>
                                        </li>
                                        <li>
                                               699
                                            <span>List</span>
                                        </li>
                                        <li>
                                               699
                                            <span>Following</span>
                                        </li>
                                        <li>
                                               699
                                            <span>Followers</span>
                                        </li>
                      </ul>
                </div>
          </div>
       </div>
    </>
  )
}

export default Profile


