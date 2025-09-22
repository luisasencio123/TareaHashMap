/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareahashmap;

/**
 *
 * @author USUARIO
 */
import java.util.HashMap;

public class TareaHashMap {
    public static void main(String[] args) {
        // 1. Crear el mapa con valores iniciales
        HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre", "Luis Asencio");
        informacionPersonal.put("edad", 20);
        informacionPersonal.put("ciudad", "Huaquillas");

        // 2. Acceder y modificar valores
        // Cambiar el valor de "ciudad"
        informacionPersonal.put("ciudad", "Huaquillas");
        // Agregar nueva clave "profesion"
        informacionPersonal.put("profesion", "Estudiante");

        // 3. Verificar existencia de claves
        if (!informacionPersonal.containsKey("telefono")) {
            informacionPersonal.putIfAbsent("telefono", "0967337172");
        }

        // 4. Eliminar la clave "edad"
        informacionPersonal.remove("edad");

        // 5. Imprimir el resultado final
        System.out.println("Contenido final del HashMap:");
        System.out.println(informacionPersonal);
    }
}