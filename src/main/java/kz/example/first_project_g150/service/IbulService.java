package kz.example.first_project_g150.service;

import kz.example.first_project_g150.model.IBUL;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IbulService {
    IBUL getIbulById(int id);
    void  addIbul(IBUL ibul);
    List<IBUL> getAllIbuls();
    void updateIbul(IBUL ibul);
    void deleteIbul(int id);
}
