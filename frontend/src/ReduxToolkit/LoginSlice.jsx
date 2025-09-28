import { createAsyncThunk, createSlice } from "@reduxjs/toolkit";
import PostApicall from "../apicalls/PostApicall";



const initialState = {
       isAuthenticated :false,
       token:"",
       userId:""
}

export const LoginUser = createAsyncThunk("userLogin",async (props) => {
  
  try {
    const response = await PostApicall(props);
    return response;
    
  } catch (error) {
    throw error
  }
})
export const LoginSlice = createSlice({
    name:"LoginSlice",
    initialState:initialState,
    extraReducers:(builder) => {
     builder.addCase(LoginUser.fulfilled,(state,action) => {
          state.isAuthenticated = true;
          state.token = action.payload.jwt;
          state.userId = action.payload.id;
          localStorage.setItem("jwt",action.payload.jwt);
     })

    
    }
   
})
console.log(LoginSlice)
export default LoginSlice.reducer;