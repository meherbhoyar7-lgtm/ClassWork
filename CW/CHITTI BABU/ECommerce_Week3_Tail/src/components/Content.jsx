import { useEffect, useState } from "react";
import Listout from "./Listout";
import ProductTemplate from "./ProductTemplate";

function Content() {
  const [products, setProducts] = useState(null);

  useEffect(() => {
    fetch("https://fakestoreapi.com/products")
      .then(res => res.json())
      .then(data => setProducts(data))
      .catch(err => console.error(err));
  }, []);

  return (
    <main className="flex-grow p-6 bg-gray-100">
      {products ? <Listout items={products} /> : <ProductTemplate />}
    </main>
  );
}

export default Content;