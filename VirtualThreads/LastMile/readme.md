🚚 Caso real: Plataforma de última milla (tipo Rappi / Uber Eats / Mercado Envíos)

Problema

Miles de pedidos simultáneos
Asignación dinámica a repartidores
Tracking en tiempo real
Reintentos, cancelaciones, optimización de rutas
Integraciones externas (mapas, pagos, notificaciones)

⚡ Problema clásico (sin Virtual Threads)

Pool de 200 threads
10,000 pedidos concurrentes → colapsa
Bloqueos por:
llamadas HTTP (mapas)
consultas DB
cálculo de rutas

⚡ Solución con Virtual Threads

👉 Cada pedido = 1 virtual thread
👉 Puedes tener 100k+ tareas concurrentes sin morir

┌──────────────────────────────┐
│        API Layer (REST)      │
└──────────────┬───────────────┘
               │
┌──────────────▼───────────────┐
│   Order Orchestrator Service │  <-- Virtual Threads
└──────────────┬───────────────┘
               │
 ┌─────────────┼─────────────┐
 │             │             │
▼              ▼             ▼
Inventory   Payment     Dispatch Service
Service     Service        │
                           ▼
                   Routing Engine
                           ▼
                    Driver Service
                           ▼
                    Tracking Service