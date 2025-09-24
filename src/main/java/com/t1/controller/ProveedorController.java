package com.t1.controller;

import com.t1.dto.ProveedorDTO;
import com.t1.model.Proveedor;
import com.t1.service.IProveedorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/prooveedores")
@RequiredArgsConstructor
public class ProveedorController {
    private final IProveedorService service;
    private final ModelMapper modelMapper;

    @GetMapping
    public ResponseEntity<List<ProveedorDTO>> findAll() throws Exception{
        //ModelMapper modelMapper = new ModelMapper();
        //List<Proveedor> list = service.findAll();
        /*List<ProveedorDTO> list = service.findAll().stream().map(e -> new ProveedorDTO(
                e.getIdProveedor(),
                e.getNombre(),
                e.getRuc(),
                e.getDireccion(),
                e.getTelefono(),
                e.getCorreo()
        )).toList();*/
        /*List<ProveedorDTO> list = service.findAll().stream()
                .map(e -> modelMapper.map(e, ProveedorDTO.class))
                .toList();*/
        List<ProveedorDTO> list = service.findAll().stream()
                .map(this::convertToDto).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProveedorDTO>  findById(@PathVariable("id") Integer id) throws Exception{
        //Proveedor obj = service.findById(id);
        //ProveedorDTO obj = modelMapper.map(service.findById(id), ProveedorDTO.class);
        ProveedorDTO obj = convertToDto(service.findById(id));
        return  ResponseEntity.ok(obj);
    }

    @PostMapping
    public ResponseEntity<ProveedorDTO>  save(@Valid @RequestBody ProveedorDTO dto) throws Exception{
        //Proveedor obj = service.save(proveedor);
        //Proveedor obj = service.save(modelMapper.map(dto, Proveedor.class));
        Proveedor obj = service.save(convertToEntity(dto));
        //return ResponseEntity.ok(obj);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getIdProveedor()).toUri();
        //return new ResponseEntity<>(obj, HttpStatus.CREATED);
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProveedorDTO> update(@Valid @RequestBody ProveedorDTO dto, @PathVariable("id") Integer id) throws Exception{
        //Proveedor obj = service.update(modelMapper.map(dto, Proveedor.class) ,id);
        Proveedor obj = service.update(convertToEntity(dto) ,id);
        return ResponseEntity.ok(modelMapper.map(obj, ProveedorDTO.class));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) throws Exception{
        service.delete(id);
        return  ResponseEntity.noContent().build();
    }

    private ProveedorDTO convertToDto(Proveedor obj){
        return modelMapper.map(obj, ProveedorDTO.class);
    }
    private Proveedor convertToEntity(ProveedorDTO dto){
        return modelMapper.map(dto, Proveedor.class);

    }

}
