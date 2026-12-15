package cl.duoc.aldea.model;

// Clase padre abstracta: lo que comparten todos los contratos de la aldea.
// ✔ ENTREGADO: atributos privados, getters, constantes, toString y firmas.
// ⛏ MISIÓN 2: agrega 2 validaciones de rango en el constructor y completa marcarCompletado().
public abstract class Contrato {

    // Límites del caso (también existen como CHECK en MySQL).
    public static final int UNIDADES_MIN = 1;
    public static final int UNIDADES_MAX = 2304;     // 36 stacks de 64 = un inventario lleno
    public static final int BASE_MIN = 1;
    public static final int BASE_MAX = 64;
    public static final int CODIGO_MAX = 10;
    public static final int DESCRIPCION_MAX = 60;

    private final int id;
    private final String codigo;
    private final String descripcion;
    private final int unidades;
    private final int recompensaBase;
    private boolean completado;

    // Constructor completo: se usa al reconstruir contratos leídos desde MySQL.
    protected Contrato(int id, String codigo, String descripcion, int unidades,
                       int recompensaBase, boolean completado) {
        // ✔ EJEMPLO ENTREGADO: así se valida y se rechaza un dato malo.
        if (codigo == null || codigo.isBlank() || descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("Código y descripción son obligatorios.");
        }
        if (codigo.trim().length() > CODIGO_MAX) {
            throw new IllegalArgumentException("El código admite hasta " + CODIGO_MAX + " caracteres.");
        }
        if (descripcion.trim().length() > DESCRIPCION_MAX) {
            throw new IllegalArgumentException("La descripción admite hasta " + DESCRIPCION_MAX + " caracteres.");
        }
        // ⛏ MISIÓN 2 · Agrega AQUÍ dos validaciones más, iguales a las de arriba:
        if (unidades < UNIDADES_MIN || unidades > UNIDADES_MAX){
            throw  new IllegalArgumentException("Las unidades deben estar entre 1 y 2304.");
        }
        if(recompensaBase < BASE_MIN || recompensaBase > BASE_MAX){
            throw  new IllegalArgumentException("La recompensa base debe estar entre 1 y 64.");
        }

        this.id = id;
        this.codigo = codigo.trim().toUpperCase();      // "rec-001 " → "REC-001"
        this.descripcion = descripcion.trim();
        this.unidades = unidades;
        this.recompensaBase = recompensaBase;
        this.completado = completado;
    }

    // Constructor sobrecargado: contrato nuevo (aún sin id y pendiente).
    protected Contrato(String codigo, String descripcion, int unidades, int recompensaBase) {
        this(0, codigo, descripcion, unidades, recompensaBase, false);
    }

    public int getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getDescripcion() { return descripcion; }
    public int getUnidades() { return unidades; }
    public int getRecompensaBase() { return recompensaBase; }
    public boolean isCompletado() { return completado; }

    // Texto para la columna "Estado" de la tabla.
    public String getEstado() {
        return completado ? "COMPLETADO" : "PENDIENTE";
    }

    // Columna "Esmeraldas" de la tabla: delega en el método polimórfico.
    public int getRecompensa() {
        return calcularRecompensa();
    }

    // ⛏ MISIÓN 2 · Un contrato solo se completa una vez.
    //   Si ya estaba completado: IllegalStateException("El contrato <CÓDIGO> ya está completado.")
    //   Si no: cambia el estado a completado.
    public void marcarCompletado() {
        if (completado){
            throw new IllegalStateException("El contrato " + codigo + " ya está completado.");
        }
        else
            completado = true;

    }

    // Cada subclase responde con su propio tipo y su propia regla de esmeraldas.
    public abstract String getTipo();

    public abstract int calcularRecompensa();

    @Override
    public String toString() {
        return codigo + " · " + descripcion + " · " + getTipo() + " · " + calcularRecompensa() + " esmeraldas";
    }
}
