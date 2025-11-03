package com.example.demo.controler;

import com.example.demo.dto.UsuarioDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Oscar/api")
@RestController
public class UsuarioController {

    private List<UsuarioDto> usuarioDtos;

    public void loadList()
    {
        usuarioDtos = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            usuarioDtos.add(
                    UsuarioDto.builder()
                            .id(i++)
                            .user("Usuario " + i)
                            .nombre("Nombre " + i)
                            .password("Password " + i)
                            .build()
            );
        }
    }

    @RequestMapping("/usuario")
    public ResponseEntity<List<UsuarioDto>> lista(@RequestParam (name = "user", defaultValue = "", required = false) String user)
    {
        if(usuarioDtos == null || usuarioDtos.size()== 0)
        {
            loadList();
        }
        if(user != null && !user.isEmpty())
        {
            return ResponseEntity.ok(usuarioDtos
                    .stream()
                    .filter(u -> u.getUser().equals(user))
                    .collect(Collectors.toList()));
        }
        return ResponseEntity.ok(usuarioDtos);
    }


    @RequestMapping("/usuario/{id}")
    public ResponseEntity<UsuarioDto>getById(@PathVariable Integer id)
    {
        UsuarioDto u = null;
        if(usuarioDtos == null || usuarioDtos.size()== 0)
        {
            loadList();
        }
        for (int i = 0; i < usuarioDtos.size(); i++)
        {
            if(usuarioDtos.get(i).getId() == id )
            {
                return ResponseEntity.ok(usuarioDtos.get(i));
            }
        }
        System.out.println( u.getNombre( ) );
        return  ResponseEntity.notFound( ).build( );

    }

    @PostMapping( "/usuario")
    public ResponseEntity<UsuarioDto> save(@RequestBody UsuarioDto usuarioDto)
    {
        usuarioDtos.add(usuarioDto);
        return ResponseEntity.ok(usuarioDto);
    }


}
