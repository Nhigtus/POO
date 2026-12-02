/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 *
 * @author nhigtus
 */
public class Validaciones {
    
    // Nombre: mínimo 3 caracteres, solo letras (con tildes/ñ) y espacios
    private static final String REGEX_NOMBRE = "^[A-Za-zÁÉÍÓÚáéíóúÑñÜü ]{3,}$";

    // Correo corporativo: CAMBIA "empresa\\.com" por el dominio de la empresa del enunciado
    private static final String REGEX_CORREO = "^[a-zA-Z0-9._-]+@gmail\\.com$";

    // Password: mínimo 8, al menos 1 mayúscula, 1 dígito y 1 carácter especial
    private static final String REGEX_PASSWORD = "^(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$";

    // SKU: 3 letras mayúsculas, guion, 4 números  (ELT-4012) -> longitud exacta 8
    private static final String REGEX_SKU = "^[A-Z]{3}-\\d{4}$";

    // Fecha DD/MM/AAAA
    private static final String REGEX_FECHA = "^(0[1-9]|[12]\\d|3[01])/(0[1-9]|1[0-2])/\\d{4}$";

    // Números
    private static final String REGEX_ENTERO  = "^\\d+$";               // stock, id, nivel
    private static final String REGEX_DECIMAL = "^\\d+([.,]\\d{1,2})?$"; // precio, salario

    public static void validarNombre(String n) throws ValidacionException {
        if (n == null || !n.trim().matches(REGEX_NOMBRE))
            throw new ValidacionException("El nombre debe tener mínimo 3 letras, puede tener espacios y no debe tener números ni caracteres especiales.");
    }

    
    //==================
    public static void validarCorreo(String c) throws ValidacionException {
        if (c == null || !c.trim().matches(REGEX_CORREO))
            throw new ValidacionException("El correo debe ser corporativo (ej: nombre.apellido@gmail.com).");
    }
//======================================
    public static void validarPassword(String p) throws ValidacionException {
        if (p == null || !p.matches(REGEX_PASSWORD))
            throw new ValidacionException("La contraseña debe tener mínimo 8 caracteres, 1 mayúscula, 1 número y 1 carácter especial.");
    }

    public static void validarSKU(String sku) throws ValidacionException {
        if (sku == null || !sku.trim().matches(REGEX_SKU))
            throw new ValidacionException("El SKU debe tener 3 letras mayúsculas, un guion y 4 números (ej: ELT-4012).");
    }

    public static void validarFecha(String f) throws ValidacionException {
        if (f == null || !f.trim().matches(REGEX_FECHA))
            throw new ValidacionException("La fecha debe tener el formato DD/MM/AAAA.");
        try { // la regex no detecta 31/02/2025; esto sí
            LocalDate.parse(f.trim(), DateTimeFormatter.ofPattern("dd/MM/uuuu")
                    .withResolverStyle(ResolverStyle.STRICT));
        } catch (DateTimeParseException e) {
            throw new ValidacionException("La fecha no existe en el calendario.");
        }
    }

    public static void validarEntero(String v, String campo) throws ValidacionException {
        if (v == null || !v.trim().matches(REGEX_ENTERO))
            throw new ValidacionException("El campo '" + campo + "' solo admite números enteros positivos.");
    }

    public static void validarDecimal(String v, String campo) throws ValidacionException {
        if (v == null || !v.trim().matches(REGEX_DECIMAL))
            throw new ValidacionException("El campo '" + campo + "' solo admite números (ej: 45000 o 45000.50).");
    }
    
}
