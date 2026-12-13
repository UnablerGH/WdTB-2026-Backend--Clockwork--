package pl.wsb.clockwork.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.clockwork.account.domain.UserAccount;

/** Dostęp do kont użytkowników (np. autor nowego wpisu czasu). */
public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
}
