package br.com.terraria.repository;

import br.com.terraria.model.Boss;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BossRepository extends JpaRepository<Boss, Long> {
}
