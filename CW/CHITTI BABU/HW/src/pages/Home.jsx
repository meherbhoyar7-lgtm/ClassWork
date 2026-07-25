import ProductCard from "../components/ProductCard";
import { FEATURED_PRODUCTS, APP_NAME } from "../utils/constants";

function Home() {
  return (
    <div className="dashboard">
      <header className="dashboard__header">
        <h2>Welcome to {APP_NAME}</h2>
        <p className="dashboard__subtitle">
          Discover our latest and best‑selling products.
        </p>
      </header>

      <section className="dashboard__products">
        <h3 className="dashboard__section-title">Featured Products</h3>
        <div className="dashboard__products-grid">
          {FEATURED_PRODUCTS.map((p) => (
            <ProductCard key={p.id} title={p.title} price={p.price} />
          ))}
        </div>
      </section>
    </div>
  );
}

export default Home;
