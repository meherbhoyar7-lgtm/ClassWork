import { useState } from 'react';

const CartCounter = () => {
  const [count, setCount] = useState(0);

  const handleAdd = () => {
    setCount(count + 1);
    alert(`Items in Cart: ${count + 1}`);
  };

  return (
    <div className="product">
      <h4>🛒 Shopping Cart</h4>
      <p>Items: <strong>{count}</strong></p>
      <button onClick={handleAdd}>Add Item to Cart</button>
    </div>
  );
};

export default CartCounter;