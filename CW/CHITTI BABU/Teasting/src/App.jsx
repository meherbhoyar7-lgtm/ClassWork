import { useState } from 'react'
import './App.css'

function App(){
  const [message, setMessage] = useState("this is text")
  return(
  <div>
    message: {message}
    <button onClick={()=>{setMessage("new text")}}> change </button>
    </div>
  );
};

export default App;