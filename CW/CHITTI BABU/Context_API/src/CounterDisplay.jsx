import { useContext } from "react";
import { CounterContext } from "./Context";

export default function CounterDisplay() {
    const { count } = useContext(CounterContext);
    return <h2>Count: {count}</h2>
}