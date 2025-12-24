package com.exemplo.pagamentos;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PagamentoRepo extends JpaRepository<Pagamento, Long> {
}
