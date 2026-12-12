package pl.wsb.clockwork.project.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.clockwork.project.entity.Project;

/** Dostęp do projektów i pytania inwestora o projekty. */
public interface ProjectRepository extends JpaRepository<Project, Long> {

    /** P1: projekty klienta o podanym numerze NIP, alfabetycznie według nazwy (project → client.tax_id). */
    List<Project> findByClient_TaxIdOrderByNameAsc(String taxId);

    /** P2: projekty z co najmniej jednym wpisem czasu w podanym okresie (włącznie); każdy projekt raz. */
    @Query("""
            select distinct p
            from TimeEntry e join e.project p
            where e.workDate between :from and :to
            order by p.name
            """)
    List<Project> withTimeEntriesBetween(@Param("from") LocalDate from, @Param("to") LocalDate to);
}
