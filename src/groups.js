const mongoose = require("./db");

const groupSchema = new mongoose.Schema({
    groupName: {
        type: String,
        required: true,
        trim: true
    },
    groupPurpose: {
        type: String,
        required: true,
        trim: true
    },
    targetAudience: {
        type: String,
        enum: ['alumni', 'students', 'staff', 'mixed'],  // Limiting to valid values
        required: true
    },
    createdBy: {
        type: String,
        required: true,  // Reference to the creator (alumni) by name or ID
    },
    email: {
        type: String,
        required: true,  // Email of the creator for contact purposes
    },
    groupImage: {
        type: String,  // Image URL or file path for the group
        

    },
    createdAt: { 
        type: Date, 
        default: Date.now 
    }
});
const  group=new mongoose.model("group",groupSchema)
module.exports=group
