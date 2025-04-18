const mongoose = require("./db");

const MentorSchema = new mongoose.Schema({
    name: String,
    email: String,
    department: String,
    profileImage: String,
    areasOfGuidance: [String],
    available: { type: Boolean, default: true }
});

const Mentor = new mongoose.model('Mentor', MentorSchema);
module.exports = Mentor;
