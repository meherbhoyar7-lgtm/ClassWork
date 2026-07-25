function ProductCard({ title, price }) {
  return (
    <div className="product-card">
      <h3 className="product-card__title">{title}</h3>
      <p className="product-card__price">₹ {price}</p>
      <button className="product-card__btn">Add to Cart</button>
    </div>
  );
}

export default ProductCard;
