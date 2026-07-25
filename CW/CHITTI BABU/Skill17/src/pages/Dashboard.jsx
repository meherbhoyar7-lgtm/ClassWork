function Dashboard({ logoutUser }) {
    const user = localStorage.getItem('user');

    return (
        <div className="bg-white p-10 rounded-xl shadow text-center">
            <h1 className="text-2xl font-bold mb-4">Welcome, {user}!</h1>
            <p className="mt-2 text-gray-600">This is your dashboard. Here you can manage your account and view your orders.</p>
            <button
                onClick={logoutUser}
                className="mt-4 bg-red-500 hover:bg-red-700 text-white font-bold py-2 px-4 rounded">
                Logout
            </button>
        </div>
    );
}   

export default Dashboard;