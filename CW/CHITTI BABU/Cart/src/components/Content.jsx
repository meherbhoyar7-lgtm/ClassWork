import { useEffect, useState } from "react";
import Listout from "./Listout";
import ProductTemplate from "./ProductTemplate";

function Content() {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    console.log("🔄 Fetching products..."); // Debug log
    
    fetch("https://dummyjson.com/products?limit=12")
      .then(res => {
        console.log("✅ Response received:", res.status); // Debug
        if (!res.ok) throw new Error('Network error');
        return res.json();
      })
      .then(data => {
        console.log("📦 Data:", data.products); // Debug
        setProducts(data.products || []);
        setLoading(false);
      })
      .catch(err => {
        console.error("❌ Error:", err);
        setLoading(false);
      });
  }, []);

  if (loading) return <ProductTemplate />;
  
  return (
    <main className="flex-grow p-6 bg-gray-100">
      <Listout items={products} />
    </main>
  );
}

export default Content;
