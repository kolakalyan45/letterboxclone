import axios from 'axios'
import React from 'react'

const basicurl ="http://localhost:8080"
const PostApicall = async (props) => {
  
  
  
    try {
        const response = await axios.post(`${basicurl}${props.url}`,props.payload);
        
        return response.data;
    } catch (error) {
     
        throw {
      message: error.response?.data || "Something went wrong",
      code: error.response?.status || 500,
    };
    }
}

export default PostApicall

export const PostApicallwithJwt = ({}) => {

}