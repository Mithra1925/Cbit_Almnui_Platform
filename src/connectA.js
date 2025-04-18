const mongoose = require("./db");


const ChatSchema = new mongoose.Schema({
    studentId: String,
    alumniId: String,
    messages: [
        {
            sender: String, // 'student' or 'alumni'
            text: String,
            timestamp: { type: Date, default: Date.now }
        }
    ]
});

const Chat = mongoose.model('Chat', ChatSchema);
module.exports=Chat
