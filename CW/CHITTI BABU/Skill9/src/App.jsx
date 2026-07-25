import ProductList from "./components/ProductList";
import CartCounter from "./components/CartCounter";

const App = () => {
  return (
    <div className="app">
      <h2>E-commerce Store</h2>
      <CartCounter />
      <ProductList />
    </div>
  );
};

export default App;