import { useState, useEffect } from 'react'
import axios from 'axios'
import './Schedule.css'

function Schedule() {
  const [lessons, setLessons] = useState([])
  const [currentLesson, setCurrentLesson] = useState(null)
  const [loading, setLoading] = useState(true)
  const groupId = 1 // Пока хардкодим ID группы

  useEffect(() => {
    fetchSchedule()
    fetchCurrentLesson()
  }, [])

  const fetchSchedule = async () => {
    try {
      const response = await axios.get(`/api/schedule/today/${groupId}`)
      setLessons(response.data)
      setLoading(false)
    } catch (error) {
      console.error('Ошибка загрузки расписания:', error)
      setLoading(false)
    }
  }

  const fetchCurrentLesson = async () => {
    try {
      const response = await axios.get(`/api/schedule/current/${groupId}`)
      setCurrentLesson(response.data)
    } catch (error) {
      console.log('Сейчас нет пар')
    }
  }

  if (loading) {
    return <div className="loading">⏳ Загрузка расписания...</div>
  }

  return (
    <div className="schedule">
      <h2>📅 Расписание на сегодня</h2>
      <p className="group-name">Группа: ИВТ-101</p>

      {lessons.length === 0 ? (
        <div className="no-lessons">
          <p>🎉 Сегодня пар нет!</p>
        </div>
      ) : (
        <div className="lessons-list">
          {lessons.map((lesson) => (
            <div 
              key={lesson.id} 
              className={`lesson-card ${currentLesson?.id === lesson.id ? 'current' : ''}`}
            >
              <div className="lesson-time">
                ⏰ {lesson.startTime} - {lesson.endTime}
                {currentLesson?.id === lesson.id && <span className="badge">Сейчас</span>}
              </div>
              <h3 className="lesson-subject">{lesson.subject}</h3>
              <div className="lesson-location">
                📍 {lesson.building}, аудитория {lesson.auditorium}
              </div>
              <div className="lesson-meta">
                <span className={`lesson-type ${lesson.type.toLowerCase()}`}>
                  {lesson.type === 'LECTURE' ? 'Лекция' : 
                   lesson.type === 'PRACTICE' ? 'Практика' : 'Лабораторная'}
                </span>
                {lesson.teacher && (
                  <span className="lesson-teacher">👨‍🏫 {lesson.teacher}</span>
                )}
              </div>
              <button className="route-btn">🗺️ Как добраться</button>
            </div>
          ))}
        </div>
      )}
    </div>
  )
}

export default Schedule