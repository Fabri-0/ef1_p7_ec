package ec.edu.uce.pa.vehiculo.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.vehiculo.domain.model.Vehiculo;

public interface VehiculoRepository {

  // CRUD
  public void create(Vehiculo vehiculo);

  public Optional<Vehiculo> read(Integer id);

  public void update(Vehiculo vehiculo);

  public void delete(Integer id);

  // CONSULTAR VEHICULO POR PLACA
  public Optional<Vehiculo> readByPlaca(String placa);

  // CONSULTAR VEHICULOS CUYO PRECIO SEA MAYOR A UN VALOR QUE RECIBE - NATIVE
  public List<Vehiculo> readByPrice(Double precio);

  // CRITERIA CON FILTROS OPCIONALES
  public List<Vehiculo> readByFilter(String marca, String placa, Integer año, Double precio);

}
