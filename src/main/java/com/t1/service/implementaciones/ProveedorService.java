package com.t1.service.implementaciones;

import com.t1.model.Proveedor;
import com.t1.repository.IGenericRepository;
import com.t1.service.IProveedorService;
import com.t1.repository.IProveedorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProveedorService extends GenericService<Proveedor, Integer> implements IProveedorService {
    private final IProveedorRepository repo;
    @Override
    protected IGenericRepository<Proveedor, Integer> getRepo() {
        return repo;
    }

}
