import { useContext } from "react";
import { CounterContext } from "./Context";
export default function CounterButton() {
    const { count, setCount } = useContext(CounterContext);
    return (
        <>
            <button onClick={() => setCount(count + 1)}>Increment</button>
            <button onClick={() => setCount(count - 1)}>Decrement</button>
        </>
    );
}