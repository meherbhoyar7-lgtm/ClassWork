import { createContext, useState } from "react";
import CounterDisplay from "./CounterDisplay";
import CounterButton from "./CounterButton";

const CounterContext = createContext();

function Context() {
  const [count, setCount] = useState(0);
  return (
    <CounterContext.Provider value={{ count, setCount }}>
      <h1> Context API</h1>
        <CounterDisplay />  
        <CounterButton />
    </CounterContext.Provider>
  );
}   

export { Context, CounterContext };