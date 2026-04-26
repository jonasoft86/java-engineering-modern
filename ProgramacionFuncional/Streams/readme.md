🧠 Idea del sistema

Cuando llega un cliente:

Filtramos conductores disponibles (Streams)
Calculamos distancia (Streams + map)
Ordenamos por mejor candidato (Heap / PriorityQueue)
Asignamos el más cercano

🧠 FLUJO DEL SISTEMA
Drivers
   ↓ (Stream filter)
Disponibles
   ↓ (map distance)
DriverNodes
   ↓ (Heap)
Mejor driver
   ↓
Asignación

🔹 Streams
filtrado de datos reales
transformación (map)
🔹 Heap
ranking eficiente O(log n)
selección óptima
🔹 Backend thinking
matching system
geolocalización
scoring