import { useState, useEffect } from 'react'
import { MapContainer, TileLayer, Marker, Popup } from 'react-leaflet'
import axios from 'axios'
import L from 'leaflet'
import './Map.css'

// Фикс для иконок Leaflet
delete L.Icon.Default.prototype._getIconUrl
L.Icon.Default.mergeOptions({
  iconRetinaUrl: 'https://unpkg.com/leaflet@1.9.4/dist/images/marker-icon-2x.png',
  iconUrl: 'https://unpkg.com/leaflet@1.9.4/dist/images/marker-icon.png',
  shadowUrl: 'https://unpkg.com/leaflet@1.9.4/dist/images/marker-shadow.png',
})

function Map() {
  const [places, setPlaces] = useState([])
  const [filter, setFilter] = useState('ALL')
  const [loading, setLoading] = useState(true)

  // Координаты центра Костромы (примерно)
  const centerPosition = [57.767, 40.927]

  useEffect(() => {
    fetchPlaces()
  }, [])

  const fetchPlaces = async () => {
    try {
      const response = await axios.get('/api/places')
      setPlaces(response.data)
      setLoading(false)
    } catch (error) {
      console.error('Ошибка загрузки мест:', error)
      setLoading(false)
    }
  }

  const filteredPlaces = filter === 'ALL' 
    ? places 
    : places.filter(place => place.type === filter)

  const getTypeLabel = (type) => {
    const labels = {
      'CANTEEN': '🍽️ Столовые',
      'CAFE': '☕ Кафе',
      'COPY_CENTER': '🖨️ Ксерокс',
      'PHARMACY': '💊 Аптеки',
      'STATIONERY': '✏️ Канцтовары',
      'ATM': '💳 Банкоматы'
    }
    return labels[type] || type
  }

  if (loading) {
    return <div className="loading">⏳ Загрузка карты...</div>
  }

  return (
    <div className="map-page">
      <h2>🗺️ Карта инфраструктуры</h2>
      
      <div className="filters">
        <button 
          className={`filter-btn ${filter === 'ALL' ? 'active' : ''}`}
          onClick={() => setFilter('ALL')}
        >
          Все
        </button>
        <button 
          className={`filter-btn ${filter === 'CANTEEN' ? 'active' : ''}`}
          onClick={() => setFilter('CANTEEN')}
        >
          {getTypeLabel('CANTEEN')}
        </button>
        <button 
          className={`filter-btn ${filter === 'CAFE' ? 'active' : ''}`}
          onClick={() => setFilter('CAFE')}
        >
          {getTypeLabel('CAFE')}
        </button>
        <button 
          className={`filter-btn ${filter === 'COPY_CENTER' ? 'active' : ''}`}
          onClick={() => setFilter('COPY_CENTER')}
        >
          {getTypeLabel('COPY_CENTER')}
        </button>
        <button 
          className={`filter-btn ${filter === 'PHARMACY' ? 'active' : ''}`}
          onClick={() => setFilter('PHARMACY')}
        >
          {getTypeLabel('PHARMACY')}
        </button>
      </div>

      <div className="map-container">
        <MapContainer 
          center={centerPosition} 
          zoom={15} 
          style={{ height: '500px', width: '100%', borderRadius: '15px' }}
        >
          <TileLayer
            attribution='&copy; <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a>'
            url="https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png"
          />
          
          {filteredPlaces.map((place) => (
            <Marker 
              key={place.id} 
              position={[place.latitude, place.longitude]}
            >
              <Popup>
                <div className="popup-content">
                  <strong>{place.name}</strong>
                  <p>{getTypeLabel(place.type)}</p>
                  {place.nearBuilding && <p>Рядом с: {place.nearBuilding}</p>}
                  {place.workHours && <p>⏰ {place.workHours}</p>}
                </div>
              </Popup>
            </Marker>
          ))}
        </MapContainer>
      </div>

      <div className="places-count">
        Показано мест: {filteredPlaces.length} из {places.length}
      </div>
    </div>
  )
}

export default Map