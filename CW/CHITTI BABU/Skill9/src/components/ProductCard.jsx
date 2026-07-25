const ProductCard = ({ name, price }) => {
  return (
    <div className="product">
      <h4>{name}</h4>
      <p>Price: ₹{price.toLocaleString()}</p>
    </div>
  );
};

export default ProductCard;