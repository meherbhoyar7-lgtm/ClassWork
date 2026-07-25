import { useState, useRef } from "react";

function FormDemo() {
  // Controlled input state
  const [name, setName] = useState("");

  // Uncontrolled input ref
  const ageRef = useRef();

  const handleSubmit = () => {
    alert(`Name: ${name}, Age: ${ageRef.current.value}`);
  };

  return (
    <div className="p-6 bg-gray-100 rounded-lg shadow-md w-80 mx-auto">
      <h2 className="text-xl font-bold mb-4">User Form</h2>

      {/* Controlled Input */}
      <input
        type="text"
        placeholder="Enter Name"
        value={name}
        onChange={(e) => setName(e.target.value)}
        className="border p-2 w-full mb-3 rounded"
      />

      {/* Uncontrolled Input */}
      <input
        type="number"
        placeholder="Enter Age"
        ref={ageRef}
        className="border p-2 w-full mb-3 rounded"
      />

      <button
        onClick={handleSubmit}
        className="bg-blue-500 text-white px-4 py-2 rounded w-full"
      >
        Submit
      </button>
    </div>
  );
}

export default FormDemo;