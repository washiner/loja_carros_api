package com.washiner.loja_carros_api.repository;

import com.washiner.loja_carros_api.domain.entity.CarroModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarroRepository extends JpaRepository<CarroModel, Long> {
}
