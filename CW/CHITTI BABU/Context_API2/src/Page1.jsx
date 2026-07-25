import { useContext } from "react";
import { DateContext } from "./App";
import Page2 from "./Page2";

function Page1() {
  const { currentDate } = useContext(DateContext);
  return (
    <>
      <h1>Todays date is: {currentDate}</h1>
      <Page2 />
    </>
  );
}

export default Page1;
