package net.bounceme.chronos.chguadalquivir.writer;

import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import net.bounceme.chronos.chguadalquivir.model.PuntoControl;
import net.bounceme.chronos.chguadalquivir.repository.PuntoControlRepository;
import net.bounceme.chronos.dto.chguadalquivir.PuntoControlDTO;

@Component
@Slf4j
public class PuntoControlImporterWriter implements ItemWriter<PuntoControl> {
	
	@Value("${application.queue}")
	private String queueName;
	
	private final PuntoControlRepository  repository;
	
	public PuntoControlImporterWriter(PuntoControlRepository repository) {
		super();
		this.repository = repository;
	}

	@Override
    public synchronized void write(Chunk<? extends PuntoControl> items) throws Exception {
        for (PuntoControl punto : items) {
        	
        	repository.save(punto);
        	
        	PuntoControlDTO puntoControlDTO = PuntoControlDTO.builder()
        			.id(punto.getId())
        			.nombre(punto.getNombre())
        			.zona(punto.getZona())
        			.build();
    		
        	log.info("Writed {}", puntoControlDTO.toString());
        }
    }

}
