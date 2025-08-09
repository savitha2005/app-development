import React,{useState} from 'react';
import axios from 'axios';

export const TicketRegister = () => {
    const[formdata,setformdata]=useState({
    title:'',
    description:'',
    priority:'',
    category:'',
    reportedBy:'',
    status:'',
});
const handleSubmit=(e)=>{
    const{name,value}=e.target;
    setformdata({
        ...formdata,[name]: value,
    });
}
const funSubmit = async(e)=>{
    e.preventDefault();
    try{
    const response=await axios.post("http://localhost:8080/api/tickets",formdata);
    console.log("Rgistration successful")}
    catch(error){
        console.error("Registration not successful",error);
    }
    

}

  return (
    <div>
        <h1>Ticket Registration</h1>
        
<form onSubmit={funSubmit}>
    <input type='text' name='title' placeholder='Title' onChange={handleSubmit}/>
        <br></br>
        <input type='text' name='description' placeholder='Description' onChange={handleSubmit}/>
        <br></br>
        <input type='text' name='priority' placeholder='Priority' onChange={handleSubmit}/>
        <br></br>
        <input type='text' name='category' placeholder='Category' onChange={handleSubmit}/>
        <br></br>
        <input type='text' name='reportedBy' placeholder='ReportedBy' onChange={handleSubmit}/>
        <br></br>
        <input type='text' name='status' placeholder='Status' onChange={handleSubmit} />
        <br></br>
        <button>Register</button>

</form>

    </div>
  )
}

