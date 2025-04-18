const mongoose = require("./db");

const LogInSchema=new mongoose.Schema({
    email:{
        type:String,
        required:true
    },
    password:{
        type:String,
        required:true
    },
    type:{
        type:String
    },
    rollNo:{
        type:Number
    }
})
const collect=new mongoose.model("Lcollection",LogInSchema)
module.exports=collect
