package pl.wsb.clockwork.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.clockwork.project.entity.ProjectMember;

/** Dostęp do członkostw w projektach (encja łącząca project ↔ user_account). */
public interface ProjectMemberRepository extends JpaRepository<ProjectMember, Long> {
}
