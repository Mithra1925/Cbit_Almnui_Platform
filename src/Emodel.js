const mongoose = require("./db");

const LogInSchema=new mongoose.Schema({
    title:{
        type:String,
        required:true
    },
    img:{
        type:String,
        required:true
    },
    venue:{
        type:String,
        required:true
    },
    Date:{
        type:String,
        required:true
    },
    time:{
        type:String,
        required:true
    },
    Description:{
        type:String,
        required:true
    },
    register:{
        type:String,
        required:false
    }
})
const Events=new mongoose.model("EventsDB",LogInSchema)
module.exports=Events
