import React from 'react'

function StaleState() {

    const [count, setCount] = React.useState(0);

    const handleClick = () => {
        setTimeout(() => {
            setCount(pre => pre + 1);
        }, 3000);
        console.log("inside function, " + count);
    }

    console.log("welcone to react");
    console.log("outside function, " + count);

  return (
    <div>
        Count Value is: {count}
        <br/>
        <button onClick={handleClick}>Increment</button>
    </div>
  )
}

export default StaleState ;