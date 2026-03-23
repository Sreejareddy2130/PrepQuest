import React from 'react';
import { Trash2, Check, X } from 'lucide-react';
import './TaskItem.css';

const TaskItem = ({ task, onUpdate, onDelete, onToggleComplete }) => {
  const formatDate = (dateString) => {
    if (!dateString) return '';
    const date = new Date(dateString);
    return date.toLocaleDateString('en-US', {
      month: 'short',
      day: 'numeric',
      year: 'numeric',
      hour: '2-digit',
      minute: '2-digit',
    });
  };

  return (
    <div className={`task-item ${task.completed ? 'completed' : 'pending'}`}>
      <div className="task-header">
        <input
          type="checkbox"
          checked={task.completed}
          onChange={() => onToggleComplete(task.id, task.completed)}
          className="task-checkbox"
        />
        <div className="task-content">
          <h3 className="task-title">{task.title}</h3>
          {task.description && <p className="task-description">{task.description}</p>}
        </div>
        <span className={`task-status ${task.completed ? 'status-completed' : 'status-pending'}`}>
          {task.completed ? 'Completed' : 'Pending'}
        </span>
      </div>

      <div className="task-footer">
        <div className="task-dates">
          <small>{formatDate(task.createdAt)}</small>
          {task.completed && task.completedAt && (
            <small className="completed-at">
              • Completed: {formatDate(task.completedAt)}
            </small>
          )}
        </div>
        <button
          onClick={() => onDelete(task.id)}
          className="delete-btn"
          title="Delete task"
        >
          <Trash2 size={18} />
        </button>
      </div>
    </div>
  );
};

export default TaskItem;
