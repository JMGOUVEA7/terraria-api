package br.com.terraria.service;

import br.com.terraria.model.Npc;
import br.com.terraria.repository.NpcRepository;
import org.springframework.stereotype.Service;

@Service
public class NpcService extends CrudService<Npc> {
    public NpcService(NpcRepository repository) { super(repository); }
}
