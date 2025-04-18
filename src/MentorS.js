const mongoose = require("./db");

const MentorshipRequestSchema = new mongoose.Schema({
    studentId: mongoose.Schema.Types.ObjectId,
    mentorId: mongoose.Schema.Types.ObjectId,
    message: String,
    status: { type: String, default: 'Pending' },
    meetingLink: String,
    feedback: String,
});

const MentorshipRequest = new mongoose.model('MentorshipRequest', MentorshipRequestSchema);
module.exports = MentorshipRequest;
