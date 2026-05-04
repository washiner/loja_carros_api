package com.washiner.loja_carros_api.controller;

import com.washiner.loja_carros_api.domain.entity.CarroModel;
import com.washiner.loja_carros_api.service.CarroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")// conecta com front pois e blokiado por motivo de segurança, nao e a melhor opçao o certo e fazer na config uma classe e ja fazer pra todos verbos mas aqui e so estudo
@RestController
@RequestMapping("/carros")
public class CarroController {


    final private CarroService carroService;

    @GetMapping
    public ResponseEntity<List<CarroModel>> listarCarros(){
        return ResponseEntity.ok(carroService.listarCarrosService());
    }
}
