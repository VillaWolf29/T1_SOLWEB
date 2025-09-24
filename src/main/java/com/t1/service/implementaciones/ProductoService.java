package com.t1.service.implementaciones;

import com.t1.model.Producto;
import com.t1.repository.IGenericRepository;
import com.t1.service.IProductoService;
import com.t1.repository.IProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductoService extends GenericService<Producto, Integer> implements IProductoService {
    private final IProductoRepository repo;
    @Override
    protected IGenericRepository<Producto, Integer> getRepo() {
        return repo;
    }
}
