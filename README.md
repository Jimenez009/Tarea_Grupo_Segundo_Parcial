# 🏦 Simulador de Cajero Automático - BAC Credomatic

Este es un aplicativo web desarrollado en Java utilizando **JavaServer Faces (JSF)** que simula la lógica básica y la interfaz de un cajero automático inspirado en la red ATM de BAC Credomatic. Fue desarrollado como parte de la clase de Programación Web 2.

## 👥 Integrantes del Grupo
* [Jose Alfredo Jimenez / 202310130219]
* [Jair Leonardo Breve/ 202310130039]
* [Ronmel David Sarmiento/ 202210130132]
* [Allan Gerardo Nuñez / 202320130099]
* [Stephanie Alejandra Chevez / 202410060605]
* [Karol Andrea Maldonado / 2022220010211]

---

## 🚀 Funcionalidades Principales
1. **Retiro de Efectivo:** Valida credenciales, disponibilidad de saldo y montos positivos.
2. **Depósito de Efectivo:** Permite sumar fondos a una cuenta validando el PIN.
3. **Consulta de Saldo e Historial:** Muestra el saldo actual y un registro detallado de todas las transacciones realizadas (depósitos y retiros).

---

## 🛠️ Tecnologías y Requisitos Previos
* **Lenguaje:** Java 21
* **Framework Web:** Jakarta EE (JSF 4.1.2 - Facelets)
* **Servidor de Aplicaciones:** Apache Tomcat 11.0.22
* **Gestor de Dependencias:** Maven
* **Persistencia:** Archivos planos (CSV)

---

## ⚙️ Instrucciones de Instalación y Ejecución

Para ejecutar este proyecto en un entorno local, sigue estos pasos:

### 1. Configuración de la Base de Datos (Archivos CSV)
El sistema utiliza archivos externos para guardar la información y que esta no se pierda al reiniciar el servidor.
1. Ve a la carpeta principal de tu usuario en tu computadora (Ejemplo en Windows: `C:\Users\TuUsuario\`).
2. Crea una carpeta exactamente en la carpeta raiz del programa con el nombre: `Datos`.
3. Dentro de esa carpeta, crea un archivo llamado `clientes.csv` y pega los siguientes datos de prueba iniciales:
   ```text
   11112222,1234,5000.0
   33334444,4321,1500.0
   55556666,1111,8000.0
   77778888,2222,300.0
   99990000,5678,12500.0