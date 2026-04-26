🏦 Caso real: Sistema de cuentas bancarias concurrente

🎯 Problema real

Un banco debe procesar:

Miles de transferencias simultáneas
Consultas de saldo concurrentes
Operaciones IO (DB, APIs externas)

Con threads tradicionales → alto costo
Con Virtual Threads → ultra escalable

🧠 Concepto clave

Los Virtual Threads permiten escribir código bloqueante (simple) pero escalar como si fuera reactivo.