package net.bounceme.chronos.chguadalquivir.writer;

import java.text.SimpleDateFormat;
import java.util.Optional;

import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import net.bounceme.chronos.chguadalquivir.model.RegistroDiarioEmbalse;
import net.bounceme.chronos.chguadalquivir.repository.RegistroDiarioEmbalseRepository;
import net.bounceme.chronos.chguadalquivir.repository.RepositoryCollectionCustom;

@Component
@Slf4j
public class RegistroDiarioImporterWriter implements ItemWriter<RegistroDiarioEmbalse> {

	@Value("${application.queue}")
	private String queueName;
	
	private final RegistroDiarioEmbalseRepository registroDiarioEmbalseRepository;

	private final RepositoryCollectionCustom repositoryCollectionCustom;

	private final SimpleDateFormat dateFormat;

	public RegistroDiarioImporterWriter(RegistroDiarioEmbalseRepository registroDiarioEmbalseRepository,
			RepositoryCollectionCustom repositoryCollectionCustom, SimpleDateFormat dateFormat) {
		this.registroDiarioEmbalseRepository = registroDiarioEmbalseRepository;
		this.repositoryCollectionCustom = repositoryCollectionCustom;
		this.dateFormat = dateFormat;
	}

	@Override
	public synchronized void write(Chunk<? extends RegistroDiarioEmbalse> items) throws Exception {
		for (RegistroDiarioEmbalse e : items) {
			repositoryCollectionCustom.setCollectionName(e.getCodigo());

			Optional<RegistroDiarioEmbalse> oRegistroDiario = registroDiarioEmbalseRepository
					.findById(dateFormat.format(e.getFecha()));
			if (!oRegistroDiario.isPresent()) {
				writeRegistroDiario(e);
			}
		}
	}

	private void writeRegistroDiario(RegistroDiarioEmbalse e) throws Exception {
		// Set id
    	e.setId(dateFormat.format(e.getFecha()));
    	registroDiarioEmbalseRepository.save(e);
    	log.info("Writed {}", e.toString());
	}

}
