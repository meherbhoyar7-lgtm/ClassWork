function Listout({ items }) {
  return (
    <div className="flex flex-wrap justify-center gap-6">
      {items.map(product => (
        <div
          key={product.id}
          className="bg-white w-72 rounded-lg shadow-lg p-4 hover:scale-105 transition"
        >
          <h3 className="font-bold text-sm mb-2">{product.title}</h3>

          <img
            src={product.image}
            alt={product.title}
            className="h-36 mx-auto object-contain"
          />

          <p className="text-gray-600 text-sm mt-2">
            {product.description.substring(0, 80)}...
          </p>

          <p className="text-green-600 font-bold mt-2">
            ₹ {product.price}
          </p>
        </div>
      ))}
    </div>
  );
}

export default Listout;