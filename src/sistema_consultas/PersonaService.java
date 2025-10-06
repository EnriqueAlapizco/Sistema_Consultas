/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_consultas;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * PersonaService: capa entre GUI y DAO.
 * - Valida datos de entrada.
 * - Orquesta operaciones compuestas.
 */
public class PersonaService {
    private final IPersonaDAO dao;

    // Inyección por constructor (permite pruebas y cambiar implementación)
    public PersonaService(IPersonaDAO dao) {
        this.dao = Objects.requireNonNull(dao);
    }

    // Constructor por defecto para mantener compatibilidad
    public PersonaService() {
        this(new PersonaDAO());
    }

    // --- ALTA ---
    public boolean altaPersona(String nombre, List<String> telefonos, List<String> direcciones) {
        if (nombre == null || nombre.trim().isEmpty()) return false;
        List<String> t = cleanStringList(telefonos);
        List<String> d = cleanStringList(direcciones);
        return dao.agregarPersona(nombre.trim(), t, d);
    }

    // --- BAJA ---
    public boolean bajaPersona(int id) {
        if (id <= 0) return false;
        return dao.eliminarPersona(id);
    }

    // --- CONSULTAS ---
    public String[] obtenerPersonaBasica(int id) {
        return dao.obtenerPersonaBasicaPorId(id);
    }

    public List<String> obtenerTelefonos(int id) {
        return dao.obtenerTelefonosPorPersona(id);
    }

    public List<String> obtenerDirecciones(int id) {
        return dao.obtenerDireccionesPorPersona(id);
    }

    public List<Object[]> obtenerTodasDirecciones() {
        return dao.obtenerTodasDirecciones();
    }

    // --- ACTUALIZACIÓN ---
    public boolean actualizarPersona(int id, String nombre, List<String> telefonos, List<Integer> direccionIds) {
        if (id <= 0 || nombre == null || nombre.trim().isEmpty()) return false;
        List<String> t = cleanStringList(telefonos);
        return dao.actualizarPersona(id, nombre.trim(), t, direccionIds);
    }

    // --- OBTENER TODAS LAS PERSONAS ---
    public List<Persona> obtenerTodas() {
        List<Persona> lista = new ArrayList<>();

        // Suponemos que el DAO tiene métodos para obtener todos los IDs y nombres
        List<Object[]> registros = dao.obtenerTodasDirecciones(); // Reutilizamos método para direcciones
        // Nota: necesitamos IDs de personas. Creamos un método temporal en DAO si no existe.
        List<Integer> personaIds = dao.obtenerTodosLosIds(); // <-- nuevo método que hay que implementar en PersonaDAO

        for (Integer id : personaIds) {
            String[] datosBasicos = dao.obtenerPersonaBasicaPorId(id);
            if (datosBasicos == null) continue;
            String nombre = datosBasicos[0];

            List<String> telefonos = dao.obtenerTelefonosPorPersona(id);
            List<String> direcciones = dao.obtenerDireccionesPorPersona(id);

            // Convertimos direcciones a IDs para la clase Persona
            List<Integer> direccionIds = new ArrayList<>();
            for (String dir : direcciones) {
                // Buscamos ID de cada dirección
                for (Object[] d : registros) {
                    if (d[1].equals(dir)) direccionIds.add((Integer) d[0]);
                }
            }

            Persona p = new Persona(id, nombre, direccionIds, telefonos);
            lista.add(p);
        }

        return lista;
    }

    // --- UTIL ---
    private List<String> cleanStringList(List<String> lista) {
        List<String> out = new ArrayList<>();
        if (lista == null) return out;
        for (String s : lista) if (s != null && !s.trim().isEmpty()) out.add(s.trim());
        return out;
    }
    
    
    
        public Persona obtenerPersona(int id) {
        if (id <= 0) return null;
        String[] datosBasicos = dao.obtenerPersonaBasicaPorId(id);
        if (datosBasicos == null) return null;
        List<String> telefonos = dao.obtenerTelefonosPorPersona(id);
        List<String> direcciones = dao.obtenerDireccionesPorPersona(id);
        // Suponiendo que las direcciones completas no se guardan como IDs en la clase Persona,
        // si quieres, puedes mapear direcciones a IDs si usas getDireccionIds
        return new Persona(id, datosBasicos[0], null, telefonos);
    }
}