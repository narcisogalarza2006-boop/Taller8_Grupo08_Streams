# Taller 8 — Streams API: Total de cosecha por Provincia

**Programación 3 · Orientada a Objetos Avanzada POO**

Universidad Agraria del Ecuador · Facultad de Ciencias Agrarias
Dr. Jacobo Bucaram Ortiz 
Período 2026-2027 · Paralelo 4SC · Grupo número 08

---

## Descripción

Pipeline con la **Streams API de Java** que calcula el total de kilogramos cosechados por provincia y los muestra ordenados de mayor a menor. Aplica `Collectors.groupingBy` con `summingDouble` como colector descendente.

---

## Integrantes

| # | Nombre |
|---|--------|
| 1 | María Anchundia |
| 2 | Brithany Rivera |
| 3 | Michael Caicedo |
| 4 | Alfonso Olvera |
| 5 | Narciso Galarza Villón |

---

## Estructura del proyecto

```
taller8_prog3/
├── Cosecha.java          # Record inmutable con los campos de cada cosecha
├── DatosCosechas.java    # Fuente de datos de ejemplo (8 cosechas)
└── TallerStreams.java    # Pipeline principal: groupingBy + summingDouble
```

---

## Requisitos

- JDK 21
- IntelliJ IDEA Community (recomendado) o cualquier IDE Java

---

## Cómo ejecutar

1. Clona el repositorio:
   ```bash
   git clone https://github.com/<usuario>/Taller8_Grupo08_Streams.git
   ```
2. Abre la carpeta en IntelliJ IDEA: **File → Open**
3. Clic derecho en `TallerStreams.java` → **Run 'TallerStreams.main()'**

---

## Salida esperada

```
=== Total de cosecha por provincia (kg) ===
-------------------------------------------
Los Ríos        -> 7,700 kg
El Oro          -> 5,000 kg
Guayas          -> 3,800 kg
Manabí          -> 1,500 kg
-------------------------------------------
Total general   -> 18,000 kg
```

> La suma de las cuatro provincias es exactamente **18 000 kg**.

---

## Concepto clave

`Collectors.groupingBy(Cosecha::provincia, Collectors.summingDouble(Cosecha::kg))`
agrupa los elementos del Stream por provincia y acumula los kg de cada grupo en un `Map<String, Double>`, que luego se ordena con `comparingByValue().reversed()`.

---

**Docente:** Ing. Hamilton Francisco Villamar Barros, MSc.
