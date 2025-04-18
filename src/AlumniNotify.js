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
    recipientEmail:{
        type:String
    },
    Groups:{
        type:String
    },
    read: {
        type: Boolean,
        default: false  // Default to unread
    }
})
const MessageA=new mongoose.model('MessageA', LogInSchema);
module.exports=MessageA
