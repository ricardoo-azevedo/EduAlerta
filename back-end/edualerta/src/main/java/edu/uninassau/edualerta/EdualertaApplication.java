package edu.uninassau.edualerta;

import java.time.ZoneId;
import java.util.TimeZone;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EdualertaApplication {

  private static final ZoneId FUSO_HORARIO = ZoneId.of("America/Recife");
  public static void main(String[] args) {
    TimeZone.setDefault(TimeZone.getTimeZone(FUSO_HORARIO));
    SpringApplication.run(EdualertaApplication.class, args);
  }
}
