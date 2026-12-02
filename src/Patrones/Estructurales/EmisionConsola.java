package Patrones.Estructurales;

/** Implementación concreta Bridge para mostrar el boleto en consola. */
public class EmisionConsola implements CanalEmision {
    @Override public void enviar(String contenido) {
        System.out.println(contenido);
    }
}
