package br.com.terraria.controller;

import br.com.terraria.model.Boss;
import br.com.terraria.service.BossService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bosses")
public class BossController extends CrudController<Boss> {
    public BossController(BossService service) { super(service); }
}
