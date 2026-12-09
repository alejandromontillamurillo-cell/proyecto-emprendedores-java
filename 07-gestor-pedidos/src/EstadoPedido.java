import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/** Estados posibles de un pedido y transiciones válidas entre ellos. */
public enum EstadoPedido {
    PENDIENTE,
    PREPARANDO,
    ENVIADO,
    ENTREGADO,
    CANCELADO;

    public boolean permite(EstadoPedido destino) {
        switch (this) {
            case PENDIENTE:
                return destino == PREPARANDO || destino == CANCELADO;
            case PREPARANDO:
                return destino == ENVIADO || destino == CANCELADO;
            case ENVIADO:
                return destino == ENTREGADO;
            case ENTREGADO:
            case CANCELADO:
            default:
                return false;
        }
    }

    public List<EstadoPedido> estadosSiguientes() {
        return Arrays.stream(values())
                .filter(this::permite)
                .collect(Collectors.toList());
    }
}
