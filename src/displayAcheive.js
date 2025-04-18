const mongoose = require("./db");

const achievementSchema = new mongoose.Schema({
    title: String,
    alumniName: String,
    batchYear: String,
    briefSummary: String,
    fullDetails: String,
    skillsHighlighted: String,
    awards: String,
    challenges: String,
    futureGoals: String,
    image: String,
    tags: [String],
    likes: { type: Number, default: 0 },
    comments: [
        {
            alumniName: String,
            comment: String,
        },
    ],
});

const Achievement = new mongoose.model('Achievement', achievementSchema);
module.exports = Achievement;
