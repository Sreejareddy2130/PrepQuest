import React, { useState } from 'react';
import taskService from '../services/taskService';
import './CreateTaskForm.css';
import { X, Plus } from 'lucide-react';

const CreateTaskForm = ({ onTaskCreated, onClose }) => {
  const [formData, setFormData] = useState({
    title: '',
    description: '',
  });
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [success, setSuccess] = useState(false);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!formData.title.trim()) {
      setError('Task title is required');
      return;
    }

    try {
      setLoading(true);
      setError(null);

      await taskService.createTask({
        title: formData.title.trim(),
        description: formData.description.trim(),
      });

      setSuccess(true);
      setFormData({ title: '', description: '' });

      if (onTaskCreated) {
        onTaskCreated();
      }

      setTimeout(() => {
        setSuccess(false);
        if (onClose) onClose();
      }, 1500);
    } catch (err) {
      console.error('Failed to create task:', err);
      setError('Failed to create task. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  if (success) {
    return (
      <div className="create-task-form success-state">
        <div className="success-message">
          <div className="success-icon">✓</div>
          <p>Task created successfully!</p>
        </div>
      </div>
    );
  }

  return (
    <div className="create-task-form">
      <div className="form-header">
        <h2>Create New Task</h2>
        {onClose && (
          <button className="close-btn" onClick={onClose}>
            <X size={20} />
          </button>
        )}
      </div>

      {error && <div className="error-message">{error}</div>}

      <form onSubmit={handleSubmit} className="task-form">
        <div className="form-group">
          <label htmlFor="title">Task Title *</label>
          <input
            type="text"
            id="title"
            name="title"
            value={formData.title}
            onChange={handleChange}
            placeholder="Enter task title"
            maxLength="100"
            disabled={loading}
            required
          />
          <small>{formData.title.length}/100</small>
        </div>

        <div className="form-group">
          <label htmlFor="description">Description</label>
          <textarea
            id="description"
            name="description"
            value={formData.description}
            onChange={handleChange}
            placeholder="Enter task description (optional)"
            rows="4"
            maxLength="500"
            disabled={loading}
          />
          <small>{formData.description.length}/500</small>
        </div>

        <div className="form-actions">
          {onClose && (
            <button
              type="button"
              onClick={onClose}
              className="btn-cancel"
              disabled={loading}
            >
              Cancel
            </button>
          )}
          <button
            type="submit"
            className="btn-submit"
            disabled={loading}
          >
            {loading ? 'Creating...' : (
              <>
                <Plus size={18} />
                Create Task
              </>
            )}
          </button>
        </div>
      </form>
    </div>
  );
};

export default CreateTaskForm;
