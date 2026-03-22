import { useEffect, useMemo, useState } from 'react'

const API_BASE = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api'

const emptyForm = {
  title: '',
  description: '',
  category: 'Tax',
  dueDate: '',
  status: 'PENDING',
  priority: 'MEDIUM',
}

function App() {
  const [clients, setClients] = useState([])
  const [selectedClientId, setSelectedClientId] = useState('')
  const [tasks, setTasks] = useState([])
  const [statusFilter, setStatusFilter] = useState('ALL')
  const [categoryFilter, setCategoryFilter] = useState('ALL')
  const [search, setSearch] = useState('')
  const [sortBy, setSortBy] = useState('DUE_DATE')
  const [form, setForm] = useState(emptyForm)
  const [loading, setLoading] = useState(false)
  const [submitting, setSubmitting] = useState(false)
  const [error, setError] = useState('')
  const [formError, setFormError] = useState('')

  useEffect(() => {
    fetchClients()
  }, [])

  useEffect(() => {
    if (selectedClientId) {
      fetchTasks(selectedClientId)
    }
  }, [selectedClientId])

  async function fetchClients() {
    try {
      const response = await fetch(`${API_BASE}/clients`)
      if (!response.ok) throw new Error('Failed to fetch clients')
      const data = await response.json()
      setClients(data)
      if (data.length > 0) {
        setSelectedClientId(String(data[0].id))
      }
    } catch (err) {
      setError(err.message)
    }
  }

  async function fetchTasks(clientId) {
    setLoading(true)
    setError('')
    try {
      const response = await fetch(`${API_BASE}/clients/${clientId}/tasks`)
      if (!response.ok) throw new Error('Failed to fetch tasks')
      const data = await response.json()
      setTasks(data)
    } catch (err) {
      setError(err.message)
    } finally {
      setLoading(false)
    }
  }

  async function handleCreateTask(event) {
    event.preventDefault()
    setSubmitting(true)
    setFormError('')

    try {
      const response = await fetch(`${API_BASE}/clients/${selectedClientId}/tasks`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(form),
      })

      if (!response.ok) {
        const errorData = await response.json()
        throw new Error(errorData.message || 'Failed to create task')
      }

      setForm(emptyForm)
      await fetchTasks(selectedClientId)
    } catch (err) {
      setFormError(err.message)
    } finally {
      setSubmitting(false)
    }
  }

  async function handleStatusUpdate(taskId, nextStatus) {
    try {
      const response = await fetch(`${API_BASE}/tasks/${taskId}/status`, {
        method: 'PATCH',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ status: nextStatus }),
      })
      if (!response.ok) throw new Error('Failed to update task status')
      await fetchTasks(selectedClientId)
    } catch (err) {
      setError(err.message)
    }
  }

  const categories = useMemo(() => {
    return ['ALL', ...new Set(tasks.map((task) => task.category))]
  }, [tasks])

  const filteredTasks = useMemo(() => {
    let result = [...tasks]

    if (statusFilter !== 'ALL') {
      result = result.filter((task) => task.status === statusFilter)
    }
    if (categoryFilter !== 'ALL') {
      result = result.filter((task) => task.category === categoryFilter)
    }
    if (search.trim()) {
      const query = search.toLowerCase()
      result = result.filter((task) =>
        [task.title, task.description, task.category, task.priority].join(' ').toLowerCase().includes(query),
      )
    }

    result.sort((a, b) => {
      if (sortBy === 'DUE_DATE') return new Date(a.dueDate) - new Date(b.dueDate)
      if (sortBy === 'PRIORITY') return priorityScore(b.priority) - priorityScore(a.priority)
      return a.title.localeCompare(b.title)
    })

    return result
  }, [tasks, statusFilter, categoryFilter, search, sortBy])

  const summary = useMemo(() => ({
    total: tasks.length,
    pending: tasks.filter((task) => task.status === 'PENDING').length,
    completed: tasks.filter((task) => task.status === 'COMPLETED').length,
    overdue: tasks.filter((task) => task.overdue).length,
  }), [tasks])

  const selectedClient = clients.find((client) => String(client.id) === selectedClientId)

  return (
    <div className="page">
      <header className="hero">
        <div>
          <h1>Mini Compliance Tracker</h1>
          <p>Track compliance work for multiple clients with overdue visibility, filters, and quick status updates.</p>
        </div>
      </header>

      {error && <div className="banner error">{error}</div>}

      <div className="layout">
        <aside className="panel sidebar">
          <h2>Clients</h2>
          <div className="client-list">
            {clients.map((client) => (
              <button
                key={client.id}
                className={`client-card ${String(client.id) === selectedClientId ? 'active' : ''}`}
                onClick={() => setSelectedClientId(String(client.id))}
              >
                <strong>{client.companyName}</strong>
                <span>{client.country}</span>
                <small>{client.entityType}</small>
              </button>
            ))}
          </div>
        </aside>

        <main className="content">
          <section className="panel">
            <div className="section-head">
              <div>
                <h2>{selectedClient ? selectedClient.companyName : 'Tasks'}</h2>
                <p>{selectedClient ? `${selectedClient.country} • ${selectedClient.entityType}` : 'Select a client'}</p>
              </div>
            </div>

            <div className="stats-grid">
              <StatCard label="Total" value={summary.total} />
              <StatCard label="Pending" value={summary.pending} />
              <StatCard label="Completed" value={summary.completed} />
              <StatCard label="Overdue" value={summary.overdue} danger />
            </div>

            <div className="toolbar">
              <input
                type="text"
                placeholder="Search title, category, description"
                value={search}
                onChange={(e) => setSearch(e.target.value)}
              />
              <select value={statusFilter} onChange={(e) => setStatusFilter(e.target.value)}>
                <option value="ALL">All Status</option>
                <option value="PENDING">Pending</option>
                <option value="IN_PROGRESS">In Progress</option>
                <option value="COMPLETED">Completed</option>
              </select>
              <select value={categoryFilter} onChange={(e) => setCategoryFilter(e.target.value)}>
                {categories.map((category) => (
                  <option key={category} value={category}>{category === 'ALL' ? 'All Categories' : category}</option>
                ))}
              </select>
              <select value={sortBy} onChange={(e) => setSortBy(e.target.value)}>
                <option value="DUE_DATE">Sort by Due Date</option>
                <option value="PRIORITY">Sort by Priority</option>
                <option value="TITLE">Sort by Title</option>
              </select>
            </div>

            {loading ? (
              <p>Loading tasks...</p>
            ) : filteredTasks.length === 0 ? (
              <p>No tasks found for the current filters.</p>
            ) : (
              <div className="task-grid">
                {filteredTasks.map((task) => (
                  <article key={task.id} className={`task-card ${task.overdue ? 'overdue' : ''}`}>
                    <div className="task-top">
                      <h3>{task.title}</h3>
                      {task.overdue && <span className="pill danger">Overdue</span>}
                    </div>
                    <p>{task.description || 'No description provided.'}</p>
                    <div className="meta-row">
                      <span className="pill">{task.category}</span>
                      <span className="pill">{task.priority}</span>
                      <span className={`pill ${task.status === 'COMPLETED' ? 'success' : ''}`}>{task.status}</span>
                    </div>
                    <div className="task-footer">
                      <small>Due: {task.dueDate}</small>
                      <select value={task.status} onChange={(e) => handleStatusUpdate(task.id, e.target.value)}>
                        <option value="PENDING">PENDING</option>
                        <option value="IN_PROGRESS">IN_PROGRESS</option>
                        <option value="COMPLETED">COMPLETED</option>
                      </select>
                    </div>
                  </article>
                ))}
              </div>
            )}
          </section>

          <section className="panel">
            <h2>Add Task</h2>
            {formError && <div className="banner error">{formError}</div>}
            <form className="task-form" onSubmit={handleCreateTask}>
              <div className="form-grid">
                <label>
                  Title
                  <input
                    required
                    value={form.title}
                    onChange={(e) => setForm({ ...form, title: e.target.value })}
                  />
                </label>
                <label>
                  Category
                  <input
                    required
                    value={form.category}
                    onChange={(e) => setForm({ ...form, category: e.target.value })}
                  />
                </label>
                <label>
                  Due Date
                  <input
                    type="date"
                    required
                    value={form.dueDate}
                    onChange={(e) => setForm({ ...form, dueDate: e.target.value })}
                  />
                </label>
                <label>
                  Status
                  <select value={form.status} onChange={(e) => setForm({ ...form, status: e.target.value })}>
                    <option value="PENDING">PENDING</option>
                    <option value="IN_PROGRESS">IN_PROGRESS</option>
                    <option value="COMPLETED">COMPLETED</option>
                  </select>
                </label>
                <label>
                  Priority
                  <select value={form.priority} onChange={(e) => setForm({ ...form, priority: e.target.value })}>
                    <option value="LOW">LOW</option>
                    <option value="MEDIUM">MEDIUM</option>
                    <option value="HIGH">HIGH</option>
                  </select>
                </label>
              </div>
              <label>
                Description
                <textarea
                  rows="4"
                  value={form.description}
                  onChange={(e) => setForm({ ...form, description: e.target.value })}
                />
              </label>
              <button className="primary-btn" disabled={submitting || !selectedClientId} type="submit">
                {submitting ? 'Saving...' : 'Create Task'}
              </button>
            </form>
          </section>
        </main>
      </div>
    </div>
  )
}

function StatCard({ label, value, danger = false }) {
  return (
    <div className={`stat-card ${danger ? 'danger' : ''}`}>
      <span>{label}</span>
      <strong>{value}</strong>
    </div>
  )
}

function priorityScore(priority) {
  if (priority === 'HIGH') return 3
  if (priority === 'MEDIUM') return 2
  return 1
}

export default App
