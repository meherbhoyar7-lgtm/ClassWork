import React from 'react'

function Counter({count , setCount}) {
  return (
    <div>
      <p>Count : {count}</p>
      <button onClick={() => setCount(count+1)}>Increment</button>
      <button onClick={() => setCount(count-1)}>Decrement</button>
    </div>
  );
}

export default Counter;