package kz.example.first_project_g150.service.impl;

import kz.example.first_project_g150.model.IBUL;
import kz.example.first_project_g150.repository.IbulRepository;
import kz.example.first_project_g150.service.IbulService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IbulServiceImpl implements IbulService {
    private final IbulRepository ibulRepository;

    @Override
    public IBUL getIbulById(int id) {
        return ibulRepository.findById(id).get();
    }

    @Override
    public void addIbul(IBUL ibul) {
        ibulRepository.save(ibul);
    }

    @Override
    public List<IBUL> getAllIbuls() {
        return ibulRepository.findAll();
    }

    @Override
    public void updateIbul(IBUL ibul) {
    ibulRepository.save(ibul);
    }

    @Override
    public void deleteIbul(int id) {
    ibulRepository.deleteById(id);
    }
}
