package com.washiner.loja_carros_api.service;

import com.washiner.loja_carros_api.controller.CarroController;
import com.washiner.loja_carros_api.domain.entity.CarroModel;
import com.washiner.loja_carros_api.repository.CarroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarroService {

    final private CarroRepository carroRepository;

    public CarroService(CarroRepository carroRepository){
        this.carroRepository = carroRepository;
    }


    public List<CarroModel> listarCarrosService() {
        return carroRepository.findAll();
    }
}
