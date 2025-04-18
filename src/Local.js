const mongoose = require("./db");

const AlumniLocationSchema = new mongoose.Schema({
    name: String,
    location: String,
    latitude: Number,
    longitude: Number
});

const AlumniLocation =  new mongoose.model('AlumniLocation', AlumniLocationSchema);
module.exports=AlumniLocation
