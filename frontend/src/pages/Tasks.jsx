import React, { useState } from 'react';
import TaskList from '../components/TaskList';
import CreateTaskForm from '../components/CreateTaskForm';
import { Plus } from 'lucide-react';
import './Tasks.css';

const Tasks = () => {
  const [showCreateForm, setShowCreateForm] = useState(false);
  const [taskUpdated, setTaskUpdated] = useState(0);

  const handleTaskCreated = () => {
    setTaskUpdated(prev => prev + 1);
    setShowCreateForm(false);
  };

  const handleTaskUpdate = () => {
    setTaskUpdated(prev => prev + 1);
  };

  return (
    <div className="tasks-page">
      <div className="tasks-header">
        <div className="header-content">
          <h1>My Tasks</h1>
          <p>Organize and track your learning goals</p>
        </div>
        <button
          className="btn-new-task"
          onClick={() => setShowCreateForm(!showCreateForm)}
        >
          <Plus size={20} />
          {showCreateForm ? 'Cancel' : 'New Task'}
        </button>
      </div>

      <div className="tasks-content">
        {showCreateForm && (
          <div className="create-form-container">
            <CreateTaskForm
              onTaskCreated={handleTaskCreated}
              onClose={() => setShowCreateForm(false)}
            />
          </div>
        )}

        <div className="task-list-wrapper" key={taskUpdated}>
          <TaskList onTaskUpdate={handleTaskUpdate} />
        </div>
      </div>
    </div>
  );
};

export default Tasks;
