package net.bounceme.chronos.chguadalquivir;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.batch.autoconfigure.BatchAutoConfiguration;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.annotation.ImportResource;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication(exclude={BatchAutoConfiguration.class})
@ImportResource({
    "classpath:applicationContext.xml",
	"classpath:importJob.xml",
	"classpath:importZonas.xml",
	"classpath:importEmbalses.xml",
	"classpath:importPuntosControl.xml",
	"classpath:importDiario.xml",
	"classpath:updateCapacidad.xml",
	"classpath:flow.import.xml",
	"classpath:flow.zonas.xml",
	"classpath:flow.embalses.xml",
	"classpath:flow.diario.xml",
	"classpath:flow.updateCapacidad.xml",
	"classpath:flow.pluviometria.xml",
	"classpath:flow.puntoscontrol.xml"
})
@Slf4j
public class CHGuadalquivirApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplicationBuilder builder = new SpringApplicationBuilder(CHGuadalquivirApplication.class);
		builder.headless(false);
		builder.run(args);
	}

	@Override
	public void run(String... args) throws Exception {
		String version = System.getProperty("java.version");
		log.debug("Java version: {}", version);
	}
}
