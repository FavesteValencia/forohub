package controller;



import dto.DatosRegistroTopico;
import model.Topico;
import repository.TopicoRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository repository;

    public TopicoController(TopicoRepository repository){
        this.repository = repository;
    }

    @PostMapping
    public Topico registrar(@RequestBody @Valid DatosRegistroTopico datos){

        if(repository.existsByTituloAndMensaje(datos.titulo(),datos.mensaje())){
            throw new RuntimeException("Topico duplicado");
        }

        Topico topico = new Topico(
                datos.titulo(),
                datos.mensaje(),
                datos.autor(),
                datos.curso()
        );

        return repository.save(topico);
    }

    @GetMapping
    public List<Topico> listar(){
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Topico detalle(@PathVariable Long id){
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        repository.deleteById(id);
    }

}