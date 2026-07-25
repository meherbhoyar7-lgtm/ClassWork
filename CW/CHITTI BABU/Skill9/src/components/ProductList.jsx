import { useEffect, useState } from 'react';
import ProductCard from './ProductCard';

const fetchProducts = () => {
    return new Promise((resolve) => {
        setTimeout(() => {
            resolve([
                { id: 1, name: "Laptop", price: 100000 },
                { id: 2, name: "Mobile", price: 150000 },
                { id: 3, name: "Headphones", price: 20000 },
            ]);
        }, 2000);
    });
};

const ProductList = () => {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);

  const loadProductsAsync = async () => {
    setLoading(true);
    try {
      const data = await fetchProducts();
      setProducts(data);
    } catch {
      alert('Failed to load products');
    }
    setLoading(false);
  };

  const loadProductsPromise = () => {
    setLoading(true);
    fetchProducts()
      .then((data) => setProducts(data))
      .catch(() => alert('Failed to load products'))
      .finally(() => setLoading(false));
  };

  useEffect(() => {
    loadProductsAsync();
  }, []);

  return (
    <div>
      <h3>Products</h3>
      <div>
        <button onClick={loadProductsAsync}>Reload (Async)</button>
        <button onClick={loadProductsPromise}>Reload (Promise)</button>
      </div>

      {loading && <p>Loading products...</p>}
      
      {!loading && products.length > 0 && products.map((product) => (
        <ProductCard key={product.id} name={product.name} price={product.price} />
      ))}
    </div>
  );
};

export default ProductList;