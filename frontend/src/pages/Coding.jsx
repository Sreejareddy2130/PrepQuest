import React, { useState, useEffect } from 'react'
import { questionAPI } from '../services/api'
import { Code, Send, CheckCircle } from 'lucide-react'

const Coding = () => {
  const [questions, setQuestions] = useState([])
  const [currentQuestion, setCurrentQuestion] = useState(0)
  const [answer, setAnswer] = useState('')
  const [loading, setLoading] = useState(true)
  const [submitting, setSubmitting] = useState(false)
  const [result, setResult] = useState(null)

  useEffect(() => {
    fetchQuestions()
  }, [])

  const fetchQuestions = async () => {
    try {
      const response = await questionAPI.getByType('CODING')
      setQuestions(response.data)
    } catch (error) {
      console.error('Error fetching questions:', error)
    } finally {
      setLoading(false)
    }
  }

  const handleSubmit = async (e) => {
    e.preventDefault()
    if (!answer.trim()) return

    setSubmitting(true)
    try {
      const response = await questionAPI.submitAnswer(questions[currentQuestion].id, answer)
      setResult(response.data)
      setAnswer('')
    } catch (error) {
      console.error('Error submitting answer:', error)
    } finally {
      setSubmitting(false)
    }
  }

  const nextQuestion = () => {
    if (currentQuestion < questions.length - 1) {
      setCurrentQuestion(currentQuestion + 1)
      setResult(null)
      setAnswer('')
    }
  }

  if (loading) {
    return <div>Loading questions...</div>
  }

  if (questions.length === 0) {
    return (
      <div className="card">
        <h2>Coding Questions</h2>
        <p>No coding questions available at the moment.</p>
      </div>
    )
  }

  const question = questions[currentQuestion]

  return (
    <div className="card">
      <h2>
        <Code size={24} style={{ marginRight: '8px' }} />
        Coding Questions
      </h2>
      
      <div className="question-card">
        <div className="question-title">
          Question {currentQuestion + 1} of {questions.length}
        </div>
        <h3>{question.title}</h3>
        <p className="question-description">{question.description}</p>
        
        <div className="question-meta">
          <span>Difficulty: {question.difficulty}/5</span>
          <span>Points: {question.difficulty * 10}</span>
        </div>
      </div>

      {result ? (
        <div className="card" style={{ 
          backgroundColor: result.isCorrect ? 'rgba(81, 207, 102, 0.1)' : 'rgba(255, 107, 107, 0.1)',
          borderColor: result.isCorrect ? '#51cf66' : '#ff6b6b'
        }}>
          <div style={{ display: 'flex', alignItems: 'center', marginBottom: '1rem' }}>
            <CheckCircle size={24} style={{ 
              marginRight: '8px', 
              color: result.isCorrect ? '#51cf66' : '#ff6b6b' 
            }} />
            <h3>{result.isCorrect ? 'Correct!' : 'Incorrect'}</h3>
          </div>
          <p><strong>Your answer:</strong></p>
          <pre style={{ 
            backgroundColor: 'rgba(255, 255, 255, 0.1)', 
            padding: '1rem', 
            borderRadius: '4px',
            overflow: 'auto'
          }}>
            {result.userAnswer}
          </pre>
          <p><strong>Expected answer:</strong></p>
          <pre style={{ 
            backgroundColor: 'rgba(255, 255, 255, 0.1)', 
            padding: '1rem', 
            borderRadius: '4px',
            overflow: 'auto'
          }}>
            {question.correctAnswer}
          </pre>
          {question.explanation && (
            <p><strong>Explanation:</strong> {question.explanation}</p>
          )}
          <p><strong>Points earned:</strong> {result.points}</p>
          
          {currentQuestion < questions.length - 1 && (
            <button onClick={nextQuestion} className="btn btn-primary">
              Next Question
            </button>
          )}
        </div>
      ) : (
        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label htmlFor="answer">Your Code:</label>
            <textarea
              id="answer"
              value={answer}
              onChange={(e) => setAnswer(e.target.value)}
              rows={10}
              placeholder="Write your solution here..."
              style={{ fontFamily: 'monospace' }}
              required
            />
          </div>
          
          <button type="submit" className="btn btn-primary" disabled={submitting}>
            <Send size={16} style={{ marginRight: '4px' }} />
            {submitting ? 'Submitting...' : 'Submit Solution'}
          </button>
        </form>
      )}
    </div>
  )
}

export default Coding
