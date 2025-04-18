const mongoose = require("./db");

const UpdateSchema = new mongoose.Schema({
    title: String,
    description: String,
    date: { type: Date, default: Date.now },
    createdAt: { type: Date, default: Date.now }
});
  
  const Update = new mongoose.model('Update', UpdateSchema);
  module.exports = Update
  