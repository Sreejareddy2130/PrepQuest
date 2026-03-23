import React, { useState, useEffect } from 'react'
import { useAuth } from '../contexts/AuthContext'
import { userProgressAPI } from '../services/userProgressService'
import { Activity, TrendingUp, Award, Zap, BookOpen, Code } from 'lucide-react'

const Dashboard = () => {
  const { user } = useAuth()
  const [stats, setStats] = useState({
    tasksCompleted: 0,
    totalTasks: 0,
    aptitudeAttempted: 0,
    aptitudeCorrect: 0,
    codingAttempted: 0,
    codingSolved: 0,
    currentStreak: 0,
    totalPoints: 0,
    rank: 0,
    accuracy: 0,
  })
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
  const [recentActivity, setRecentActivity] = useState([])
  const [achievements, setAchievements] = useState([])

  useEffect(() => {
    fetchDashboardData()
  }, [])

  const fetchDashboardData = async () => {
    try {
      setLoading(true)
      const [statsRes, activityRes, achievementsRes] = await Promise.all([
        userProgressAPI.getStats().catch(() => ({ data: stats })),
        userProgressAPI.getRecentActivity(5).catch(() => ({ data: [] })),
        userProgressAPI.getAchievements().catch(() => ({ data: [] })),
      ])

      setStats(statsRes.data || stats)
      setRecentActivity(activityRes.data || [])
      setAchievements(achievementsRes.data || [])
    } catch (err) {
      setError('Failed to load dashboard: ' + err.message)
      console.error('Error fetching dashboard data:', err)
    } finally {
      setLoading(false)
    }
  }

  if (loading) return <div className="card">Loading dashboard...</div>
  if (error) return <div className="card error">{error}</div>

  const taskCompletionRate = stats.totalTasks ? Math.round((stats.tasksCompleted / stats.totalTasks) * 100) : 0
  const aptitudeRate = stats.aptitudeAttempted ? Math.round((stats.aptitudeCorrect / stats.aptitudeAttempted) * 100) : 0
  const codingRate = stats.codingAttempted ? Math.round((stats.codingSolved / stats.codingAttempted) * 100) : 0

  return (
    <div className="dashboard">
      <div style={{ marginBottom: '2rem' }}>
        <h1 style={{ display: 'flex', alignItems: 'center', marginBottom: '0.5rem' }}>
          <Activity size={28} style={{ marginRight: '12px' }} />
          Welcome back, {user?.username || 'Learner'}!
        </h1>
        <p style={{ color: '#666', fontSize: '0.95rem' }}>Here's your learning progress at a glance</p>
      </div>

      {/* Top Stats Cards */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(250px, 1fr))', gap: '1rem', marginBottom: '2rem' }}>
        {/* Rank Card */}
        <div style={{
          background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
          color: 'white',
          padding: '1.5rem',
          borderRadius: '12px',
          boxShadow: '0 4px 6px rgba(0, 0, 0, 0.1)',
        }}>
          <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
            <div>
              <p style={{ opacity: 0.9, fontSize: '0.9rem', marginBottom: '0.5rem' }}>Your Rank</p>
              <p style={{ fontSize: '2rem', fontWeight: 'bold' }}>#{stats.rank || 'N/A'}</p>
            </div>
            <Award size={40} style={{ opacity: 0.8 }} />
          </div>
        </div>

        {/* Streak Card */}
        <div style={{
          background: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)',
          color: 'white',
          padding: '1.5rem',
          borderRadius: '12px',
          boxShadow: '0 4px 6px rgba(0, 0, 0, 0.1)',
        }}>
          <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
            <div>
              <p style={{ opacity: 0.9, fontSize: '0.9rem', marginBottom: '0.5rem' }}>Current Streak</p>
              <p style={{ fontSize: '2rem', fontWeight: 'bold' }}>{stats.currentStreak || 0} 🔥</p>
            </div>
            <Zap size={40} style={{ opacity: 0.8 }} />
          </div>
        </div>

        {/* Points Card */}
        <div style={{
          background: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)',
          color: 'white',
          padding: '1.5rem',
          borderRadius: '12px',
          boxShadow: '0 4px 6px rgba(0, 0, 0, 0.1)',
        }}>
          <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
            <div>
              <p style={{ opacity: 0.9, fontSize: '0.9rem', marginBottom: '0.5rem' }}>Total Points</p>
              <p style={{ fontSize: '2rem', fontWeight: 'bold' }}>{stats.totalPoints || 0}</p>
            </div>
            <TrendingUp size={40} style={{ opacity: 0.8 }} />
          </div>
        </div>
      </div>

      {/* Stat Cards Grid */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(200px, 1fr))', gap: '1rem', marginBottom: '2rem' }}>
        {/* Tasks Card */}
        <div style={{
          background: 'white',
          padding: '1.5rem',
          borderRadius: '12px',
          boxShadow: '0 2px 4px rgba(0, 0, 0, 0.05)',
          border: '1px solid #e0e0e0',
        }}>
          <p style={{ color: '#666', fontSize: '0.9rem', marginBottom: '0.5rem' }}>Tasks Completed</p>
          <p style={{ fontSize: '1.8rem', fontWeight: 'bold', marginBottom: '0.5rem' }}>{stats.tasksCompleted}/{stats.totalTasks}</p>
          <div style={{
            background: '#f0f0f0',
            height: '8px',
            borderRadius: '4px',
            overflow: 'hidden',
          }}>
            <div style={{
              background: '#51cf66',
              height: '100%',
              width: `${taskCompletionRate}%`,
              transition: 'width 0.3s',
            }} />
          </div>
          <p style={{ color: '#999', fontSize: '0.85rem', marginTop: '0.5rem' }}>{taskCompletionRate}% complete</p>
        </div>

        {/* Aptitude Card */}
        <div style={{
          background: 'white',
          padding: '1.5rem',
          borderRadius: '12px',
          boxShadow: '0 2px 4px rgba(0, 0, 0, 0.05)',
          border: '1px solid #e0e0e0',
        }}>
          <div style={{ display: 'flex', alignItems: 'center', marginBottom: '0.5rem' }}>
            <BookOpen size={18} style={{ marginRight: '8px', color: '#667eea' }} />
            <p style={{ color: '#666', fontSize: '0.9rem' }}>Aptitude</p>
          </div>
          <p style={{ fontSize: '1.8rem', fontWeight: 'bold', marginBottom: '0.5rem' }}>{stats.aptitudeCorrect}/{stats.aptitudeAttempted}</p>
          <div style={{
            background: '#f0f0f0',
            height: '8px',
            borderRadius: '4px',
            overflow: 'hidden',
          }}>
            <div style={{
              background: '#667eea',
              height: '100%',
              width: `${aptitudeRate}%`,
              transition: 'width 0.3s',
            }} />
          </div>
          <p style={{ color: '#999', fontSize: '0.85rem', marginTop: '0.5rem' }}>{aptitudeRate}% accuracy</p>
        </div>

        {/* Coding Card */}
        <div style={{
          background: 'white',
          padding: '1.5rem',
          borderRadius: '12px',
          boxShadow: '0 2px 4px rgba(0, 0, 0, 0.05)',
          border: '1px solid #e0e0e0',
        }}>
          <div style={{ display: 'flex', alignItems: 'center', marginBottom: '0.5rem' }}>
            <Code size={18} style={{ marginRight: '8px', color: '#f093fb' }} />
            <p style={{ color: '#666', fontSize: '0.9rem' }}>Coding</p>
          </div>
          <p style={{ fontSize: '1.8rem', fontWeight: 'bold', marginBottom: '0.5rem' }}>{stats.codingSolved}/{stats.codingAttempted}</p>
          <div style={{
            background: '#f0f0f0',
            height: '8px',
            borderRadius: '4px',
            overflow: 'hidden',
          }}>
            <div style={{
              background: '#f093fb',
              height: '100%',
              width: `${codingRate}%`,
              transition: 'width 0.3s',
            }} />
          </div>
          <p style={{ color: '#999', fontSize: '0.85rem', marginTop: '0.5rem' }}>{codingRate}% solved</p>
        </div>
      </div>

      {/* Recent Activity and Achievements */}
      <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '1rem', marginBottom: '2rem' }}>
        {/* Recent Activity */}
        <div style={{
          background: 'white',
          padding: '1.5rem',
          borderRadius: '12px',
          boxShadow: '0 2px 4px rgba(0, 0, 0, 0.05)',
          border: '1px solid #e0e0e0',
        }}>
          <h3 style={{ marginBottom: '1rem', fontSize: '1.1rem' }}>Recent Activity</h3>
          {recentActivity.length > 0 ? (
            <div>
              {recentActivity.map((activity, index) => (
                <div key={index} style={{
                  padding: '0.75rem',
                  borderBottom: index < recentActivity.length - 1 ? '1px solid #f0f0f0' : 'none',
                  fontSize: '0.9rem',
                }}>
                  <p style={{ color: '#333', marginBottom: '0.25rem' }}>{activity.title || 'Activity'}</p>
                  <p style={{ color: '#999', fontSize: '0.85rem' }}>{activity.timestamp || 'Just now'}</p>
                </div>
              ))}
            </div>
          ) : (
            <p style={{ color: '#999' }}>No recent activity. Start practicing!</p>
          )}
        </div>

        {/* Achievements */}
        <div style={{
          background: 'white',
          padding: '1.5rem',
          borderRadius: '12px',
          boxShadow: '0 2px 4px rgba(0, 0, 0, 0.05)',
          border: '1px solid #e0e0e0',
        }}>
          <h3 style={{ marginBottom: '1rem', fontSize: '1.1rem' }}>Achievements</h3>
          {achievements.length > 0 ? (
            <div style={{ display: 'flex', flexWrap: 'wrap', gap: '0.75rem' }}>
              {achievements.map((achievement, index) => (
                <div key={index} style={{
                  background: '#f5f5f5',
                  padding: '0.75rem 1rem',
                  borderRadius: '8px',
                  fontSize: '0.9rem',
                  textAlign: 'center',
                }}>
                  <div style={{ fontSize: '1.5rem', marginBottom: '0.25rem' }}>{achievement.icon || '🏆'}</div>
                  <div style={{ fontWeight: '500' }}>{achievement.name || 'Achievement'}</div>
                </div>
              ))}
            </div>
          ) : (
            <p style={{ color: '#999' }}>No achievements yet. Start solving problems!</p>
          )}
        </div>
      </div>
    </div>
  )
}

export default Dashboard
