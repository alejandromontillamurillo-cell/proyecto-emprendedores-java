import java.util.List;

/** Convierte una lista de productos en una página HTML independiente. */
public class GeneradorCatalogoHtml {
    public String generar(List<ProductoCatalogo> productos) {
        if (productos == null || productos.isEmpty()) {
            throw new IllegalArgumentException("Añade al menos un producto para crear el catálogo.");
        }

        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n")
                .append("<html lang=\"es\">\n<head>\n")
                .append("  <meta charset=\"UTF-8\">\n")
                .append("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n")
                .append("  <title>Catálogo de productos</title>\n")
                .append("  <style>\n")
                .append("    body{font-family:Arial,sans-serif;max-width:1000px;margin:40px auto;padding:0 20px;color:#243044;background:#f4f7fb}\n")
                .append("    h1{text-align:center;color:#174a7e}.productos{display:grid;grid-template-columns:repeat(auto-fit,minmax(220px,1fr));gap:18px}\n")
                .append("    article{background:white;border-radius:12px;padding:20px;box-shadow:0 3px 12px #0001}small{color:#52657b}\n")
                .append("    .precio{font-size:1.3rem;font-weight:bold;color:#147a50}\n")
                .append("  </style>\n</head>\n<body>\n")
                .append("  <h1>Catálogo de productos</h1>\n  <main class=\"productos\">\n");

        for (ProductoCatalogo producto : productos) {
            html.append("    <article>\n")
                    .append("      <small>").append(escapar(producto.getCategoria())).append("</small>\n")
                    .append("      <h2>").append(escapar(producto.getNombre())).append("</h2>\n")
                    .append("      <p>").append(escapar(producto.getDescripcion())).append("</p>\n")
                    .append("      <p class=\"precio\">").append(escapar(producto.getPrecio().toPlainString()))
                    .append(" €</p>\n")
                    .append("    </article>\n");
        }

        html.append("  </main>\n</body>\n</html>\n");
        return html.toString();
    }

    private String escapar(String texto) {
        return texto.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
