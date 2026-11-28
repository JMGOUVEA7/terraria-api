package br.com.terraria.service;

import br.com.terraria.model.Boss;
import br.com.terraria.repository.BossRepository;
import org.springframework.stereotype.Service;

@Service
public class BossService extends CrudService<Boss> {
    public BossService(BossRepository repository) { super(repository); }
}
