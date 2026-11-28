package br.com.terraria.controller;

import br.com.terraria.model.Npc;
import br.com.terraria.service.NpcService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/npcs")
public class NpcController extends CrudController<Npc> {
    public NpcController(NpcService service) { super(service); }
}
