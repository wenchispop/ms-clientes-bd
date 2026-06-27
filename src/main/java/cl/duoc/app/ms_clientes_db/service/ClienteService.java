package cl.duoc.app.ms_clientes_db.service;

import cl.duoc.app.ms_clientes_db.model.dto.ClienteDTO;
import cl.duoc.app.ms_clientes_db.model.entity.Cliente;
import cl.duoc.app.ms_clientes_db.repository.ClienteRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Slf4j
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    // Listar
    public List<ClienteDTO> listarClientes() {
        log.info("Listando todos los clientes");
        return clienteRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    // Crear
    public ClienteDTO crearCliente(ClienteDTO dto) {
        log.info("Creando nuevo cliente con email: {}", dto.getEmail());
        Cliente cliente = convertirAEntidad(dto);
        Cliente guardado = clienteRepository.save(cliente);
        log.info("Cliente creado con ID: {}", guardado.getId());
        return convertirADTO(guardado);
    }

    // Obtener por ID
    public ClienteDTO obtenerClientePorId(Long id) {
        log.info("Buscando cliente con ID: {}", id);
        Cliente cliente = clienteRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Cliente no encontrado con ID: " + id));
        return convertirADTO(cliente);
    }

    // Actualizar cliente
    public ClienteDTO actualizarCliente(Long id, ClienteDTO dto) {
        log.info("Actualizando cliente con ID: {}", id);
        Cliente clienteExistente = clienteRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Cliente no encontrado con ID: " + id));
        clienteExistente.setNombre(dto.getNombre());
        clienteExistente.setEmail(dto.getEmail());
        clienteExistente.setTelefono(dto.getTelefono());
        clienteExistente.setDireccion(dto.getDireccion());
        Cliente actualizado = clienteRepository.save(clienteExistente);
        log.info("Cliente actualizado: {}", actualizado);
        return convertirADTO(actualizado);
    }

    //Eliminar cliente
    public void eliminarCliente(Long id) {
        log.info("Eliminando cliente con ID: {}", id);
        if (!clienteRepository.existsById(id)) {
            throw new NoSuchElementException("Cliente no encontrado con ID: " + id);
        }
        clienteRepository.deleteById(id);
        log.info("Cliente eliminado con ID: {}", id);
    }

    // Métodos de conversion
    private ClienteDTO convertirADTO(Cliente cliente) {
        return new ClienteDTO(
                cliente.getId(),
                cliente.getNombre(),
                cliente.getEmail(),
                cliente.getTelefono(),
                cliente.getDireccion()
        );
    }

    private Cliente convertirAEntidad(ClienteDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setId(dto.getId());
        cliente.setNombre(dto.getNombre());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefono(dto.getTelefono());
        cliente.setDireccion(dto.getDireccion());
        return cliente;
    }
}