package com.t1.controller;

import com.t1.dto.ProveedorDTO;
import com.t1.model.Producto;
import com.t1.dto.ProductoDTO;
import com.t1.model.Proveedor;
import com.t1.service.IProductoService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final IProductoService service;
    private final ModelMapper modelMapper;
    @GetMapping
    public ResponseEntity<List<ProductoDTO>>  findAll() throws Exception{
        //ModelMapper modelMapper = new ModelMapper();
        //List<Producto> list = service.findAll();
        /*List<ProductoDTO> list = service.findAll().stream().map(e -> new ProductoDTO(
                e.getIdProducto(),
                e.getNombre(),
                e.getDescripcion(),
                e.getCodigoBarra(),
                e.getPrecioCompra(),
                e.getPrecioVenta(),
                e.getStockActual(),
                e.getStockMinimo(),
                e.getEstado()
        )).toList();*/
        /*List<ProductoDTO> list = service.findAll().stream()
                .map(e -> modelMapper.map(e, ProductoDTO.class))
                .toList();*/
        List<ProductoDTO> list = service.findAll().stream()
                .map(this::convertToDto).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO>  findById(@PathVariable("id") Integer id) throws Exception{
        //Producto obj = service.findById(id);
        //ProductoDTO obj = modelMapper.map(service.findById(id), ProductoDTO.class);
        ProductoDTO obj = convertToDto(service.findById(id));
        return  ResponseEntity.ok(obj);
    }

    @PostMapping
    public ResponseEntity<ProductoDTO>  save(@RequestBody ProductoDTO dto) throws Exception{
        //Producto obj = service.save(producto);
        //Producto obj = service.save(modelMapper.map(dto, Producto.class));
        Producto obj = service.save(convertToEntity(dto));
        //return ResponseEntity.ok(obj);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getIdProducto()).toUri();
        //return new ResponseEntity<>(obj, HttpStatus.CREATED);
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> update(@RequestBody ProductoDTO dto, @PathVariable("id") Integer id) throws Exception{
        //Producto obj = service.update(modelMapper.map(dto, Producto.class) ,id);
        Producto obj = service.update(convertToEntity(dto) ,id);
        return ResponseEntity.ok(modelMapper.map(obj, ProductoDTO.class));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) throws Exception{
        service.delete(id);
        return  ResponseEntity.noContent().build();
    }

    private ProductoDTO convertToDto(Producto obj){
        return modelMapper.map(obj, ProductoDTO.class);
    }
    private Producto convertToEntity(ProductoDTO dto){
        return modelMapper.map(dto, Producto.class);

    }


}
