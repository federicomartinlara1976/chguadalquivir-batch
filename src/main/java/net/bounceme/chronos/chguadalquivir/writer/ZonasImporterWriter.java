package net.bounceme.chronos.chguadalquivir.writer;

import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import net.bounceme.chronos.chguadalquivir.model.Zona;

@Component
@Slf4j
public class ZonasImporterWriter implements ItemWriter<Zona> {
	
	@Override
    public synchronized void write(Chunk<? extends Zona> items) throws Exception {
        for (Zona zona : items) {
        	log.info("Writing {}", zona);
        }
    }

}
