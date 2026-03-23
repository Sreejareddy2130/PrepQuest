import React, { useState, useEffect } from 'react';
import TaskItem from './TaskItem';
import taskService from '../services/taskService';
import './TaskList.css';

const TaskList = ({ onTaskUpdate }) => {
  const [tasks, setTasks] = useState([]);
  const [filteredTasks, setFilteredTasks] = useState([]);
  const [filter, setFilter] = useState('all'); // all, pending, completed
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    fetchTasks();
  }, []);

  useEffect(() => {
    applyFilter();
  }, [tasks, filter]);

  const fetchTasks = async () => {
    try {
      setLoading(true);
      const allTasks = await taskService.getAllTasks();
      setTasks(allTasks);
      setError(null);
    } catch (err) {
      console.error('Failed to fetch tasks:', err);
      setError('Failed to load tasks. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  const applyFilter = () => {
    let filtered = tasks;
    if (filter === 'pending') {
      filtered = tasks.filter(task => !task.completed);
    } else if (filter === 'completed') {
      filtered = tasks.filter(task => task.completed);
    }
    setFilteredTasks(filtered);
  };

  const handleToggleComplete = async (taskId, currentStatus) => {
    try {
      if (currentStatus) {
        await taskService.markIncomplete(taskId);
      } else {
        await taskService.completeTask(taskId);
      }
      await fetchTasks();
      if (onTaskUpdate) onTaskUpdate();
    } catch (err) {
      console.error('Failed to toggle task status:', err);
      setError('Failed to update task status.');
    }
  };

  const handleDeleteTask = async (taskId) => {
    if (window.confirm('Are you sure you want to delete this task?')) {
      try {
        await taskService.deleteTask(taskId);
        await fetchTasks();
        if (onTaskUpdate) onTaskUpdate();
      } catch (err) {
        console.error('Failed to delete task:', err);
        setError('Failed to delete task.');
      }
    }
  };

  const getStats = () => {
    return {
      total: tasks.length,
      completed: tasks.filter(t => t.completed).length,
      pending: tasks.filter(t => !t.completed).length,
    };
  };

  const stats = getStats();

  if (loading) {
    return <div className="task-list-container"><p className="loading">Loading tasks...</p></div>;
  }

  return (
    <div className="task-list-container">
      {error && <div className="error-message">{error}</div>}

      <div className="task-stats">
        <div className="stat-card">
          <span className="stat-label">Total Tasks</span>
          <span className="stat-value">{stats.total}</span>
        </div>
        <div className="stat-card">
          <span className="stat-label">Completed</span>
          <span className="stat-value completed">{stats.completed}</span>
        </div>
        <div className="stat-card">
          <span className="stat-label">Pending</span>
          <span className="stat-value pending">{stats.pending}</span>
        </div>
      </div>

      <div className="task-filters">
        <button
          className={`filter-btn ${filter === 'all' ? 'active' : ''}`}
          onClick={() => setFilter('all')}
        >
          All Tasks
        </button>
        <button
          className={`filter-btn ${filter === 'pending' ? 'active' : ''}`}
          onClick={() => setFilter('pending')}
        >
          Pending
        </button>
        <button
          className={`filter-btn ${filter === 'completed' ? 'active' : ''}`}
          onClick={() => setFilter('completed')}
        >
          Completed
        </button>
      </div>

      <div className="tasks-list">
        {filteredTasks.length > 0 ? (
          filteredTasks.map(task => (
            <TaskItem
              key={task.id}
              task={task}
              onToggleComplete={handleToggleComplete}
              onDelete={handleDeleteTask}
            />
          ))
        ) : (
          <p className="no-tasks">No {filter !== 'all' ? filter : ''} tasks found.</p>
        )}
      </div>
    </div>
  );
};

export default TaskList;
