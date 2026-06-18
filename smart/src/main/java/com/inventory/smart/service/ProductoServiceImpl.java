package com.inventory.smart.service;

import com.inventory.smart.exception.BusinessRuleException;
import com.inventory.smart.exception.ResourceNotFoundException;
import com.inventory.smart.model.Categoria;
import com.inventory.smart.model.Producto;
import com.inventory.smart.repository.CategoriaRepository;
import com.inventory.smart.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    @Override
    public Producto findById(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró el producto con ID: " + id));
    }

    @Override
    public Producto save(Producto producto, Long categoriaId) {
        // Regla de negocio: Al crear, el stock inicial debe ser >= 0
        if (producto.getStock() < 0) {
            throw new BusinessRuleException("El stock inicial no puede ser un número negativo.");
        }

        // Buscar la categoría para la composición
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new ResourceNotFoundException("No se puede crear el producto. No existe la categoría con ID: " + categoriaId));
        
        producto.setCategoria(categoria);
        return productoRepository.save(producto);
    }

    @Override
    public Producto update(Long id, Producto producto, Long categoriaId) {
        Producto existente = findById(id);
        
        existente.setNombre(producto.getNombre());
        existente.setDescripcion(producto.getDescripcion());
        existente.setPrecio(producto.getPrecio());
        
        if (categoriaId != null) {
            Categoria categoria = categoriaRepository.findById(categoriaId)
                    .orElseThrow(() -> new ResourceNotFoundException("No se puede actualizar el producto. No existe la categoría con ID: " + categoriaId));
            existente.setCategoria(categoria);
        }
        
        return productoRepository.save(existente);
    }

    @Override
    public void deleteById(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new ResourceNotFoundException("No se puede eliminar. No existe el producto con ID: " + id);
        }
        productoRepository.deleteById(id);
    }

    @Override
    public List<Producto> buscarPorNombre(String q) {
        if (q == null || q.trim().isEmpty()) {
            throw new BusinessRuleException("El parámetro de búsqueda 'q' no puede estar vacío.");
        }
        return productoRepository.buscarPorNombre(q);
    }
}
