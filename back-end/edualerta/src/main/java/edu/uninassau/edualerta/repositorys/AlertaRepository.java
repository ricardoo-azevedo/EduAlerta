package edu.uninassau.edualerta.repositorys;

import edu.uninassau.edualerta.models.Alerta;
import edu.uninassau.edualerta.models.NivelAlerta;
import edu.uninassau.edualerta.models.SituacaoAlerta;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AlertaRepository extends JpaRepository<Alerta, Long> {

  Optional<Alerta> findByAlunoIdAndPeriodoLetivoId(Long alunoId,
                                                   Long periodoLetivoId);

  @Query("""
      SELECT a
      FROM Alerta a
      WHERE a.aluno.id = :alunoId
        AND a.periodoLetivo.id IN :periodos
      ORDER BY a.periodoLetivo.id DESC, a.nivel DESC, a.aluno.nome ASC
      """)
  List<Alerta> listarPorAlunoEPeriodos(
      @Param("alunoId") Long alunoId,
      @Param("periodos") List<Long> periodos);

  @Query("""
      SELECT a
      FROM Alerta a
      WHERE (:alunoId IS NULL OR a.aluno.id = :alunoId)
        AND (:periodoLetivoId IS NULL OR
             a.periodoLetivo.id = :periodoLetivoId)
        AND (:nivel IS NULL OR a.nivel = :nivel)
        AND (:situacao IS NULL OR a.situacao = :situacao)
      ORDER BY a.periodoLetivo.id DESC, a.nivel DESC, a.aluno.nome ASC
      """)
  List<Alerta> listarComFiltros(
      @Param("alunoId") Long alunoId,
      @Param("periodoLetivoId") Long periodoLetivoId,
      @Param("nivel") NivelAlerta nivel,
      @Param("situacao") SituacaoAlerta situacao);
}
