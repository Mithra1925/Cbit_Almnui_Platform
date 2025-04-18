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
    batch:{
        type:String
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
const Message=new mongoose.model('Message', LogInSchema);
module.exports=Message
