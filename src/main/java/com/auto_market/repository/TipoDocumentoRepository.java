package com.auto_market.repository;

import com.auto_market.entity.TipoDocumento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// CAMBIA <TipoDocumento, Integer> POR <TipoDocumento, Long>
public interface TipoDocumentoRepository extends JpaRepository<TipoDocumento, Long> {
}