package com.cacaotrace.infrastructure.config;

import com.cacaotrace.application.service.AutenticarUsuarioUseCase;
import com.cacaotrace.application.service.FincaService;
import com.cacaotrace.application.service.LoteCosechaService;
import com.cacaotrace.domain.port.in.FincaUseCase;
import com.cacaotrace.domain.port.in.LoteCosechaUseCase;
import com.cacaotrace.domain.port.out.FincaRepositoryPort;
import com.cacaotrace.domain.port.out.LoteCosechaRepositoryPort;
import com.cacaotrace.domain.port.out.UsuarioRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public FincaUseCase fincaUseCase(FincaRepositoryPort fincaRepositoryPort) {
        return new FincaService(fincaRepositoryPort);
    }

    @Bean
    public LoteCosechaUseCase loteCosechaUseCase(
            LoteCosechaRepositoryPort loteRepositoryPort,
            FincaRepositoryPort fincaRepositoryPort) {
        return new LoteCosechaService(loteRepositoryPort, fincaRepositoryPort);
    }

    @Bean
    public AutenticarUsuarioUseCase autenticarUsuarioUseCase(UsuarioRepositoryPort usuarioRepositoryPort) {
        return new AutenticarUsuarioUseCase(usuarioRepositoryPort);
    }
}