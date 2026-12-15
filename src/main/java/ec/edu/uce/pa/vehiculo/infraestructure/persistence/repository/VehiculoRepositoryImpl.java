package ec.edu.uce.pa.vehiculo.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.vehiculo.domain.model.Vehiculo;
import ec.edu.uce.pa.vehiculo.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class VehiculoRepositoryImpl implements VehiculoRepository {

  @Inject
  private EntityManager entityManager;

  // CRUD

  @Override
  public void create(Vehiculo vehiculo) {
    this.entityManager.persist(vehiculo);
  }

  @Override
  public Optional<Vehiculo> read(Integer id) {
    Vehiculo vehiculo = this.entityManager.find(Vehiculo.class, id);
    return Optional.ofNullable(vehiculo);
  }

  @Override
  public void update(Vehiculo vehiculo) {
    this.entityManager.merge(vehiculo);
  }

  @Override
  public void delete(Integer id) {
    Optional<Vehiculo> vehiculo = this.read(id);
    vehiculo.ifPresent(this.entityManager::remove);
  }

  // CONSULTAR VEHICULO - JPQL
  @Override
  public Optional<Vehiculo> readByPlaca(String placa) {
    TypedQuery<Vehiculo> query = this.entityManager.createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa",
        Vehiculo.class);
    query.setParameter("placa", placa);
    Vehiculo vehiculo = null;
    if (!query.getResultList().isEmpty()) {
      vehiculo = query.getResultList().get(0);
    }
    return Optional.ofNullable(vehiculo);
  }

  // CONSULTAR VEHICULOS CUYO PRECIO SEA MAYOR A UN VALOR QUE RECIBE - NATIVE
  @Override
  public List<Vehiculo> readByPrice(Double precio) {
    TypedQuery<Vehiculo> query = this.entityManager
        .createNativeQuery("SELECT * FROM vehiculos v WHERE v.vehi_precio > :precio", Vehiculo.class);
    query.setParameter("precio", precio);
    return query.getResultList();
  }

  // CRITERIA CON FILTROS OPCIONALES

  @Override
  public List<Vehiculo> readByFilter(String marca, String placa, Integer añoFabricacion, Double precio) {
    CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();
    CriteriaQuery<Vehiculo> myQuery = myBuilder.createQuery(Vehiculo.class);
    Root<Vehiculo> entidad = myQuery.from(Vehiculo.class);

    List<Predicate> condiciones = new ArrayList<>();

    if (marca != null) {
      Predicate condicionMarca = myBuilder.equal(entidad.get("marca"), marca);
      condiciones.add(condicionMarca);
    }

    if (placa != null) {
      Predicate condicionPlaca = myBuilder.like(entidad.get("placa"), "%" + placa + "%");
      condiciones.add(condicionPlaca);
    }

    if (añoFabricacion != null) {
      Predicate condicionAño = myBuilder.greaterThanOrEqualTo(entidad.get("añoFabricacion"), añoFabricacion);
      condiciones.add(condicionAño);
    }

    if (precio != null) {
      Predicate condicionPrecioMaximo = myBuilder.lessThanOrEqualTo(entidad.get("precio"), precio);
      condiciones.add(condicionPrecioMaximo);
    }


    myQuery.select(entidad).where(condiciones.toArray(new Predicate[0]));
    TypedQuery<Vehiculo> query = this.entityManager.createQuery(myQuery);

    return query.getResultList();
  }

}
