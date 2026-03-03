package com.clasedeexcepciones.excepciones.Controladores;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clasedeexcepciones.excepciones.Servicio.FileContent;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/archivo")
public class ArchivoController {

    private final FileContent v_contenido;

    public ArchivoController(FileContent contenido){
        this.v_contenido = contenido;
    }

    @GetMapping("/lectura")
    public ResponseEntity<String> lectura(@RequestParam String ruta){
        try{
            String elArchivo = v_contenido.Lecturaarchivo(ruta);
            return ResponseEntity.ok(elArchivo);

        }catch (RuntimeException ERROR){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body("Error en lectura de archivo " + ERROR);
        }

    }
    


    
}
