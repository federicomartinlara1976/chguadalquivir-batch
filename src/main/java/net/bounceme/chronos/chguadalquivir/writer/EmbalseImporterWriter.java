package net.bounceme.chronos.chguadalquivir.writer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import net.bounceme.chronos.chguadalquivir.model.Embalse;
import net.bounceme.chronos.chguadalquivir.support.CHGuadalquivirHelper;
import net.bounceme.chronos.dto.chguadalquivir.CHGuadalquivirMessageDTO;
import net.bounceme.chronos.dto.chguadalquivir.EmbalseDTO;
import net.bounceme.chronos.dto.chguadalquivir.MessageType;

@Component
@Slf4j
public class EmbalseImporterWriter implements ItemWriter<Embalse> {
	
	@Value("${application.queue}")
	private String queueName;
	
	private RabbitTemplate rabbitTemplate;
	
	private CHGuadalquivirHelper helper;

	public EmbalseImporterWriter(RabbitTemplate rabbitTemplate, CHGuadalquivirHelper helper) {
		this.rabbitTemplate = rabbitTemplate;
		this.helper = helper;
	}

	@Override
    public synchronized void write(Chunk<? extends Embalse> items) throws Exception {
        for (Embalse embalse : items) {
        	
        	String codigoZona = embalse.getId().substring(0, 2);
        	
        	EmbalseDTO embalseDTO = EmbalseDTO.builder()
        			.codigo(embalse.getId())
        			.nombreEmbalse(embalse.getNombre())
        			.capacidad(embalse.getCapacidad())
        			.men(embalse.getMen())
        			.codigoZona(codigoZona)
        			.build();
    		
        	CHGuadalquivirMessageDTO<EmbalseDTO> messageDTO = helper.buidMessage(embalseDTO,
        			EmbalseDTO.class, MessageType.EMBALSE);
    		
    		rabbitTemplate.convertAndSend(queueName, messageDTO);
    		log.info("Writed {}", embalseDTO.toString());
        }
    }

}
