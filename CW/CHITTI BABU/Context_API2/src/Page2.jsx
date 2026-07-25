import { useContext } from "react";
import { DateContext } from "./App";

function Page2() {
  const { currentTime } = useContext(DateContext);
  return (
    <>
      <h1>Current time is: {currentTime}</h1>
    </>
  );
}

export default Page2;