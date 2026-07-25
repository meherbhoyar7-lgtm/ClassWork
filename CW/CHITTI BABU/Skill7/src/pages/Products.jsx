import ProductCard from "../components/ProductCard";
const Products = () => {
    const products = [
        { id: 1, name: "Laptop", price: 50000 },
        { id: 2, name: "Smartphone", price: 25000 },
        { id: 3, name: "Tablet", price: 15000 }
    ];
    return (
        <main>
            <h3>Products</h3>
            {products.map(({id, name, price}) => (
                <ProductCard key={id} name={name} price={price} />
            ))}
        </main>
    );
};
export default Products;