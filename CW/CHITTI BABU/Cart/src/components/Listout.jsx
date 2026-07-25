function Listout({ items }) {
  return (
    <div className="flex flex-wrap justify-center gap-6 p-8">
      {items.map(product => (
        <div
          key={product.id}
          className="bg-white w-72 rounded-lg shadow-lg p-4 hover:scale-105 transition"
        >
          <h3 className="font-bold text-sm mb-2 line-clamp-2">{product.title}</h3>

          {/* ✅ FIXED: Use thumbnail for DummyJSON */}
          <img
            src={product.thumbnail}
            alt={product.title}
            className="h-36 w-full mx-auto object-contain bg-gray-100 rounded"
            onError={(e) => {
              e.target.src = 'https://via.placeholder.com/150?text=No+Image';
              e.target.style.display = 'block';
            }}
          />

          <p className="text-gray-600 text-sm mt-2 line-clamp-2">
            {product.description?.substring(0, 80) || 'No description'}...
          </p>

          <p className="text-green-600 font-bold mt-2 text-lg">
            ₹ {product.price}
          </p>
        </div>
      ))}
    </div>
  );
}

export default Listout;