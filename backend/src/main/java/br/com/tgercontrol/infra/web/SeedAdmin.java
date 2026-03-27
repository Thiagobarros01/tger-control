package br.com.tgercontrol.infra.web;

import br.com.tgercontrol.modulo.configuracao.entity.Papel;
import br.com.tgercontrol.modulo.configuracao.entity.Usuario;
import br.com.tgercontrol.modulo.configuracao.repository.UsuarioRepository;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class SeedAdmin implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(SeedAdmin.class);

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.seed-admin:false}")
    private boolean seedAdmin;

    @Value("${app.seed-admin-email:admin@local}")
    private String adminEmail;

    @Value("${app.seed-admin-senha:admin}")
    private String adminSenha;

    public SeedAdmin(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!seedAdmin) {
            return;
        }

        if (usuarioRepository.findByEmail(adminEmail).isPresent()) {
            return;
        }

        Usuario admin = new Usuario();
        admin.setNome("Admin");
        admin.setEmail(adminEmail);
        admin.setSenha(passwordEncoder.encode(adminSenha));
        admin.setAtivo(true);
        admin.setRoles(Set.of(Papel.ADMIN));

        usuarioRepository.save(admin);
        log.info("Usuário ADMIN inicial criado com email={}", adminEmail);
    }
}
