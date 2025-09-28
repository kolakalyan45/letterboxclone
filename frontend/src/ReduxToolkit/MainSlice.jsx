import { configureStore } from "@reduxjs/toolkit";
import {  LoginSlice } from "./LoginSlice";

import React from 'react'



 const Store = configureStore({
    reducer:{
     login:LoginSlice.reducer
    }        
})

export default Store