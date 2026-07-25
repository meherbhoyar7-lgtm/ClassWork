import Header from './components/Header';
import ProfileCard from './components/ProfileCard';
import Footer from './components/Footer';
import './App.css';

function App() {
  return (
    <div className="min-h-screen bg-gradient-to-br from-slate-50 via-blue-50 to-indigo-50">
      <Header />
      <main className="flex-1 flex items-center justify-center py-16 px-4">
        <ProfileCard />
      </main>
      <Footer />
    </div>
  );
}

export default App;
