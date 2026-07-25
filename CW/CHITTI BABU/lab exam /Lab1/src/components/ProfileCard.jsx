const ProfileCard = () => (
  <div className="profile-card bg-white/80 backdrop-blur-xl rounded-3xl shadow-2xl p-10 border border-white/50 max-w-lg mx-auto">
    <div className="avatar-container mx-auto mb-8">
      <div className="w-28 h-28 bg-gradient-to-br from-indigo-400 to-purple-500 rounded-full flex items-center justify-center text-3xl font-bold text-white shadow-2xl border-4 border-white">
        MB
      </div>
    </div>
    
    <h2 className="text-4xl font-black text-gray-900 mb-4 drop-shadow-lg">Meher Bhoyar</h2>
    
    <p className="text-xl bg-gradient-to-r from-indigo-600 to-purple-600 bg-clip-text text-transparent font-semibold mb-6">
      Full-Stack Developer • DSA Enthusiast • Startup Founder
    </p>
    
    <div className="text-center mb-8">
      <p className="text-gray-600 text-lg mb-2">Tādepalle, Andhra Pradesh</p>
      <p className="text-sm text-gray-500 mb-6">KL University • React + Java</p>
    </div>

    {/* YOUR DESCRIPTION */}
    <div className="bg-gradient-to-r from-slate-50 to-indigo-50 p-6 rounded-2xl border-l-4 border-indigo-500 mb-8">
      <h3 className="font-bold text-xl text-gray-800 mb-3">About Me</h3>
      <p className="text-gray-700 leading-relaxed text-base">
        Engineering student mastering full-stack development with React, Java, and DSA. 
        Building startups like HomeEase (home services app) while hitting the gym 4x/week. 
        Passionate about clean code, modern UI/UX, and turning ideas into MVPs.
      </p>
    </div>

    <button className="w-full bg-gradient-to-r from-indigo-500 to-purple-600 text-white py-4 px-8 rounded-2xl font-bold text-lg shadow-xl hover:shadow-2xl transform hover:-translate-y-1 transition-all duration-300">
      🚀 View My Projects
    </button>
  </div>
);
