package com.petmatch.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.petmatch.model.Denuncia;
import com.petmatch.repository.DenunciaRepository;

import java.io.File;
import java.util.List;

@RestController
@RequestMapping("/denuncias")
@CrossOrigin
public class DenunciaController {

    @Autowired
    private DenunciaRepository repo;

    @PostMapping("/upload")
    public Denuncia upload(
        @RequestParam("cidade") String cidade,
        @RequestParam("tipo") String tipo,
        @RequestParam("data") String data,
        @RequestParam("descricao") String descricao,
        @RequestParam("contato") String contato,
        @RequestParam("userId") Long userId,
        @RequestParam("foto") MultipartFile foto
    ) throws Exception {

        String nomeArquivo = System.currentTimeMillis() + "_" + foto.getOriginalFilename();
        String caminho = "uploads/" + nomeArquivo;

        File file = new File(caminho);
        file.getParentFile().mkdirs();
        foto.transferTo(file);

        Denuncia d = new Denuncia();
        d.setCidade(cidade);
        d.setTipo(tipo);
        d.setData(data);
        d.setDescricao(descricao);
        d.setContato(contato);
        d.setFoto(caminho);
        d.setStatus("RECEBIDA");
        d.setUserId(userId);

        return repo.save(d);
    }

    @GetMapping("/user/{id}")
    public List<Denuncia> porUsuario(@PathVariable Long id) {
        return repo.findByUserId(id);
    }

    @PutMapping("/{id}")
    public Denuncia atualizar(@PathVariable Long id, @RequestBody Denuncia d) {
        Denuncia den = repo.findById(id).orElse(null);
        if (den != null) {
            den.setStatus(d.getStatus());
            return repo.save(den);
        }
        return null;
    }
}
