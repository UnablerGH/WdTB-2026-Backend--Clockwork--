package pl.wsb.clockwork.tracking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.clockwork.tracking.entity.TimeEntry;
import pl.wsb.clockwork.tracking.entity.TimeEntryStatus;

import java.util.List;

/**
 * Dostęp do wpisów czasu. Spring Data tworzy zapytania SQL z nazw metod;
 * podkreślenie w nazwie oznacza przejście przez relację (np. project → client → name).
 */
public interface TimeEntryRepository extends JpaRepository<TimeEntry, Long> {

    /** Wpisy czasu dla projektów danego klienta: time_entry → project → client. */
    List<TimeEntry> findByProject_Client_Name(String clientName);

    /** Wpisy czasu danej osoby o wybranym statusie, np. do zatwierdzenia. */
    List<TimeEntry> findByUserAccount_EmailAndStatus(String email, TimeEntryStatus status);

    /** Wpisy o wybranym statusie (np. do zatwierdzenia albo do faktury), od najstarszej daty pracy. */
    List<TimeEntry> findByStatusOrderByWorkDateAsc(TimeEntryStatus status);

    /** P3: dla każdego projektu nazwa, liczba wpisów i łączna liczba minut, od największej liczby minut. */
    @Query("""
            select p.name as projectName, count(e) as entries, sum(e.durationMinutes) as totalMinutes
            from TimeEntry e join e.project p
            group by p.name
            order by sum(e.durationMinutes) desc
            """)
    List<ProjectTimeSummary> timePerProject();
}
