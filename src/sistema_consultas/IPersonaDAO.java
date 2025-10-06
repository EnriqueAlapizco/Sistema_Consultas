/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_consultas;

import java.util.List;

public interface IPersonaDAO {
    boolean agregarPersona(String nombre, List<String> telefonos, List<String> direcciones);
    boolean eliminarPersona(int id);
    String[] obtenerPersonaBasicaPorId(int id);
    List<String> obtenerTelefonosPorPersona(int personaId);
    List<String> obtenerDireccionesPorPersona(int personaId);
    List<Object[]> obtenerTodasDirecciones(); // {id, calle}
    boolean actualizarPersona(int id, String nombre, List<String> telefonos, List<Integer> direccionIds);
    List<Integer> obtenerTodosLosIds();
}