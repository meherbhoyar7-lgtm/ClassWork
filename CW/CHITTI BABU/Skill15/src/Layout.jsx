function Layout({ children }) {
  return (
    <div className="min-h-screen bg-gray-200 p-6">
      <header className="text-center font-bold text-2xl mb-6">
        My App
      </header>
      {children}
    </div>
  );
}

export default Layout;