import React, { useState, useEffect } from 'react'
import { useAuth } from '../contexts/AuthContext'
import { questionAPI, adminAPI } from '../services/api'
import { Shield, Plus, Edit, Trash2, Save, X } from 'lucide-react'

const Admin = () => {
  const { user } = useAuth()
  const [questions, setQuestions] = useState([])
  const [loading, setLoading] = useState(true)
  const [showForm, setShowForm] = useState(false)
  const [editingQuestion, setEditingQuestion] = useState(null)
  const [formData, setFormData] = useState({
    title: '',
    description: '',
    type: 'APTITUDE',
    correctAnswer: '',
    explanation: '',
    difficulty: 1
  })

  useEffect(() => {
    if (user?.role !== 'ADMIN') {
      return
    }
    fetchQuestions()
  }, [user])

  const fetchQuestions = async () => {
    try {
      const response = await questionAPI.getAll()
      setQuestions(response.data)
    } catch (error) {
      console.error('Error fetching questions:', error)
    } finally {
      setLoading(false)
    }
  }

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    })
  }

  const handleSubmit = async (e) => {
    e.preventDefault()
    try {
      if (editingQuestion) {
        await adminAPI.updateQuestion(editingQuestion.id, formData)
      } else {
        await adminAPI.createQuestion(formData)
      }
      resetForm()
      fetchQuestions()
    } catch (error) {
      console.error('Error saving question:', error)
    }
  }

  const handleEdit = (question) => {
    setEditingQuestion(question)
    setFormData({
      title: question.title,
      description: question.description,
      type: question.type,
      correctAnswer: question.correctAnswer,
      explanation: question.explanation,
      difficulty: question.difficulty
    })
    setShowForm(true)
  }

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this question?')) {
      try {
        await adminAPI.deleteQuestion(id)
        fetchQuestions()
      } catch (error) {
        console.error('Error deleting question:', error)
      }
    }
  }

  const resetForm = () => {
    setFormData({
      title: '',
      description: '',
      type: 'APTITUDE',
      correctAnswer: '',
      explanation: '',
      difficulty: 1
    })
    setEditingQuestion(null)
    setShowForm(false)
  }

  if (user?.role !== 'ADMIN') {
    return (
      <div className="card">
        <h2>Access Denied</h2>
        <p>You don't have permission to access this page.</p>
      </div>
    )
  }

  if (loading) {
    return <div>Loading...</div>
  }

  return (
    <div>
      <div className="card">
        <h2>
          <Shield size={24} style={{ marginRight: '8px' }} />
          Admin Panel
        </h2>
        
        <button 
          onClick={() => setShowForm(!showForm)} 
          className="btn btn-primary"
        >
          <Plus size={16} style={{ marginRight: '4px' }} />
          Add New Question
        </button>
      </div>

      {showForm && (
        <div className="card">
          <h3>{editingQuestion ? 'Edit Question' : 'Add New Question'}</h3>
          <form onSubmit={handleSubmit}>
            <div className="form-group">
              <label htmlFor="title">Title:</label>
              <input
                type="text"
                id="title"
                name="title"
                value={formData.title}
                onChange={handleChange}
                required
              />
            </div>

            <div className="form-group">
              <label htmlFor="description">Description:</label>
              <textarea
                id="description"
                name="description"
                value={formData.description}
                onChange={handleChange}
                rows={3}
                required
              />
            </div>

            <div className="form-group">
              <label htmlFor="type">Type:</label>
              <select
                id="type"
                name="type"
                value={formData.type}
                onChange={handleChange}
              >
                <option value="APTITUDE">Aptitude</option>
                <option value="CODING">Coding</option>
              </select>
            </div>

            <div className="form-group">
              <label htmlFor="correctAnswer">Correct Answer:</label>
              <textarea
                id="correctAnswer"
                name="correctAnswer"
                value={formData.correctAnswer}
                onChange={handleChange}
                rows={3}
                required
              />
            </div>

            <div className="form-group">
              <label htmlFor="explanation">Explanation:</label>
              <textarea
                id="explanation"
                name="explanation"
                value={formData.explanation}
                onChange={handleChange}
                rows={2}
              />
            </div>

            <div className="form-group">
              <label htmlFor="difficulty">Difficulty (1-5):</label>
              <input
                type="number"
                id="difficulty"
                name="difficulty"
                value={formData.difficulty}
                onChange={handleChange}
                min="1"
                max="5"
                required
              />
            </div>

            <div style={{ display: 'flex', gap: '1rem' }}>
              <button type="submit" className="btn btn-primary">
                <Save size={16} style={{ marginRight: '4px' }} />
                {editingQuestion ? 'Update' : 'Create'}
              </button>
              <button type="button" onClick={resetForm} className="btn btn-secondary">
                <X size={16} style={{ marginRight: '4px' }} />
                Cancel
              </button>
            </div>
          </form>
        </div>
      )}

      <div className="card">
        <h3>All Questions</h3>
        {questions.length === 0 ? (
          <p>No questions found.</p>
        ) : (
          <div className="grid grid-cols-1">
            {questions.map((question) => (
              <div key={question.id} className="card" style={{ position: 'relative' }}>
                <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'start' }}>
                  <div style={{ flex: 1 }}>
                    <h4>{question.title}</h4>
                    <p>{question.description}</p>
                    <div className="question-meta">
                      <span>Type: {question.type}</span>
                      <span>Difficulty: {question.difficulty}/5</span>
                      <span>Created by: {question.createdByUsername}</span>
                    </div>
                  </div>
                  <div style={{ display: 'flex', gap: '0.5rem' }}>
                    <button
                      onClick={() => handleEdit(question)}
                      className="btn btn-secondary"
                      style={{ padding: '0.5rem' }}
                    >
                      <Edit size={16} />
                    </button>
                    <button
                      onClick={() => handleDelete(question.id)}
                      className="btn btn-secondary"
                      style={{ padding: '0.5rem', backgroundColor: 'rgba(255, 107, 107, 0.2)' }}
                    >
                      <Trash2 size={16} />
                    </button>
                  </div>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  )
}

export default Admin
