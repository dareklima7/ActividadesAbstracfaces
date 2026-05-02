# Coche Híbrido

Partiendo de la clase CocheCombustion, se podría crear un coche híbrido añadiendo:

## Nuevos atributos
- bateriaElectrica (0-100)
- motorElectricoEncendido (true/false)

## Nueva interfaz
Crear una interfaz `Electrico` con métodos:
- cargarBateria()
- usarMotorElectrico()

## Funcionamiento
- El coche puede arrancar en modo eléctrico si la batería está por encima de un nivel mínimo.
- Si se agota la batería, cambia a motor de combustión.
- Al moverse en modo eléctrico, se consume batería.
- Al moverse en modo combustión, se consume combustible como en CocheCombustion.

El coche híbrido extendería `CocheCombustion` e implementaría `Electrico`.
