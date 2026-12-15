package cl.duoc.msMensajeria.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import cl.duoc.msMensajeria.model.Mensajeria;
import cl.duoc.msMensajeria.repository.MensajeriaRepository;

@Service
public class MensajeriaService {

    private final MensajeriaRepository repository;

    public MensajeriaService(MensajeriaRepository repository) {
        this.repository = repository;
    }

    // Guarda nuevo contacto
    public Mensajeria guardar(Mensajeria contacto) {
        contacto.setId(null);
        contacto.setEstado("PENDIENTE");
        contacto.setRespuesta(null);
        contacto.setFechaRespuesta(null);
        return repository.save(contacto);
    }

    // Consulta todos los contactos almacenados
    public List<Mensajeria> listar() {
        return repository.findAll();
    }

    // Responde al mensaje y actualiza el estado a VISTO
    public Optional<Mensajeria> responderYMarcarVisto(Long id, String respuestaTexto) {
        if (respuestaTexto == null || respuestaTexto.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar una respuesta antes de marcar el mensaje como VISTO.");
        }

        return repository.findById(id).map(msg -> {
            msg.setRespuesta(respuestaTexto.trim());
            msg.setFechaRespuesta(LocalDateTime.now());
            msg.setEstado("VISTO");
            return repository.save(msg);
        });
    }

    // Bloquea marcar como VISTO directamente si no existe respuesta previa
    public Optional<Mensajeria> marcarVisto(Long id) {
        return repository.findById(id).map(msg -> {
            if (msg.getRespuesta() == null || msg.getRespuesta().trim().isEmpty()) {
                throw new IllegalStateException("No se puede marcar como VISTO un mensaje sin respuesta del administrador.");
            }
            if (msg.getFechaRespuesta() == null) {
                msg.setFechaRespuesta(LocalDateTime.now());
            }
            msg.setEstado("VISTO");
            return repository.save(msg);
        });
    }

    // Eliminar mensaje por ID
    public boolean eliminar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}