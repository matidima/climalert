package ar.edu.utn.ba.ddsi.climalert.repositories;

import ar.edu.utn.ba.ddsi.climalert.dto.Clima;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class ClimasRepository {
  private final List<Clima>
      climas = new ArrayList<>();

  public void create(Clima clima){
    climas.add(clima);
  };

  public List<Clima> getAll(){
    return climas;
  };

  public Optional<Clima> getLast(){
    return Optional.ofNullable(climas.getLast());
  }
}
