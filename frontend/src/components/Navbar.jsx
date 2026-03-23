import React from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { useAuth } from '../contexts/AuthContext'
import { LogOut, User, Trophy, BookOpen, Code, BarChart3, Shield, CheckCircle } from 'lucide-react'

const Navbar = () => {
  const { user, logout } = useAuth()
  const navigate = useNavigate()

  const handleLogout = () => {
    logout()
    navigate('/login')
  }

  return (
    <nav className="navbar">
      <Link to="/" className="navbar-brand">
        PrepQuest
      </Link>
      
      {user && (
        <ul className="navbar-nav">
          <li>
            <Link to="/dashboard">
              <User size={16} style={{ marginRight: '4px' }} />
              Dashboard
            </Link>
          </li>
          <li>
            <Link to="/aptitude">
              <BookOpen size={16} style={{ marginRight: '4px' }} />
              Aptitude
            </Link>
          </li>
          <li>
            <Link to="/coding">
              <Code size={16} style={{ marginRight: '4px' }} />
              Coding
            </Link>
          </li>
          <li>
            <Link to="/tasks">
              <CheckCircle size={16} style={{ marginRight: '4px' }} />
              Tasks
            </Link>
          </li>
          <li>
            <Link to="/leaderboard">
              <Trophy size={16} style={{ marginRight: '4px' }} />
              Leaderboard
            </Link>
          </li>
          {user.role === 'ADMIN' && (
            <li>
              <Link to="/admin">
                <Shield size={16} style={{ marginRight: '4px' }} />
                Admin
              </Link>
            </li>
          )}
          <li>
            <button onClick={handleLogout} className="btn btn-secondary" style={{ padding: '0.5rem 1rem' }}>
              <LogOut size={16} style={{ marginRight: '4px' }} />
              Logout
            </button>
          </li>
        </ul>
      )}
      
      {!user && (
        <ul className="navbar-nav">
          <li>
            <Link to="/login">Login</Link>
          </li>
          <li>
            <Link to="/register">Register</Link>
          </li>
        </ul>
      )}
    </nav>
  )
}

export default Navbar
