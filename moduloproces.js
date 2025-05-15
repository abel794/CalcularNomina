// -----------------------------
// DECLARACIÓN DE FUNCIONES
// -----------------------------

// Declaramos una función llamada 'saludar' que recibe un parámetro 'nombre'
// y retorna un mensaje de saludo usando template string (interpolación de texto)
function saludar(nombre) {
    return `Hola ${nombre}`; // Retorna "Hola [nombre]"
}

// Declaramos una función llamada 'sumar' que recibe dos parámetros num1 y num2
// y retorna la suma de ambos
function sumar(num1, num2) {
    return num1 + num2; // Retorna el resultado de la suma
}

// Declaramos una función llamada 'holaMundo' que no recibe parámetros
// y simplemente retorna la cadena "hola mundo"
function holaMundo() {
    return `hola mundo`; // Retorna el texto fijo
}

// Exportamos las funciones para que puedan ser utilizadas en otros archivos.
// module.exports es una sintaxis de Node.js para exportar objetos, funciones o variables
module.exports = {
    saludar,     // Exportamos la función saludar
    sumar,       // Exportamos la función sumar
    holaMundo    // Exportamos la función holaMundo
};


// -----------------------------
// USO DE CONSOLE PARA MENSAJES
// -----------------------------

// Muestra un mensaje normal en la consola
console.log('hola mundo');

// Muestra una advertencia en la consola
console.warn('ocurrió un error');

// Muestra un error simple en la consola
console.error('¡Ocurrió un error grave!');

// Muestra un objeto de error personalizado usando la clase Error
console.error(new Error('¡Ocurrió un nuevo error!'));


// -----------------------------
// IMPORTACIÓN DE FUNCIONES DESDE UN MÓDULO LOCAL
// -----------------------------

// Usamos require('./app') para importar funciones desde un archivo llamado app.js
// Las llaves indican desestructuración: importamos solo sumar y holaMundo del módulo
const { sumar, holaMundo } = require('./app'); // Nota: "./" indica que el archivo está en el mismo directorio

// -----------------------------
// USO DE FUNCIONES IMPORTADAS
// -----------------------------

// Llamamos a la función holaMundo() y mostramos el resultado en consola
console.log(holaMundo()); // Imprime "hola mundo"

// Llamamos a la función sumar() con los argumentos 10 y 20, y mostramos el resultado
console.log(sumar(10, 20)); // Imprime 30

// -----------------------------
// ARGUMENTOS DESDE LA TERMINAL (DESCOMENTAR PARA USAR)
// -----------------------------

/*
console.log(process); // Muestra todo el objeto process (muchísima información)

// Bucle que recorre los argumentos enviados al ejecutar el script desde el terminal
// process.argv es un array que contiene: [node, ruta_script, ...argumentos]
for (let iterar = 2; iterar < process.argv.length; iterar++) {
    console.log(process.argv[iterar]); // Muestra solo los argumentos enviados por el usuario
}

// Muestra el uso de memoria del proceso actual
console.log(process.memoryUsage());
*/


// -----------------------------
// MÓDULO OS (DESCOMENTAR PARA USAR)
// -----------------------------

/*
// Módulo 'os' permite obtener información del sistema operativo
const os = require('os');

console.log(os.type());       // Muestra el tipo de sistema operativo
console.log(os.homedir());    // Muestra el directorio del usuario actual
console.log(os.uptime());     // Muestra el tiempo encendido del sistema (en segundos)
console.log(os.userInfo());   // Muestra la info del usuario actual
*/

// -----------------------------
// FUNCIONES CON setTimeout Y setImmediate
// -----------------------------

// Declaramos una función que muestra un mensaje con el tema recibido
function mostrarTema(tema) {
    console.log(`Estoy aprendiendo ${tema}`);
}

/*
// setTimeout ejecuta la función mostrarTema después de 5 segundos
setTimeout(mostrarTema, 5000, 'Node.js con setTimeout');

// Ejemplo simple de setTimeout para sumar después de 2 segundos
function sumar(num1, num2) {
    console.log(num1 + num2);
}
setTimeout(sumar, 2000, 10, 20);
*/

/*
// setImmediate ejecuta la función justo después del ciclo actual del event loop
console.log("Antes de que se ejecute setImmediate");
setImmediate(mostrarTema, 'Node.js con setImmediate');
console.log("Después de que se ejecuta setImmediate");
*/

// -----------------------------
// FUNCIONES CON setInterval (DESCOMENTAR PARA USAR)
// -----------------------------

/*
// Ejecuta mostrarTema cada 1.5 segundos indefinidamente
setInterval(mostrarTema, 1500, 'Node.js con setInterval');

// Otra función con suma periódica
function sumar(a, b) {
    console.log(a + b);
}
setInterval(sumar, 1000, 10, 50);
*/


// -----------------------------
// MÓDULO 'fs' PARA MANEJAR ARCHIVOS
// -----------------------------

// Requerimos el módulo 'fs' que sirve para trabajar con archivos
const fs = require('fs');

/*
// Leer contenido de un archivo de forma asíncrona
fs.readFile('index.html', 'utf-8', (err, contenido) => {
    if (err) {
        throw err; // Si hay error, se lanza
    } else {
        console.log(contenido); // Muestra el contenido del archivo
    }
});
*/

/*
// Cambiar el nombre de un archivo
fs.rename('index.html', 'main.html', (err) => {
    if (err) {
        throw err;
    } else {
        console.log('Nombre cambiado exitosamente');
    }
});
*/

/*
// Agregar contenido al final de un archivo existente
fs.appendFile('index.html', '<p>hola</p>', (err) => {
    if (err) {
        throw err;
    } else {
        console.log('Contenido agregado con éxito');
    }
});
*/

/*
// Reemplazar todo el contenido del archivo con texto nuevo
fs.writeFile('index.html', 'Contenido nuevo', (err) => {
    if (err) {
        throw err;
    } else {
        console.log('Contenido reemplazado exitosamente');
    }
});
*/

// Eliminar un archivo llamado 'archivo.html'
fs.unlink('archivo.html', (err) => {
    if (err) {
        throw err;
    } else {
        console.log("Archivo eliminado con éxito");
    }
});
