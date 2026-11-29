# Sistema de Gestión de Red de Computadores

Aplicación de consola desarrollada en **Java** (proyecto Maven) para la gestión integral de una red corporativa de computadores, combinando un **Árbol General** para la jerarquía organizacional y un **Grafo No Dirigido Ponderado** para la topología física/lógica y el cálculo de rutas óptimas.

---

## Descripción General

El sistema permite administrar de forma sincronizada los elementos estructurales de una red empresarial y los enlaces de comunicación entre sus dispositivos activos:

* **Jerarquía Organizacional (Árbol General):** Modela niveles desde la red corporativa raíz hasta cada dispositivo final (`Red` → `Sede` → `Área` → `Tipo de Dispositivo` → `Dispositivo`).
* **Topología de Conectividad (Grafo No Dirigido Ponderado):** Modela los dispositivos como vértices y las conexiones de red como aristas bidireccionales ponderadas por su **latencia en milisegundos (`ms`)**.

---

## Estructuras de Datos e Integración

### 1. Árbol General (`ArbolGeneral` / `TreeNode`)
* **Nodos dinámicos:** Cada `TreeNode` encapsula un `ElementoRed`, una referencia a su padre (`parent`) y una lista dinámica de hijos (`children`).
* **Operaciones principales:**
  * Inserción validada en la jerarquía (`Sede`, `Área`, `Tipo de Dispositivo`, `Dispositivo`).
  * Visualización completa del árbol con indentación por niveles.
  * Búsqueda recursiva por ID con ruta jerárquica completa.
  * Recorridos en profundidad (**Preorden**) y anchura (**Por Niveles**).
  * Consulta de nivel, padre directo, hijos directos y altura total del árbol.
  * Modificación de metadatos y eliminación en cascada de subárboles.

### 2. Grafo No Dirigido Ponderado (`GrafoRed` / `Edge`)
* **Representación:** Listas de adyacencia implementadas mediante mapas y listas dinámicas, donde cada arista (`Edge`) almacena el nodo destino, el tipo de enlace (`Fibra`, `UTP`, `Enlace WAN`) y la latencia en `ms`.
* **Algoritmos implementados:**
  * **BFS (Búsqueda en Anchura):** Exploración por capas de saltos mediante cola (`Queue`) y control de visitados.
  * **DFS (Búsqueda en Profundidad):** Exploración profunda con retroceso y control de visitados para evitar ciclos.
  * **Dijkstra:** Cálculo de la ruta de **menor latencia acumulada (`ms`)** entre dos dispositivos.

### 3. Sincronización Árbol ↔ Grafo (`SistemaRedService`)
* Al registrar un `Dispositivo` en el árbol, se crea automáticamente su vértice correspondiente en el grafo.
* Los nodos organizacionales (`SEDE`, `AREA`, `TIPO_DISPOSITIVO`) pertenecen exclusivamente al árbol.
* Al eliminar un nodo o subárbol en la jerarquía, cualquier `Dispositivo` afectado se elimina también del grafo junto con todas sus conexiones incidentes, evitando nodos o enlaces huérfanos.

---

## Funcionalidades del Menú

1. **Registrar elemento en la jerarquía** (`Sede` / `Área` / `Tipo` / `Dispositivo`).
2. **Consultar estructura jerárquica completa** (Árbol).
3. **Buscar elemento y ver su detalle/ubicación** (árbol + enlaces activos en el grafo).
4. **Mostrar recorridos del árbol** (Profundidad Preorden y Por Niveles).
5. **Consultar nivel, padre, hijos y altura del árbol**.
6. **Modificar datos de un elemento de la jerarquía**.
7. **Eliminar elemento / subárbol de la jerarquía** (con limpieza sincronizada en el grafo).
8. **Crear enlace de red entre dos dispositivos** (arista ponderada no dirigida).
9. **Eliminar enlace de red entre dos dispositivos**.
10. **Consultar enlaces de un dispositivo y verificar conexión directa**.
11. **Ejecutar recorrido BFS** (por niveles de saltos).
12. **Ejecutar recorrido DFS** (en profundidad).
13. **Calcular ruta de menor latencia entre dos dispositivos** (Algoritmo de Dijkstra).
14. **Mostrar resumen estadístico del sistema**.
0. **Salir**.

---

## Estructura del Proyecto

```text
Red_de_Computadores/
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            └── ... (paquetes de modelo, árbol, grafo, servicio y aplicación principal)