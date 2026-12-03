package br.edu.ifba.prg04.backend.infrastructure.mapper;

import org.modelmapper.ModelMapper;
import org.modelmapper.config.Configuration;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * ObjectMapperUtil — conversor de objetos (Object-to-Object Mapper).
 *
 * Usa a biblioteca ModelMapper para copiar os campos de um objeto para outro
 * quando eles têm o MESMO nome. Exemplos:
 *   UsuarioPostRequestDto  →  Usuario               (entrada)
 *   Usuario                →  UsuarioGetResponseDto (saída)
 *
 * @Component → o Spring cria um objeto desta classe e injeta no Controller.
 *
 * Aula 20: classe criada seguindo o slide, no pacote infrastructure.mapper.
 *
 * @author Jefferson Batista
 */
@Component
public class ObjectMapperUtil {

    private static final ModelMapper MODEL_MAPPER;

    static {
        MODEL_MAPPER = new ModelMapper();
        // Mesma configuração do slide:
        // STRICT → só copia campos com nomes exatamente iguais
        MODEL_MAPPER.getConfiguration()
                .setAmbiguityIgnored(true)
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setFieldMatchingEnabled(true)
                .setFieldAccessLevel(Configuration.AccessLevel.PRIVATE);
    }

    /**
     * Converte UM objeto para outra classe.
     * Ex.: objectMapperUtil.map(usuario, UsuarioGetResponseDto.class)
     */
    public <Input, Output> Output map(final Input object, final Class<Output> clazz) {
        return MODEL_MAPPER.map(object, clazz);
    }

    /**
     * Converte uma LISTA de objetos para uma lista de outra classe.
     * Ex.: objectMapperUtil.mapAll(usuarios, UsuarioGetResponseDto.class)
     */
    public <Input, Output> List<Output> mapAll(final List<Input> objects, final Class<Output> clazz) {
        return objects.stream()
                .map(object -> map(object, clazz))
                .toList();
    }
}
