package ec.edu.uce.pa.vehiculo.infraestructure.persistence.repository;


import ec.edu.uce.pa.vehiculo.domain.model.Auditoria;
import ec.edu.uce.pa.vehiculo.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional 
public class AuditoriaRepositorioImpl implements AuditoriaRepository{

    @Inject 
    private EntityManager entityManager;

    @Override
    public void create(Auditoria auditoria) {
        this.entityManager.persist(auditoria);
    }

}
