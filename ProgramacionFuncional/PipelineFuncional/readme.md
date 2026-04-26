Objetivo del sistema

Cuando llega una solicitud de viaje:

🔹 Se genera una solicitud (Supplier)
🔹 Se asigna conductor (Function)
🔹 Se calcula precio dinámico (Function)
🔹 Se valida disponibilidad + reglas (Predicate)
🔹 Se confirma o rechaza viaje


🧠 DISEÑO

Supplier (request)
   ↓
Function (match driver)
   ↓
Function (pricing engine)
   ↓
Predicate (business rules)
   ↓
Result (accept/reject)

Resultados

modularidad
testabilidad
escalabilidad
composición funcional
facilidad de mantenimiento