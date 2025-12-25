import { useState } from 'react'
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom'
import Schedule from './pages/Schedule'
import Map from './pages/Map'
import './App.css'

function App() {
  return (
    <Router>
      <div className="app">
        <header className="header">
          <h1>📱 КГУ Ассистент</h1>
          <nav>
            <Link to="/" className="nav-link">📅 Расписание</Link>
            <Link to="/map" className="nav-link">🗺️ Карта</Link>
          </nav>
        </header>
        
        <main className="main-content">
          <Routes>
            <Route path="/" element={<Schedule />} />
            <Route path="/map" element={<Map />} />
          </Routes>
        </main>
      </div>
    </Router>
  )
}

export default App