package com.alexis.apijwt.clientes;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/clientes")
public class ClientesController {

    private final List<Map<String,Object>> db = new ArrayList<>();

    public ClientesController() {
        // datos ejemplo
        db.add(Map.of("id",1,"nombre","Juan","correo","juan@example.com"));
        db.add(Map.of("id",2,"nombre","Ana","correo","ana@example.com"));
    }

    @GetMapping
    public ResponseEntity<List<Map<String,Object>>> listar(@AuthenticationPrincipal String username) {
        // username viene del token
        System.out.println("Petición por: " + username);
        return ResponseEntity.ok(db);
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Map<String,String> body) {
        int id = db.size() + 1;
        Map<String,Object> nuevo = new HashMap<>();
        nuevo.put("id", id);
        nuevo.put("nombre", body.get("nombre"));
        nuevo.put("correo", body.get("correo"));
        db.add(nuevo);
        return ResponseEntity.status(201).body(nuevo);
    }
}