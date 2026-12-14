package kz.example.first_project_g150.repository;

import kz.example.first_project_g150.model.IBUL;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IbulRepository extends JpaRepository <IBUL, Integer>{

}
