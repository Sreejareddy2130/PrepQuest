import React, { useState, useEffect } from 'react'
import { userAPI } from '../services/api'
import { Trophy, Medal, Award } from 'lucide-react'

const Leaderboard = () => {
  const [users, setUsers] = useState([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    fetchLeaderboard()
  }, [])

  const fetchLeaderboard = async () => {
    try {
      const response = await userAPI.getLeaderboard()
      setUsers(response.data)
    } catch (error) {
      console.error('Error fetching leaderboard:', error)
    } finally {
      setLoading(false)
    }
  }

  const getRankIcon = (rank) => {
    switch (rank) {
      case 1:
        return <Trophy size={20} style={{ color: '#ffd700' }} />
      case 2:
        return <Medal size={20} style={{ color: '#c0c0c0' }} />
      case 3:
        return <Award size={20} style={{ color: '#cd7f32' }} />
      default:
        return <span>#{rank}</span>
    }
  }

  if (loading) {
    return <div>Loading leaderboard...</div>
  }

  return (
    <div className="card">
      <h2>
        <Trophy size={24} style={{ marginRight: '8px' }} />
        Leaderboard
      </h2>
      
      {users.length === 0 ? (
        <p>No users found. Start solving questions to appear on the leaderboard!</p>
      ) : (
        <table className="leaderboard-table">
          <thead>
            <tr>
              <th>Rank</th>
              <th>Username</th>
              <th>Score</th>
            </tr>
          </thead>
          <tbody>
            {users.map((user, index) => (
              <tr key={user.id}>
                <td>
                  <div style={{ display: 'flex', alignItems: 'center' }}>
                    {getRankIcon(index + 1)}
                  </div>
                </td>
                <td>{user.username}</td>
                <td>
                  <strong>{user.score}</strong>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  )
}

export default Leaderboard
