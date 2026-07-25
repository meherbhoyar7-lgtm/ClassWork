import { createContext } from "react";
import Page1 from "./Page1";

export const DateContext = createContext(); // <-- name matches

function App() {
  const currentDate = new Date().toLocaleDateString();
  const currentTime = new Date().toLocaleTimeString();

  return (
    <DateContext.Provider value={{ currentDate, currentTime }}>
      <h1>Context API Example</h1>
      <Page1 />
    </DateContext.Provider>
  );
}

export default App;