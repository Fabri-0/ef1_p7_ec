package ec.edu.uce.pa.vehiculo.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.vehiculo.domain.model.Vehiculo;
import ec.edu.uce.pa.vehiculo.domain.repository.VehiculoRepository;
import ec.edu.uce.pa.vehiculo.infraestructure.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {

  @Inject
  private VehiculoRepository vehiculoRepository;

  // CRUD
  @MedirTiempo
  public void guaradar(Vehiculo vehiculo) {
    this.vehiculoRepository.create(vehiculo);
  }

  @MedirTiempo
  public Optional<Vehiculo> buscarPorId(Integer id) {
    return this.vehiculoRepository.read(id);
  }

  @MedirTiempo
  public void actualizar(Vehiculo vehiculo) {
    this.vehiculoRepository.update(vehiculo);
  }

  @MedirTiempo
  public void eliminar(Integer id) {
    this.vehiculoRepository.delete(id);
  }

  // CONSULTAR VEHICULO
  public Optional<Vehiculo> buscarPorPlaca(String placa) {
    return this.vehiculoRepository.readByPlaca(placa);
  }

  // CONSULTAR VEHICULOS CUYO PRECIO SEA MAYOR A UN VALOR QUE RECIBE - NATIVE
  public List<Vehiculo> buscarPorPrecioMayor(Double precio) {
    return this.vehiculoRepository.readByPrice(precio);
  }

  // CRITERIA CON FILTROS OPCIONALES
  public List<Vehiculo> buscarPorFiltros(String marca, String placa, Integer año, Double precio) {
    return this.vehiculoRepository.readByFilter(marca, placa, año, precio);
  }

}
