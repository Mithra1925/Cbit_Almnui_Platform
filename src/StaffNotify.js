const mongoose = require("./db");


const LogInSchema=new mongoose.Schema({
    message:{
        type:String,
        required:true
    },
    sender:{
        type:String,
        required:true
    },
    type:{
        type:String,
        required:true
    },
    timestamp: { 
        type: Date, 
        default: Date.now 
    },
    department:{
        type:String
    },
    Groups:{
        type:String
    },
    recipientEmail:{
        type:String
    }
})
const MessageS=new mongoose.model('MessageSt', LogInSchema);
module.exports=MessageS
