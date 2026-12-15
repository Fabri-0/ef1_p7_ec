package ec.edu.uce.pa;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.vehiculo.application.VehiculoService;
import ec.edu.uce.pa.vehiculo.domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

  @Inject
  private VehiculoService vehiculoService;

  public static void main(String[] args) {
    Quarkus.run(Main.class, args);
  }

  @Override
  public int run(String... args) throws Exception {

    System.out.println("\nIniciando\n");

    Vehiculo vehiculo1 = new Vehiculo();
    vehiculo1.setMarca("Mazda");
    vehiculo1.setPlaca("PDE-4812");
    vehiculo1.setPrecio(31200.00);
    vehiculo1.setAñoFabricacion(2025);
    vehiculo1.setFechaRegistro(LocalDateTime.now());

    //this.vehiculoService.guaradar(vehiculo1);


    // buscar
    Optional<Vehiculo> vehh = this.vehiculoService.buscarPorId(4);
    if (vehh.isPresent()) {
      System.out.println(vehh.get());
    } else {
      System.out.println("Vehiculo no encontrado");
    }

    // actualizar
    Optional<Vehiculo> vehh1 = this.vehiculoService.buscarPorId(1);
    if (vehh1.isPresent()) {
      Vehiculo vehiculo = vehh1.get();
      vehiculo.setPrecio(8652.0);

      this.vehiculoService.actualizar(vehiculo);
    } else {
      System.out.println("Vehiculo no encontrado");
    }

    // eliminar
    this.vehiculoService.eliminar(15);

    Optional<Vehiculo> veh = this.vehiculoService.buscarPorPlaca("PDE-4812");
    if (veh.isPresent()) {
      System.out.println(veh.get());
    } else {
      System.out.println("Vehiculo no encontrado");
    }

    List<Vehiculo> vehiculosPorPrecio = this.vehiculoService.buscarPorPrecioMayor(25000.00);
    if (!vehiculosPorPrecio.isEmpty()) {
      vehiculosPorPrecio.forEach(System.out::println);
    } else {
      System.out.println("Vehiculo no encontrado");
    }

    // Criteria
    List<Vehiculo> ListVeh1 = this.vehiculoService.buscarPorFiltros("Mazda", "PDE-4812", 2025,
        31200.0);
    ListVeh1.forEach(System.out::println);
 
    return 0;
  }

}
