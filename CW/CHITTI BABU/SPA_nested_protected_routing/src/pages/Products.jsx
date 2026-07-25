import React from 'react';
import {Link} from 'react-router-dom';
const products = [
    { id: 1, name: "Laptop" },
    { id: 2, name: "Phone" },
    
];
function Products() {
  return (
    <div>
      <h2>Products</h2>
      
        {products.map(p => (
           <div key={p.id}>
            <Link to={`/products/${p.id}`}>{p.name}</Link>
          </div>
        ))}
      
    </div>
  )
}
export default Products;