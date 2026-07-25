import ProductCard from "../components/ProductCard";

const Products = () => {
  return (
    <main>
      <h3>Products</h3>

      <ProductCard name="Laptop" price="100000" />
      <ProductCard name="Mobile" price="35000" />
      <ProductCard name="Headphones" price ="3000" />
    </main>
  );
}

export default Products;