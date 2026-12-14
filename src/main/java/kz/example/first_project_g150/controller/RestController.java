package kz.example.first_project_g150.controller;

import kz.example.first_project_g150.model.IBUL;
import kz.example.first_project_g150.service.IbulService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@org.springframework.web.bind.annotation.RestController
@RequiredArgsConstructor
@RequestMapping(value="/ibuls")
public class RestController {
    private final IbulService ibulService;

    @GetMapping(value = "/")
    public List<IBUL> getAllIbuls(){
        return ibulService.getAllIbuls();
    }
}
