function Card({ children }) {
    return (
        <div className="border p-4 shadow-md rounded-lg bg-white">
            {children}
        </div>
    );
}
export default Card;