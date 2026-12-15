package ec.edu.uce.pa.vehiculo.infraestructure.interceptor;

import java.time.LocalDateTime;

import ec.edu.uce.pa.vehiculo.domain.model.Auditoria;
import ec.edu.uce.pa.vehiculo.domain.repository.AuditoriaRepository;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor 
@MedirTiempo
@Priority(Interceptor.Priority.APPLICATION)
public class MedirTiempoInterceptor {

    @Inject 
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke 
    public Object medirTiempo(InvocationContext context) throws Exception{

        String nombreMetodo = context.getMethod().getName();

        long inicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        long fin = System.currentTimeMillis();

        long tiempoEjecucion = fin - inicio;

        System.out.println("Tiempo de ejecución del método " + nombreMetodo + ":" + tiempoEjecucion + "ms");

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setFechaEjecucion(LocalDateTime.now());
        auditoria.setTiempoEjecucion(tiempoEjecucion);

        this.auditoriaRepository.create(auditoria);

        return resultado;

    }


}
